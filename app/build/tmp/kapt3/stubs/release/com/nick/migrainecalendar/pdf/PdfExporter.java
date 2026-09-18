package com.nick.migrainecalendar.pdf;

import java.lang.System;

/**
 * Renders one landscape page per month, matching the layout of the algesiologikum
 * paper headache diary: a label column on the left, day-of-month (1-31) columns to the
 * right, with metric rows running down (including 24 sub-rows for hourly pain intensity).
 *
 * A day can have several periods (e.g. two separate headache episodes); their values
 * are aggregated per day for the table (Sonstiges/Medikamente joined, hourly pain taken
 * from whichever period covers that hour).
 */
@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000eH\u0002J\u001c\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter;", "", "()V", "DAYS_IN_GRID", "", "LABEL_COL_WIDTH", "", "MARGIN", "PAGE_HEIGHT", "PAGE_WIDTH", "dateFormatter", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "buildRows", "", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "drawMonthPage", "", "canvas", "Landroid/graphics/Canvas;", "profile", "Lcom/nick/migrainecalendar/data/Profile;", "yearMonth", "Ljava/time/YearMonth;", "monthPeriods", "Lcom/nick/migrainecalendar/data/Period;", "export", "Landroid/graphics/pdf/PdfDocument;", "periods", "Row", "app_release"})
public final class PdfExporter {
    @org.jetbrains.annotations.NotNull()
    public static final com.nick.migrainecalendar.pdf.PdfExporter INSTANCE = null;
    private static final int PAGE_WIDTH = 842;
    private static final int PAGE_HEIGHT = 595;
    private static final float MARGIN = 24.0F;
    private static final float LABEL_COL_WIDTH = 120.0F;
    private static final int DAYS_IN_GRID = 31;
    private static final java.time.format.DateTimeFormatter dateFormatter = null;
    
    private PdfExporter() {
        super();
    }
    
    private final java.util.List<com.nick.migrainecalendar.pdf.PdfExporter.Row> buildRows() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.graphics.pdf.PdfDocument export(@org.jetbrains.annotations.NotNull()
    com.nick.migrainecalendar.data.Profile profile, @org.jetbrains.annotations.NotNull()
    java.util.List<com.nick.migrainecalendar.data.Period> periods) {
        return null;
    }
    
    private final void drawMonthPage(android.graphics.Canvas canvas, com.nick.migrainecalendar.data.Profile profile, java.time.YearMonth yearMonth, java.util.List<com.nick.migrainecalendar.data.Period> monthPeriods) {
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0006\u000f\u0010\u0011\u0012\u0013\u0014B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0006\u0015\u0016\u0017\u0018\u0019\u001a\u00a8\u0006\u001b"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "", "label", "", "height", "", "(Ljava/lang/String;F)V", "getHeight", "()F", "getLabel", "()Ljava/lang/String;", "valueFor", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "Blank", "Datum", "HourlyPain", "Medication", "Migraene", "Notes", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Blank;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Datum;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$HourlyPain;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Medication;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Migraene;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Notes;", "app_release"})
    static abstract class Row {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String label = null;
        private final float height = 0.0F;
        
        private Row(java.lang.String label, float height) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLabel() {
            return null;
        }
        
        public final float getHeight() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public abstract java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
        java.util.List<com.nick.migrainecalendar.data.Period> periods);
        
        @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Datum;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "()V", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "app_release"})
        public static final class Datum extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Datum() {
                super(null, 0.0F);
            }
            
            @org.jetbrains.annotations.NotNull()
            @java.lang.Override()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Migraene;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "()V", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "app_release"})
        public static final class Migraene extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Migraene() {
                super(null, 0.0F);
            }
            
            @org.jetbrains.annotations.NotNull()
            @java.lang.Override()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Blank;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "label", "", "(Ljava/lang/String;)V", "valueFor", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "app_release"})
        public static final class Blank extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Blank(@org.jetbrains.annotations.NotNull()
            java.lang.String label) {
                super(null, 0.0F);
            }
            
            @org.jetbrains.annotations.NotNull()
            @java.lang.Override()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\f"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$HourlyPain;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "hour", "", "(I)V", "getHour", "()I", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "app_release"})
        public static final class HourlyPain extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            private final int hour = 0;
            
            public HourlyPain(int hour) {
                super(null, 0.0F);
            }
            
            public final int getHour() {
                return 0;
            }
            
            @org.jetbrains.annotations.NotNull()
            @java.lang.Override()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Notes;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "()V", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "app_release"})
        public static final class Notes extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Notes() {
                super(null, 0.0F);
            }
            
            @org.jetbrains.annotations.NotNull()
            @java.lang.Override()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Medication;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "()V", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "app_release"})
        public static final class Medication extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Medication() {
                super(null, 0.0F);
            }
            
            @org.jetbrains.annotations.NotNull()
            @java.lang.Override()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
    }
}