package com.nick.migrainecalendar;

@kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/nick/migrainecalendar/Routes;", "", "<init>", "()V", "CALENDAR", "", "CONFIG", "EXPORT", "HEADACHE", "headache", "date", "Ljava/time/LocalDate;", "MigraeneKalender:app_debug"})
final class Routes {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CALENDAR = "calendar";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CONFIG = "config";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXPORT = "export";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String HEADACHE = "headache/{date}";
    @org.jetbrains.annotations.NotNull()
    public static final com.nick.migrainecalendar.Routes INSTANCE = null;
    
    private Routes() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String headache(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date) {
        return null;
    }
}