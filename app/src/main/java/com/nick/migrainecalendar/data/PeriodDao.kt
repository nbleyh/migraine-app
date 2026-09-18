package com.nick.migrainecalendar.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import java.time.LocalDate

@Dao
interface PeriodDao {
    @Insert
    suspend fun insertAll(periods: List<Period>)

    @Query("SELECT * FROM periods WHERE date = :date ORDER BY startHour ASC")
    suspend fun getByDate(date: LocalDate): List<Period>

    @Query("DELETE FROM periods WHERE date = :date")
    suspend fun deleteAllForDate(date: LocalDate)

    /** Replaces all periods for a date in one transaction. */
    @androidx.room.Transaction
    suspend fun replaceForDate(date: LocalDate, periods: List<Period>) {
        deleteAllForDate(date)
        if (periods.isNotEmpty()) insertAll(periods)
    }

    @Query("SELECT DISTINCT date FROM periods WHERE date BETWEEN :start AND :end")
    suspend fun getDatesInRange(start: LocalDate, end: LocalDate): List<LocalDate>

    @Query("SELECT * FROM periods ORDER BY date ASC, startHour ASC")
    suspend fun getAllOnce(): List<Period>

    @Query("SELECT * FROM periods WHERE date BETWEEN :start AND :end ORDER BY date ASC, startHour ASC")
    suspend fun getBetween(start: LocalDate, end: LocalDate): List<Period>
}
