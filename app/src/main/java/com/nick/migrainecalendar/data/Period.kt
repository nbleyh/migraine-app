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
 * One headache period within a day: an hour range (1-24) with a single pain level,
 * plus its own notes and medication info. A date can have any number of periods,
 * added/removed freely (spec: "with a plus sign I can enter a new period").
 */
@Entity(tableName = "periods")
data class Period(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: LocalDate,
    val startHour: Int,
    val endHour: Int,
    val painLevel: Int,
    val notes: String = "",
    val medicationTime: Int? = null,
    val medicationName: String? = null,
)
