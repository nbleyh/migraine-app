package com.nick.migrainecalendar.data;

import java.lang.System;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0011\u0010\u000f\u001a\u00020\fH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"}, d2 = {"Lcom/nick/migrainecalendar/data/ProfileRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "keyGeburtsdatum", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "keyNachname", "keyVorname", "profileFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/nick/migrainecalendar/data/Profile;", "getProfileFlow", "()Lkotlinx/coroutines/flow/Flow;", "currentProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "profile", "(Lcom/nick/migrainecalendar/data/Profile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class ProfileRepository {
    private final android.content.Context context = null;
    private final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> keyVorname = null;
    private final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> keyNachname = null;
    private final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> keyGeburtsdatum = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.nick.migrainecalendar.data.Profile> profileFlow = null;
    
    public ProfileRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.nick.migrainecalendar.data.Profile> getProfileFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object currentProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nick.migrainecalendar.data.Profile> continuation) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object save(@org.jetbrains.annotations.NotNull()
    com.nick.migrainecalendar.data.Profile profile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        return null;
    }
}