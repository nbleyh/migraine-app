package com.nick.migrainecalendar.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import java.time.LocalDate

@Dao
interface EntryDao {
    @Insert
    suspend fun insertPeriods(periods: List<Period>)

    @Insert
    suspend fun insertMedications(medications: List<Medication>)

    @Insert
    suspend fun insertActivities(activities: List<Activity>)

    @Query("SELECT * FROM periods WHERE date = :date ORDER BY startHour ASC")
    suspend fun getPeriodsByDate(date: LocalDate): List<Period>

    @Query("SELECT * FROM medications WHERE date = :date ORDER BY id ASC")
    suspend fun getMedicationsByDate(date: LocalDate): List<Medication>

    @Query("SELECT * FROM activities WHERE date = :date ORDER BY id ASC")
    suspend fun getActivitiesByDate(date: LocalDate): List<Activity>

    @Query("DELETE FROM periods WHERE date = :date")
    suspend fun deletePeriodsForDate(date: LocalDate)

    @Query("DELETE FROM medications WHERE date = :date")
    suspend fun deleteMedicationsForDate(date: LocalDate)

    @Query("DELETE FROM activities WHERE date = :date")
    suspend fun deleteActivitiesForDate(date: LocalDate)

    @Transaction
    suspend fun getDay(date: LocalDate): DayEntries = DayEntries(
        periods = getPeriodsByDate(date),
        medications = getMedicationsByDate(date),
        activities = getActivitiesByDate(date),
    )

    /** Replaces everything recorded for a date in one transaction. */
    @Transaction
    suspend fun replaceForDate(
        date: LocalDate,
        periods: List<Period>,
        medications: List<Medication>,
        activities: List<Activity>,
    ) {
        deletePeriodsForDate(date)
        deleteMedicationsForDate(date)
        deleteActivitiesForDate(date)
        if (periods.isNotEmpty()) insertPeriods(periods)
        if (medications.isNotEmpty()) insertMedications(medications)
        if (activities.isNotEmpty()) insertActivities(activities)
    }

    @Query("SELECT DISTINCT date FROM periods WHERE date BETWEEN :start AND :end")
    suspend fun getPeriodDatesInRange(start: LocalDate, end: LocalDate): List<LocalDate>

    @Query("SELECT DISTINCT date FROM medications WHERE date BETWEEN :start AND :end")
    suspend fun getMedicationDatesInRange(start: LocalDate, end: LocalDate): List<LocalDate>

    @Query("SELECT * FROM periods WHERE date BETWEEN :start AND :end ORDER BY date ASC, startHour ASC")
    suspend fun getPeriodsBetween(start: LocalDate, end: LocalDate): List<Period>

    @Query("SELECT * FROM medications WHERE date BETWEEN :start AND :end ORDER BY date ASC, id ASC")
    suspend fun getMedicationsBetween(start: LocalDate, end: LocalDate): List<Medication>

    @Query("SELECT * FROM activities WHERE date BETWEEN :start AND :end ORDER BY date ASC, id ASC")
    suspend fun getActivitiesBetween(start: LocalDate, end: LocalDate): List<Activity>

    /** All entries between [start] and [end] (inclusive), grouped by date. */
    @Transaction
    suspend fun getEntriesBetween(start: LocalDate, end: LocalDate): Map<LocalDate, DayEntries> {
        val periods = getPeriodsBetween(start, end).groupBy { it.date }
        val medications = getMedicationsBetween(start, end).groupBy { it.date }
        val activities = getActivitiesBetween(start, end).groupBy { it.date }
        return (periods.keys + medications.keys + activities.keys).associateWith { date ->
            DayEntries(
                periods = periods[date].orEmpty(),
                medications = medications[date].orEmpty(),
                activities = activities[date].orEmpty(),
            )
        }
    }
}
