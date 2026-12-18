package com.nick.migrainecalendar.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [Period::class, Medication::class, Activity::class],
    version = 3,
    exportSchema = false,
)
@TypeConverters(DateConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun entryDao(): EntryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * v2 -> v3: medication and notes ("Sonstiges") were columns of a period; they are now
         * independent entries of a date. Existing values are moved into the new tables.
         */
        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS medications (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "date TEXT NOT NULL, hour INTEGER, name TEXT NOT NULL)",
                )
                db.execSQL(
                    "INSERT INTO medications (date, hour, name) " +
                        "SELECT date, medicationTime, COALESCE(TRIM(medicationName), '') FROM periods " +
                        "WHERE medicationTime IS NOT NULL OR TRIM(COALESCE(medicationName, '')) != '' " +
                        "ORDER BY date, startHour",
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS activities (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "date TEXT NOT NULL, note TEXT NOT NULL)",
                )
                db.execSQL(
                    "INSERT INTO activities (date, note) " +
                        "SELECT date, TRIM(notes) FROM periods WHERE TRIM(notes) != '' " +
                        "ORDER BY date, startHour",
                )
                db.execSQL(
                    "CREATE TABLE periods_new (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "date TEXT NOT NULL, startHour INTEGER NOT NULL, " +
                        "endHour INTEGER NOT NULL, painLevel INTEGER NOT NULL)",
                )
                db.execSQL(
                    "INSERT INTO periods_new (id, date, startHour, endHour, painLevel) " +
                        "SELECT id, date, startHour, endHour, painLevel FROM periods",
                )
                db.execSQL("DROP TABLE periods")
                db.execSQL("ALTER TABLE periods_new RENAME TO periods")
            }
        }

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "migraene.db",
                )
                    .addMigrations(MIGRATION_2_3)
                    // v1 was a pre-release schema (hourly-array model) with no data to keep.
                    .fallbackToDestructiveMigrationFrom(dropAllTables = true, 1)
                    .build().also { INSTANCE = it }
            }
    }
}
