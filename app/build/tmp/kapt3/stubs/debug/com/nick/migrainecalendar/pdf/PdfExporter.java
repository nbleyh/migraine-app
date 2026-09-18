package com.nick.migrainecalendar.pdf;

/**
 * Renders one landscape page per month, matching the layout of the algesiologikum
 * paper headache diary: a label column on the left, day-of-month (1-31) columns to the
 * right, with metric rows running down (including 24 sub-rows for hourly pain intensity).
 *
 * A day can have several periods (e.g. two separate headache episodes); their values
 * are aggregated per day for the table (Sonstiges/Medikamente joined, hourly pain taken
 * from whichever period covers that hour).
 */
@kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u001c\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fJ.\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter;", "", "<init>", "()V", "PAGE_WIDTH", "", "PAGE_HEIGHT", "MARGIN", "", "LABEL_COL_WIDTH", "DAYS_IN_GRID", "dateFormatter", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "buildRows", "", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "export", "Landroid/graphics/pdf/PdfDocument;", "profile", "Lcom/nick/migrainecalendar/data/Profile;", "periods", "Lcom/nick/migrainecalendar/data/Period;", "drawMonthPage", "", "canvas", "Landroid/graphics/Canvas;", "yearMonth", "Ljava/time/YearMonth;", "monthPeriods", "Row", "MigraeneKalender:app_debug"})
public final class PdfExporter {
    private static final int PAGE_WIDTH = 842;
    private static final int PAGE_HEIGHT = 595;
    private static final float MARGIN = 24.0F;
    private static final float LABEL_COL_WIDTH = 120.0F;
    private static final int DAYS_IN_GRID = 31;
    private static final java.time.format.DateTimeFormatter dateFormatter = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.nick.migrainecalendar.pdf.PdfExporter INSTANCE = null;
    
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
    
    @kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0006\u0016\u0017\u0018\u0019\u001a\u001b\u00a8\u0006\u001c"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "", "label", "", "height", "", "<init>", "(Ljava/lang/String;F)V", "getLabel", "()Ljava/lang/String;", "getHeight", "()F", "valueFor", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "Datum", "Migraene", "Blank", "HourlyPain", "Notes", "Medication", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Blank;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Datum;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$HourlyPain;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Medication;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Migraene;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Notes;", "MigraeneKalender:app_debug"})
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
        
        @kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016\u00a8\u0006\n"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Blank;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "label", "", "<init>", "(Ljava/lang/String;)V", "valueFor", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "MigraeneKalender:app_debug"})
        public static final class Blank extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Blank(@org.jetbrains.annotations.NotNull()
            java.lang.String label) {
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Datum;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "<init>", "()V", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "MigraeneKalender:app_debug"})
        public static final class Datum extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Datum() {
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\r"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$HourlyPain;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "hour", "", "<init>", "(I)V", "getHour", "()I", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "MigraeneKalender:app_debug"})
        public static final class HourlyPain extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            private final int hour = 0;
            
            public HourlyPain(int hour) {
            }
            
            public final int getHour() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Medication;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "<init>", "()V", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "MigraeneKalender:app_debug"})
        public static final class Medication extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Medication() {
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Migraene;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "<init>", "()V", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "MigraeneKalender:app_debug"})
        public static final class Migraene extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Migraene() {
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/nick/migrainecalendar/pdf/PdfExporter$Row$Notes;", "Lcom/nick/migrainecalendar/pdf/PdfExporter$Row;", "<init>", "()V", "valueFor", "", "periods", "", "Lcom/nick/migrainecalendar/data/Period;", "MigraeneKalender:app_debug"})
        public static final class Notes extends com.nick.migrainecalendar.pdf.PdfExporter.Row {
            
            public Notes() {
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String valueFor(@org.jetbrains.annotations.NotNull()
            java.util.List<com.nick.migrainecalendar.data.Period> periods) {
                return null;
            }
        }
    }
}