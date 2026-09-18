package com.nick.migrainecalendar.ui;

/**
 * Mutable, Compose-observable holder for one period being edited.
 */
@kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR+\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012R+\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0012R+\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0012R+\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR/\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b$\u0010\u0014\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R+\u0010\t\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\'\u0010\u0014\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001e\u00a8\u0006,"}, d2 = {"Lcom/nick/migrainecalendar/ui/PeriodUiState;", "", "startHour", "", "endHour", "painLevel", "notes", "", "medicationTime", "medicationName", "<init>", "(IIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "id", "getId", "()I", "<set-?>", "getStartHour", "setStartHour", "(I)V", "startHour$delegate", "Landroidx/compose/runtime/MutableState;", "getEndHour", "setEndHour", "endHour$delegate", "getPainLevel", "setPainLevel", "painLevel$delegate", "getNotes", "()Ljava/lang/String;", "setNotes", "(Ljava/lang/String;)V", "notes$delegate", "getMedicationTime", "()Ljava/lang/Integer;", "setMedicationTime", "(Ljava/lang/Integer;)V", "medicationTime$delegate", "getMedicationName", "setMedicationName", "medicationName$delegate", "toPeriod", "Lcom/nick/migrainecalendar/data/Period;", "date", "Ljava/time/LocalDate;", "MigraeneKalender:app_debug"})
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
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState medicationTime$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState medicationName$delegate = null;
    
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
    
    public PeriodUiState() {
        super();
    }
}