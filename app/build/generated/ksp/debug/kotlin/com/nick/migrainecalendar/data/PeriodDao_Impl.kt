package com.nick.migrainecalendar.`data`

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performInTransactionSuspending
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import java.time.LocalDate
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class PeriodDao_Impl(
  __db: RoomDatabase,
) : PeriodDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfPeriod: EntityInsertAdapter<Period>

  private val __dateConverters: DateConverters = DateConverters()
  init {
    this.__db = __db
    this.__insertAdapterOfPeriod = object : EntityInsertAdapter<Period>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `periods` (`id`,`date`,`startHour`,`endHour`,`painLevel`,`notes`,`medicationTime`,`medicationName`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Period) {
        statement.bindLong(1, entity.id)
        val _tmp: String = __dateConverters.fromLocalDate(entity.date)
        statement.bindText(2, _tmp)
        statement.bindLong(3, entity.startHour.toLong())
        statement.bindLong(4, entity.endHour.toLong())
        statement.bindLong(5, entity.painLevel.toLong())
        statement.bindText(6, entity.notes)
        val _tmpMedicationTime: Int? = entity.medicationTime
        if (_tmpMedicationTime == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpMedicationTime.toLong())
        }
        val _tmpMedicationName: String? = entity.medicationName
        if (_tmpMedicationName == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpMedicationName)
        }
      }
    }
  }

  public override suspend fun insertAll(periods: List<Period>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPeriod.insert(_connection, periods)
  }

  public override suspend fun replaceForDate(date: LocalDate, periods: List<Period>): Unit = performInTransactionSuspending(__db) {
    super@PeriodDao_Impl.replaceForDate(date, periods)
  }

  public override suspend fun getByDate(date: LocalDate): List<Period> {
    val _sql: String = "SELECT * FROM periods WHERE date = ? ORDER BY startHour ASC"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: String = __dateConverters.fromLocalDate(date)
        _stmt.bindText(_argIndex, _tmp)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfStartHour: Int = getColumnIndexOrThrow(_stmt, "startHour")
        val _columnIndexOfEndHour: Int = getColumnIndexOrThrow(_stmt, "endHour")
        val _columnIndexOfPainLevel: Int = getColumnIndexOrThrow(_stmt, "painLevel")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfMedicationTime: Int = getColumnIndexOrThrow(_stmt, "medicationTime")
        val _columnIndexOfMedicationName: Int = getColumnIndexOrThrow(_stmt, "medicationName")
        val _result: MutableList<Period> = mutableListOf()
        while (_stmt.step()) {
          val _item: Period
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpDate: LocalDate
          val _tmp_1: String
          _tmp_1 = _stmt.getText(_columnIndexOfDate)
          _tmpDate = __dateConverters.toLocalDate(_tmp_1)
          val _tmpStartHour: Int
          _tmpStartHour = _stmt.getLong(_columnIndexOfStartHour).toInt()
          val _tmpEndHour: Int
          _tmpEndHour = _stmt.getLong(_columnIndexOfEndHour).toInt()
          val _tmpPainLevel: Int
          _tmpPainLevel = _stmt.getLong(_columnIndexOfPainLevel).toInt()
          val _tmpNotes: String
          _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          val _tmpMedicationTime: Int?
          if (_stmt.isNull(_columnIndexOfMedicationTime)) {
            _tmpMedicationTime = null
          } else {
            _tmpMedicationTime = _stmt.getLong(_columnIndexOfMedicationTime).toInt()
          }
          val _tmpMedicationName: String?
          if (_stmt.isNull(_columnIndexOfMedicationName)) {
            _tmpMedicationName = null
          } else {
            _tmpMedicationName = _stmt.getText(_columnIndexOfMedicationName)
          }
          _item = Period(_tmpId,_tmpDate,_tmpStartHour,_tmpEndHour,_tmpPainLevel,_tmpNotes,_tmpMedicationTime,_tmpMedicationName)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getDatesInRange(start: LocalDate, end: LocalDate): List<LocalDate> {
    val _sql: String = "SELECT DISTINCT date FROM periods WHERE date BETWEEN ? AND ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: String = __dateConverters.fromLocalDate(start)
        _stmt.bindText(_argIndex, _tmp)
        _argIndex = 2
        val _tmp_1: String = __dateConverters.fromLocalDate(end)
        _stmt.bindText(_argIndex, _tmp_1)
        val _result: MutableList<LocalDate> = mutableListOf()
        while (_stmt.step()) {
          val _item: LocalDate
          val _tmp_2: String
          _tmp_2 = _stmt.getText(0)
          _item = __dateConverters.toLocalDate(_tmp_2)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getAllOnce(): List<Period> {
    val _sql: String = "SELECT * FROM periods ORDER BY date ASC, startHour ASC"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfStartHour: Int = getColumnIndexOrThrow(_stmt, "startHour")
        val _columnIndexOfEndHour: Int = getColumnIndexOrThrow(_stmt, "endHour")
        val _columnIndexOfPainLevel: Int = getColumnIndexOrThrow(_stmt, "painLevel")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfMedicationTime: Int = getColumnIndexOrThrow(_stmt, "medicationTime")
        val _columnIndexOfMedicationName: Int = getColumnIndexOrThrow(_stmt, "medicationName")
        val _result: MutableList<Period> = mutableListOf()
        while (_stmt.step()) {
          val _item: Period
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpDate: LocalDate
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfDate)
          _tmpDate = __dateConverters.toLocalDate(_tmp)
          val _tmpStartHour: Int
          _tmpStartHour = _stmt.getLong(_columnIndexOfStartHour).toInt()
          val _tmpEndHour: Int
          _tmpEndHour = _stmt.getLong(_columnIndexOfEndHour).toInt()
          val _tmpPainLevel: Int
          _tmpPainLevel = _stmt.getLong(_columnIndexOfPainLevel).toInt()
          val _tmpNotes: String
          _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          val _tmpMedicationTime: Int?
          if (_stmt.isNull(_columnIndexOfMedicationTime)) {
            _tmpMedicationTime = null
          } else {
            _tmpMedicationTime = _stmt.getLong(_columnIndexOfMedicationTime).toInt()
          }
          val _tmpMedicationName: String?
          if (_stmt.isNull(_columnIndexOfMedicationName)) {
            _tmpMedicationName = null
          } else {
            _tmpMedicationName = _stmt.getText(_columnIndexOfMedicationName)
          }
          _item = Period(_tmpId,_tmpDate,_tmpStartHour,_tmpEndHour,_tmpPainLevel,_tmpNotes,_tmpMedicationTime,_tmpMedicationName)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getBetween(start: LocalDate, end: LocalDate): List<Period> {
    val _sql: String = "SELECT * FROM periods WHERE date BETWEEN ? AND ? ORDER BY date ASC, startHour ASC"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: String = __dateConverters.fromLocalDate(start)
        _stmt.bindText(_argIndex, _tmp)
        _argIndex = 2
        val _tmp_1: String = __dateConverters.fromLocalDate(end)
        _stmt.bindText(_argIndex, _tmp_1)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfStartHour: Int = getColumnIndexOrThrow(_stmt, "startHour")
        val _columnIndexOfEndHour: Int = getColumnIndexOrThrow(_stmt, "endHour")
        val _columnIndexOfPainLevel: Int = getColumnIndexOrThrow(_stmt, "painLevel")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfMedicationTime: Int = getColumnIndexOrThrow(_stmt, "medicationTime")
        val _columnIndexOfMedicationName: Int = getColumnIndexOrThrow(_stmt, "medicationName")
        val _result: MutableList<Period> = mutableListOf()
        while (_stmt.step()) {
          val _item: Period
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpDate: LocalDate
          val _tmp_2: String
          _tmp_2 = _stmt.getText(_columnIndexOfDate)
          _tmpDate = __dateConverters.toLocalDate(_tmp_2)
          val _tmpStartHour: Int
          _tmpStartHour = _stmt.getLong(_columnIndexOfStartHour).toInt()
          val _tmpEndHour: Int
          _tmpEndHour = _stmt.getLong(_columnIndexOfEndHour).toInt()
          val _tmpPainLevel: Int
          _tmpPainLevel = _stmt.getLong(_columnIndexOfPainLevel).toInt()
          val _tmpNotes: String
          _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          val _tmpMedicationTime: Int?
          if (_stmt.isNull(_columnIndexOfMedicationTime)) {
            _tmpMedicationTime = null
          } else {
            _tmpMedicationTime = _stmt.getLong(_columnIndexOfMedicationTime).toInt()
          }
          val _tmpMedicationName: String?
          if (_stmt.isNull(_columnIndexOfMedicationName)) {
            _tmpMedicationName = null
          } else {
            _tmpMedicationName = _stmt.getText(_columnIndexOfMedicationName)
          }
          _item = Period(_tmpId,_tmpDate,_tmpStartHour,_tmpEndHour,_tmpPainLevel,_tmpNotes,_tmpMedicationTime,_tmpMedicationName)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteAllForDate(date: LocalDate) {
    val _sql: String = "DELETE FROM periods WHERE date = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: String = __dateConverters.fromLocalDate(date)
        _stmt.bindText(_argIndex, _tmp)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
