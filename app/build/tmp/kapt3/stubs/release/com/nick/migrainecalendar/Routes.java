package com.nick.migrainecalendar;

import java.lang.System;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/nick/migrainecalendar/Routes;", "", "()V", "CALENDAR", "", "CONFIG", "EXPORT", "HEADACHE", "headache", "date", "Ljava/time/LocalDate;", "app_release"})
final class Routes {
    @org.jetbrains.annotations.NotNull()
    public static final com.nick.migrainecalendar.Routes INSTANCE = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CALENDAR = "calendar";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CONFIG = "config";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXPORT = "export";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String HEADACHE = "headache/{date}";
    
    private Routes() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String headache(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date) {
        return null;
    }
}