package com.nick.migrainecalendar.ui;

import java.lang.System;

/**
 * Mutable, Compose-observable holder for one period being edited.
 */
@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\'\u001a\u00020(2\u0006\u0010)\u001a\u00020*R+\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR+\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R/\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR+\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b \u0010\u0011\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R+\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b#\u0010\u0011\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u000fR+\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b&\u0010\u0011\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u000f\u00a8\u0006+"}, d2 = {"Lcom/nick/migrainecalendar/ui/PeriodUiState;", "", "startHour", "", "endHour", "painLevel", "notes", "", "medicationTime", "medicationName", "(IIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "<set-?>", "getEndHour", "()I", "setEndHour", "(I)V", "endHour$delegate", "Landroidx/compose/runtime/MutableState;", "id", "getId", "getMedicationName", "()Ljava/lang/String;", "setMedicationName", "(Ljava/lang/String;)V", "medicationName$delegate", "getMedicationTime", "()Ljava/lang/Integer;", "setMedicationTime", "(Ljava/lang/Integer;)V", "medicationTime$delegate", "getNotes", "setNotes", "notes$delegate", "getPainLevel", "setPainLevel", "painLevel$delegate", "getStartHour", "setStartHour", "startHour$delegate", "toPeriod", "Lcom/nick/migrainecalendar/data/Period;", "date", "Ljava/time/LocalDate;", "app_release"})
final class PeriodUiState {
    private final int id = 0;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState startHour$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState endHour$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState painLevel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState notes$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private final androidx.compose.runtime.MutableState medicationTime$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState medicationName$delegate = null;
    
    public PeriodUiState() {
        super();
    }
    
    public PeriodUiState(int startHour, int endHour, int painLevel, @org.jetbrains.annotations.NotNull()
    java.lang.String notes, @org.jetbrains.annotations.Nullable()
    java.lang.Integer medicationTime, @org.jetbrains.annotations.NotNull()
    java.lang.String medicationName) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    public final int getStartHour() {
        return 0;
    }
    
    public final void setStartHour(int p0) {
    }
    
    public final int getEndHour() {
        return 0;
    }
    
    public final void setEndHour(int p0) {
    }
    
    public final int getPainLevel() {
        return 0;
    }
    
    public final void setPainLevel(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNotes() {
        return null;
    }
    
    public final void setNotes(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getMedicationTime() {
        return null;
    }
    
    public final void setMedicationTime(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMedicationName() {
        return null;
    }
    
    public final void setMedicationName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nick.migrainecalendar.data.Period toPeriod(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date) {
        return null;
    }
}