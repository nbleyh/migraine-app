package com.nick.migrainecalendar.data;

@kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a7@b\u0002\b\b\u00a2\u0006\u0002\u0010\u0007J*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\u000bH\u00a7@b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\fJ$\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u00a7@b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\fJ(\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0097@b\u0002\b\u0014\u00a2\u0006\u0002\u0010\u0013J2\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u00a7@b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u0018J\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a7@b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010\u001bJ2\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u00a7@b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001e\u00a2\u0006\u0002\u0010\u0018\u00ca\u0001\u0002\b \u00a8\u0006\u001f\u00c0\u0006\u0003"}, d2 = {"Lcom/nick/migrainecalendar/data/PeriodDao;", "", "insertAll", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/Insert;", "getByDate", "date", "Ljava/time/LocalDate;", "(Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/Query;", "value", "SELECT * FROM periods WHERE date = :date ORDER BY startHour ASC", "deleteAllForDate", "DELETE FROM periods WHERE date = :date", "replaceForDate", "(Ljava/time/LocalDate;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/Transaction;", "getDatesInRange", "start", "end", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SELECT DISTINCT date FROM periods WHERE date BETWEEN :start AND :end", "getAllOnce", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SELECT * FROM periods ORDER BY date ASC, startHour ASC", "getBetween", "SELECT * FROM periods WHERE date BETWEEN :start AND :end ORDER BY date ASC, startHour ASC", "MigraeneKalender:app_debug", "Landroidx/room/Dao;"})
@androidx.room.Dao()
public abstract interface PeriodDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAll(@org.jetbrains.annotations.NotNull()
    java.util.List<com.nick.migrainecalendar.data.Period> periods, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM periods WHERE date = :date ORDER BY startHour ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getByDate(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.nick.migrainecalendar.data.Period>> $completion);
    
    @androidx.room.Query(value = "DELETE FROM periods WHERE date = :date")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAllForDate(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Replaces all periods for a date in one transaction.
     */
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public default java.lang.Object replaceForDate(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    java.util.List<com.nick.migrainecalendar.data.Period> periods, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @androidx.room.Query(value = "SELECT DISTINCT date FROM periods WHERE date BETWEEN :start AND :end")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDatesInRange(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate start, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.time.LocalDate>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM periods ORDER BY date ASC, startHour ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllOnce(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.nick.migrainecalendar.data.Period>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM periods WHERE date BETWEEN :start AND :end ORDER BY date ASC, startHour ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getBetween(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate start, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.nick.migrainecalendar.data.Period>> $completion);
    
    @kotlin.Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        /**
         * Replaces all periods for a date in one transaction.
         */
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        @java.lang.Deprecated()
        public static java.lang.Object replaceForDate(@org.jetbrains.annotations.NotNull()
        com.nick.migrainecalendar.data.PeriodDao $this, @org.jetbrains.annotations.NotNull()
        java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
        java.util.List<com.nick.migrainecalendar.data.Period> periods, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
    }
}