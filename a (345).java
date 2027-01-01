package com.google.firebase.sessions.settings;

import android.os.Build;
import defpackage.es8;
import defpackage.h22;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.kx;
import defpackage.kz4;
import defpackage.m55;
import defpackage.po3;
import defpackage.rv;
import defpackage.xe9;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final CoroutineContext a;
    public final po3 b;
    public final es8 c;
    public final Lazy d;
    public final kotlinx.coroutines.sync.a e;

    public a(CoroutineContext coroutineContext, po3 po3Var, kx kxVar, es8 es8Var, final h22 h22Var) {
        coroutineContext.getClass();
        po3Var.getClass();
        this.a = coroutineContext;
        this.b = po3Var;
        this.c = es8Var;
        this.d = kotlin.a.b(new Function0<c>() { // from class: com.google.firebase.sessions.settings.RemoteSettings$settingsCache$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final c invoke() {
                return new c(h22Var);
            }
        });
        this.e = rv.a();
    }

    public final Boolean a() {
        xe9 xe9Var = b().b;
        if (xe9Var != null) {
            return xe9Var.a;
        }
        Intrinsics.h("sessionConfigs");
        throw null;
    }

    public final c b() {
        return (c) this.d.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c1 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:46:0x00b7, B:48:0x00c1, B:51:0x00c7, B:54:0x0154), top: B:63:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7 A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:46:0x00b7, B:48:0x00c1, B:51:0x00c7, B:54:0x0154), top: B:63:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:54:0x0154 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:46:0x00b7, B:48:0x00c1, B:51:0x00c7, B:54:0x0154), top: B:63:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object c(Continuation continuation) throws Throwable {
        RemoteSettings$updateSettings$1 remoteSettings$updateSettings$1;
        Mutex mutex;
        Mutex mutex2;
        Mutex mutex3;
        String str;
        Object objS;
        a aVar = this;
        if (continuation instanceof RemoteSettings$updateSettings$1) {
            remoteSettings$updateSettings$1 = (RemoteSettings$updateSettings$1) continuation;
            int i2 = remoteSettings$updateSettings$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                remoteSettings$updateSettings$1.label = i2 - Integer.MIN_VALUE;
            } else {
                remoteSettings$updateSettings$1 = new RemoteSettings$updateSettings$1(aVar, continuation);
            }
        } else {
            remoteSettings$updateSettings$1 = new RemoteSettings$updateSettings$1(aVar, continuation);
        }
        Object obj = remoteSettings$updateSettings$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = remoteSettings$updateSettings$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                kotlinx.coroutines.sync.a aVar2 = aVar.e;
                if (!aVar2.g() && !aVar.b().b()) {
                    return Unit.a;
                }
                remoteSettings$updateSettings$1.L$0 = aVar;
                remoteSettings$updateSettings$1.L$1 = aVar2;
                remoteSettings$updateSettings$1.label = 1;
                Object objA = aVar2.a(remoteSettings$updateSettings$1);
                mutex = aVar2;
                if (objA != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex2 = (Mutex) remoteSettings$updateSettings$1.L$0;
                    try {
                        kotlin.b.b(obj);
                        mutex2 = mutex2;
                        Unit unit = Unit.a;
                        mutex2.b(null);
                        return Unit.a;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.b(null);
                        throw th;
                    }
                }
                Mutex mutex4 = (Mutex) remoteSettings$updateSettings$1.L$1;
                aVar = (a) remoteSettings$updateSettings$1.L$0;
                try {
                    kotlin.b.b(obj);
                    mutex3 = mutex4;
                    str = ((kz4) obj).a;
                    if (Intrinsics.b(str, "")) {
                        Unit unit2 = Unit.a;
                        mutex3.b(null);
                        return unit2;
                    }
                    Pair pair = new Pair("X-Crashlytics-Installation-ID", str);
                    String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                    aVar.getClass();
                    Pair pair2 = new Pair("X-Crashlytics-Device-Model", new Regex("/").replace(str2, ""));
                    String str3 = Build.VERSION.INCREMENTAL;
                    str3.getClass();
                    Pair pair3 = new Pair("X-Crashlytics-OS-Build-Version", new Regex("/").replace(str3, ""));
                    String str4 = Build.VERSION.RELEASE;
                    str4.getClass();
                    Map mapH = kotlin.collections.b.h(pair, pair2, pair3, new Pair("X-Crashlytics-OS-Display-Version", new Regex("/").replace(str4, "")), new Pair("X-Crashlytics-API-Client-Version", "2.0.8"));
                    es8 es8Var = aVar.c;
                    RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(aVar, null);
                    RemoteSettings$updateSettings$2$2 remoteSettings$updateSettings$2$2 = new RemoteSettings$updateSettings$2$2(null);
                    remoteSettings$updateSettings$1.L$0 = mutex3;
                    remoteSettings$updateSettings$1.L$1 = null;
                    remoteSettings$updateSettings$1.label = 3;
                    objS = ki1.S(es8Var.b, new RemoteSettingsFetcher$doConfigFetch$2(es8Var, mapH, remoteSettings$updateSettings$2$1, remoteSettings$updateSettings$2$2, null), remoteSettings$updateSettings$1);
                    if (objS == m55.getCOROUTINE_SUSPENDED()) {
                        objS = Unit.a;
                    }
                    if (objS != coroutine_suspended) {
                        mutex2 = mutex3;
                        Unit unit3 = Unit.a;
                        mutex2.b(null);
                        return Unit.a;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2 = mutex4;
                    mutex2.b(null);
                    throw th;
                }
            }
            Mutex mutex5 = (Mutex) remoteSettings$updateSettings$1.L$1;
            a aVar3 = (a) remoteSettings$updateSettings$1.L$0;
            kotlin.b.b(obj);
            mutex = mutex5;
            aVar = aVar3;
            if (!aVar.b().b()) {
                Unit unit4 = Unit.a;
                mutex.b(null);
                return unit4;
            }
            com.google.firebase.sessions.b bVar = kz4.c;
            po3 po3Var = aVar.b;
            remoteSettings$updateSettings$1.L$0 = aVar;
            remoteSettings$updateSettings$1.L$1 = mutex;
            remoteSettings$updateSettings$1.label = 2;
            Object objA2 = bVar.a(po3Var, remoteSettings$updateSettings$1);
            if (objA2 != coroutine_suspended) {
                mutex3 = mutex;
                obj = objA2;
                str = ((kz4) obj).a;
                if (Intrinsics.b(str, "")) {
                    Unit unit5 = Unit.a;
                    mutex3.b(null);
                    return unit5;
                }
                Pair pair4 = new Pair("X-Crashlytics-Installation-ID", str);
                String str5 = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                aVar.getClass();
                Pair pair5 = new Pair("X-Crashlytics-Device-Model", new Regex("/").replace(str5, ""));
                String str6 = Build.VERSION.INCREMENTAL;
                str6.getClass();
                Pair pair6 = new Pair("X-Crashlytics-OS-Build-Version", new Regex("/").replace(str6, ""));
                String str7 = Build.VERSION.RELEASE;
                str7.getClass();
                Map mapH2 = kotlin.collections.b.h(pair4, pair5, pair6, new Pair("X-Crashlytics-OS-Display-Version", new Regex("/").replace(str7, "")), new Pair("X-Crashlytics-API-Client-Version", "2.0.8"));
                es8 es8Var2 = aVar.c;
                RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$3 = new RemoteSettings$updateSettings$2$1(aVar, null);
                RemoteSettings$updateSettings$2$2 remoteSettings$updateSettings$2$4 = new RemoteSettings$updateSettings$2$2(null);
                remoteSettings$updateSettings$1.L$0 = mutex3;
                remoteSettings$updateSettings$1.L$1 = null;
                remoteSettings$updateSettings$1.label = 3;
                objS = ki1.S(es8Var2.b, new RemoteSettingsFetcher$doConfigFetch$2(es8Var2, mapH2, remoteSettings$updateSettings$2$3, remoteSettings$updateSettings$2$4, null), remoteSettings$updateSettings$1);
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    objS = Unit.a;
                }
                if (objS != coroutine_suspended) {
                    mutex2 = mutex3;
                    Unit unit6 = Unit.a;
                    mutex2.b(null);
                    return Unit.a;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.b(null);
            throw th;
        }
    }
}
