package com.nick.migrainecalendar.data;

import java.lang.System;

/**
 * One headache period within a day: an hour range (1-24) with a single pain level,
 * plus its own notes and medication info. A date can have any number of periods,
 * added/removed freely (spec: "with a plus sign I can enter a new period").
 */
@androidx.room.Entity(tableName = "periods")
@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0007H\u00c6\u0003J\t\u0010 \u001a\u00020\u0007H\u00c6\u0003J\t\u0010!\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\"\u001a\u00020\u000bH\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003Jb\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010&J\u0013\u0010\'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020\u0007H\u00d6\u0001J\t\u0010+\u001a\u00020\u000bH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012\u00a8\u0006,"}, d2 = {"Lcom/nick/migrainecalendar/data/Period;", "", "id", "", "date", "Ljava/time/LocalDate;", "startHour", "", "endHour", "painLevel", "notes", "", "medicationTime", "medicationName", "(JLjava/time/LocalDate;IIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getDate", "()Ljava/time/LocalDate;", "getEndHour", "()I", "getId", "()J", "getMedicationName", "()Ljava/lang/String;", "getMedicationTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNotes", "getPainLevel", "getStartHour", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JLjava/time/LocalDate;IIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/nick/migrainecalendar/data/Period;", "equals", "", "other", "hashCode", "toString", "app_release"})
public final class Period {
    @androidx.room.PrimaryKey(autoGenerate = true)
    private final long id = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDate date = null;
    private final int startHour = 0;
    private final int endHour = 0;
    private final int painLevel = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String notes = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer medicationTime = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String medicationName = null;
    
    /**
     * One headache period within a day: an hour range (1-24) with a single pain level,
     * plus its own notes and medication info. A date can have any number of periods,
     * added/removed freely (spec: "with a plus sign I can enter a new period").
     */
    @org.jetbrains.annotations.NotNull()
    public final com.nick.migrainecalendar.data.Period copy(long id, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, int startHour, int endHour, int painLevel, @org.jetbrains.annotations.NotNull()
    java.lang.String notes, @org.jetbrains.annotations.Nullable()
    java.lang.Integer medicationTime, @org.jetbrains.annotations.Nullable()
    java.lang.String medicationName) {
        return null;
    }
    
    /**
     * One headache period within a day: an hour range (1-24) with a single pain level,
     * plus its own notes and medication info. A date can have any number of periods,
     * added/removed freely (spec: "with a plus sign I can enter a new period").
     */
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    /**
     * One headache period within a day: an hour range (1-24) with a single pain level,
     * plus its own notes and medication info. A date can have any number of periods,
     * added/removed freely (spec: "with a plus sign I can enter a new period").
     */
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    /**
     * One headache period within a day: an hour range (1-24) with a single pain level,
     * plus its own notes and medication info. A date can have any number of periods,
     * added/removed freely (spec: "with a plus sign I can enter a new period").
     */
    @org.jetbrains.annotations.NotNull()
    @java.lang.Override()
    public java.lang.String toString() {
        return null;
    }
    
    public Period(long id, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, int startHour, int endHour, int painLevel, @org.jetbrains.annotations.NotNull()
    java.lang.String notes, @org.jetbrains.annotations.Nullable()
    java.lang.Integer medicationTime, @org.jetbrains.annotations.Nullable()
    java.lang.String medicationName) {
        super();
    }
    
    public final long component1() {
        return 0L;
    }
    
    public final long getId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDate component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDate getDate() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final int getStartHour() {
        return 0;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int getEndHour() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int getPainLevel() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNotes() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getMedicationTime() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getMedicationName() {
        return null;
    }
}