package com.google.firebase.sessions.settings;

import defpackage.a58;
import defpackage.h22;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.xe9;
import defpackage.y48;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final y48 c = new y48("firebase_sessions_enabled");
    public static final y48 d = new y48("firebase_sessions_sampling_rate");
    public static final y48 e = new y48("firebase_sessions_restart_timeout");
    public static final y48 f = new y48("firebase_sessions_cache_duration");
    public static final y48 g = new y48("firebase_sessions_cache_updated_time");
    public final h22 a;
    public xe9 b;

    public c(h22 h22Var) throws Throwable {
        h22Var.getClass();
        this.a = h22Var;
        ki1.K(EmptyCoroutineContext.INSTANCE, new SettingsCache$1(this, null));
    }

    public static final void a(c cVar, a58 a58Var) {
        cVar.getClass();
        cVar.b = new xe9((Boolean) a58Var.b(c), (Double) a58Var.b(d), (Integer) a58Var.b(e), (Integer) a58Var.b(f), (Long) a58Var.b(g));
    }

    public final boolean b() {
        xe9 xe9Var = this.b;
        if (xe9Var == null) {
            Intrinsics.h("sessionConfigs");
            throw null;
        }
        Long l = xe9Var.e;
        if (xe9Var != null) {
            Integer num = xe9Var.d;
            return l == null || num == null || (System.currentTimeMillis() - l.longValue()) / 1000 >= ((long) num.intValue());
        }
        Intrinsics.h("sessionConfigs");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(y48 y48Var, Object obj, ContinuationImpl continuationImpl) {
        SettingsCache$updateConfigValue$1 settingsCache$updateConfigValue$1;
        if (continuationImpl instanceof SettingsCache$updateConfigValue$1) {
            settingsCache$updateConfigValue$1 = (SettingsCache$updateConfigValue$1) continuationImpl;
            int i2 = settingsCache$updateConfigValue$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                settingsCache$updateConfigValue$1.label = i2 - Integer.MIN_VALUE;
            } else {
                settingsCache$updateConfigValue$1 = new SettingsCache$updateConfigValue$1(this, continuationImpl);
            }
        } else {
            settingsCache$updateConfigValue$1 = new SettingsCache$updateConfigValue$1(this, continuationImpl);
        }
        Object obj2 = settingsCache$updateConfigValue$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = settingsCache$updateConfigValue$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj2);
                h22 h22Var = this.a;
                SettingsCache$updateConfigValue$2 settingsCache$updateConfigValue$2 = new SettingsCache$updateConfigValue$2(obj, y48Var, this, null);
                settingsCache$updateConfigValue$1.label = 1;
                if (androidx.datastore.preferences.core.c.b(h22Var, settingsCache$updateConfigValue$2, settingsCache$updateConfigValue$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj2);
            }
        } catch (IOException e2) {
            e2.toString();
        }
        return Unit.a;
    }
}
