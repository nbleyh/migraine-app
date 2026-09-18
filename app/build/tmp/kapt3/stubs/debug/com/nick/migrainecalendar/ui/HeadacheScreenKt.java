package com.nick.migrainecalendar.ui;

@kotlin.Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a8\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0007b\u0002\b\u0011\u001a,\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0003b\u0002\b\u0011\u001a:\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u001c2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0003b\u0002\b\u0011\u001aK\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\t0\u001c2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0003b\u0002\b\u0011\u00a2\u0006\u0002\u0010\u001f\u001a:\u0010 \u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u001c2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0003b\u0002\b\u0011\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2 = {"titleDateFormatter", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "hourLabels", "", "", "nextPeriodUiId", "", "HeadacheScreen", "", "date", "Ljava/time/LocalDate;", "periodDao", "Lcom/nick/migrainecalendar/data/PeriodDao;", "onSaved", "Lkotlin/Function0;", "onCancel", "Landroidx/compose/runtime/Composable;", "PeriodCard", "period", "Lcom/nick/migrainecalendar/ui/PeriodUiState;", "onRemove", "modifier", "Landroidx/compose/ui/Modifier;", "HourDropdown", "label", "value", "onValueChange", "Lkotlin/Function1;", "NullableHourDropdown", "noneLabel", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;)V", "PainDropdown", "MigraeneKalender:app_debug"})
public final class HeadacheScreenKt {
    private static final java.time.format.DateTimeFormatter titleDateFormatter = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> hourLabels = null;
    private static int nextPeriodUiId = 0;
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void HeadacheScreen(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    com.nick.migrainecalendar.data.PeriodDao periodDao, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSaved, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onCancel) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void PeriodCard(com.nick.migrainecalendar.ui.PeriodUiState period, kotlin.jvm.functions.Function0<kotlin.Unit> onRemove, androidx.compose.ui.Modifier modifier) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void HourDropdown(java.lang.String label, int value, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onValueChange, androidx.compose.ui.Modifier modifier) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void NullableHourDropdown(java.lang.String label, java.lang.Integer value, java.lang.String noneLabel, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onValueChange, androidx.compose.ui.Modifier modifier) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void PainDropdown(java.lang.String label, int value, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onValueChange, androidx.compose.ui.Modifier modifier) {
    }
}