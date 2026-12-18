package com.nick.migrainecalendar.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import java.time.LocalDate

class DateConverters {
    @TypeConverter
    fun fromLocalDate(date: LocalDate): String = date.toString()

    @TypeConverter
    fun toLocalDate(value: String): LocalDate = LocalDate.parse(value)
}

/**
 * One headache period within a day: an hour range (1-24) with a single pain level.
 * A date can have any number of periods.
 */
@Entity(tableName = "periods")
data class Period(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: LocalDate,
    val startHour: Int,
    val endHour: Int,
    val painLevel: Int,
)

/** A medication intake on a date, independent of headache periods. */
@Entity(tableName = "medications")
data class Medication(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: LocalDate,
    val hour: Int?,
    val name: String,
)

/** A free-text activity / note ("Sonstiges") on a date, independent of headache periods. */
@Entity(tableName = "activities")
data class Activity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: LocalDate,
    val note: String,
)

/** Everything recorded for one date. */
data class DayEntries(
    val periods: List<Period> = emptyList(),
    val medications: List<Medication> = emptyList(),
    val activities: List<Activity> = emptyList(),
) {
    fun isEmpty() = periods.isEmpty() && medications.isEmpty() && activities.isEmpty()
}
