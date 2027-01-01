package com.cms.ad.sdk.core;

import android.app.Application;
import defpackage.abc;
import defpackage.b46;
import defpackage.j2a;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.ss1;
import defpackage.u82;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.coroutines.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\"\u0017\u0010\u0001\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\"\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\"\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lws1;", "coroutineIOScope", "Lws1;", "getCoroutineIOScope", "()Lws1;", "coroutineMainScope", "getCoroutineMainScope", "Landroid/app/Application;", "applicationContext", "Landroid/app/Application;", "getApplicationContext", "()Landroid/app/Application;", "setApplicationContext", "(Landroid/app/Application;)V", "", "debugLog", "Z", "getDebugLog", "()Z", "setDebugLog", "(Z)V", "isStartCold", "setStartCold", "cms-ad-sdk_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AdSdkCoreKt {

    @Nullable
    private static Application applicationContext;

    @NotNull
    private static final ws1 coroutineIOScope;

    @NotNull
    private static final ws1 coroutineMainScope;
    private static boolean debugLog;
    private static boolean isStartCold;

    static {
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        coroutineIOScope = abc.b(f.plus(j2aVarB, u82.b).plus(new ss1("cms-coroutine-io")));
        coroutineMainScope = abc.b(f.plus(rv.b(), b46.a).plus(new ss1("cms-coroutine-main")));
    }

    @Nullable
    public static final Application getApplicationContext() {
        return applicationContext;
    }

    @NotNull
    public static final ws1 getCoroutineIOScope() {
        return coroutineIOScope;
    }

    @NotNull
    public static final ws1 getCoroutineMainScope() {
        return coroutineMainScope;
    }

    public static final boolean getDebugLog() {
        return debugLog;
    }

    public static final boolean isStartCold() {
        return isStartCold;
    }

    public static final void setApplicationContext(@Nullable Application application) {
        applicationContext = application;
    }

    public static final void setDebugLog(boolean z) {
        debugLog = z;
    }

    public static final void setStartCold(boolean z) {
        isStartCold = z;
    }
}
