package com.newleaf.app.android.victor.task.victor.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.ap3;
import defpackage.dd8;
import defpackage.j2b;
import defpackage.js1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ou9;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.u36;
import defpackage.u82;
import defpackage.xxa;
import defpackage.y36;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/task/victor/activity/MainActivityLaunchInitializer;", "Lou9;", "", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainActivityLaunchInitializer implements ou9 {
    @Override // defpackage.ou9
    public final u82 a() {
        pa2 pa2Var = ow2.a;
        return u82.b;
    }

    @Override // defpackage.ou9
    public final List b() {
        return EmptyList.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:29:0x006d, B:31:0x0075, B:32:0x0078, B:34:0x007e, B:36:0x0091, B:38:0x0097, B:40:0x00a0, B:42:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00d2, B:51:0x00e0, B:52:0x00e3), top: B:60:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007e A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:29:0x006d, B:31:0x0075, B:32:0x0078, B:34:0x007e, B:36:0x0091, B:38:0x0097, B:40:0x00a0, B:42:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00d2, B:51:0x00e0, B:52:0x00e3), top: B:60:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:29:0x006d, B:31:0x0075, B:32:0x0078, B:34:0x007e, B:36:0x0091, B:38:0x0097, B:40:0x00a0, B:42:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00d2, B:51:0x00e0, B:52:0x00e3), top: B:60:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:29:0x006d, B:31:0x0075, B:32:0x0078, B:34:0x007e, B:36:0x0091, B:38:0x0097, B:40:0x00a0, B:42:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00d2, B:51:0x00e0, B:52:0x00e3), top: B:60:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:29:0x006d, B:31:0x0075, B:32:0x0078, B:34:0x007e, B:36:0x0091, B:38:0x0097, B:40:0x00a0, B:42:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00d2, B:51:0x00e0, B:52:0x00e3), top: B:60:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:29:0x006d, B:31:0x0075, B:32:0x0078, B:34:0x007e, B:36:0x0091, B:38:0x0097, B:40:0x00a0, B:42:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00d2, B:51:0x00e0, B:52:0x00e3), top: B:60:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ou9
    public final Object c(Context context, Continuation continuation) {
        MainActivityLaunchInitializer$create$1 mainActivityLaunchInitializer$create$1;
        y36 y36Var;
        MainActivity mainActivity;
        FirebaseCrashlytics firebaseCrashlyticsC;
        Intent intent;
        Bundle extras;
        Intent intent2;
        Bundle extras2;
        Intent intent3;
        Uri data;
        int i2;
        if (continuation instanceof MainActivityLaunchInitializer$create$1) {
            mainActivityLaunchInitializer$create$1 = (MainActivityLaunchInitializer$create$1) continuation;
            int i3 = mainActivityLaunchInitializer$create$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mainActivityLaunchInitializer$create$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mainActivityLaunchInitializer$create$1 = new MainActivityLaunchInitializer$create$1(this, continuation);
            }
        } else {
            mainActivityLaunchInitializer$create$1 = new MainActivityLaunchInitializer$create$1(this, continuation);
        }
        Object obj = mainActivityLaunchInitializer$create$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = mainActivityLaunchInitializer$create$1.label;
        if (i4 == 0) {
            b.b(obj);
            WeakReference weakReference = u36.a;
            MainActivity mainActivityA = u36.a();
            if (mainActivityA == null) {
                return Unit.a;
            }
            y36 y36Var2 = new y36(mainActivityA);
            try {
                mainActivityLaunchInitializer$create$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                mainActivityLaunchInitializer$create$1.L$1 = SpillingKt.nullOutSpilledVariable(mainActivityA);
                mainActivityLaunchInitializer$create$1.L$2 = y36Var2;
                mainActivityLaunchInitializer$create$1.label = 1;
                if (y36Var2.a() == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                e = e;
                y36Var = y36Var2;
                mainActivity = y36Var.a;
                px8 px8Var = Result.Companion;
                firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null) {
                    firebaseCrashlyticsC.recordException(e);
                }
                if (!mainActivity.isDestroyed()) {
                    k.k.getClass();
                    com.newleaf.app.android.victor.util.b.f();
                    com.newleaf.app.android.victor.util.b.i();
                    CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
                    intent = mainActivity.getIntent();
                    if (intent != null) {
                        extras = intent.getExtras();
                    } else {
                        extras = null;
                    }
                    dd8.b(extras);
                    intent2 = mainActivity.getIntent();
                    if (intent2 != null) {
                        extras2 = intent2.getExtras();
                    } else {
                        extras2 = null;
                    }
                    com.newleaf.app.android.victor.fcm.b.d(extras2, true);
                    com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
                    intent3 = mainActivity.getIntent();
                    if (intent3 != null) {
                        data = intent3.getData();
                    } else {
                        data = null;
                    }
                    bVar.b(data);
                    l.G0(xxa.a, false, null, 7);
                    bVar.f(mainActivity);
                    c cVar = lt8.a;
                    if (!mainActivity.getIntent().getBooleanExtra("is_from_splash_activity", false)) {
                        Intent intent4 = mainActivity.getIntent();
                        intent4.getClass();
                        if (MainActivity.D(intent4)) {
                        }
                    }
                    cVar.a(mainActivity, i2);
                }
                Result.m806constructorimpl(Unit.a);
            }
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y36Var = (y36) mainActivityLaunchInitializer$create$1.L$2;
            try {
                b.b(obj);
            } catch (Exception e2) {
                e = e2;
                mainActivity = y36Var.a;
                try {
                    px8 px8Var2 = Result.Companion;
                    firebaseCrashlyticsC = ap3.c();
                    if (firebaseCrashlyticsC != null) {
                        firebaseCrashlyticsC.recordException(e);
                    }
                    if (!mainActivity.isDestroyed()) {
                        k.k.getClass();
                        com.newleaf.app.android.victor.util.b.f();
                        com.newleaf.app.android.victor.util.b.i();
                        CopyOnWriteArrayList copyOnWriteArrayList2 = dd8.a;
                        intent = mainActivity.getIntent();
                        if (intent != null) {
                            extras = intent.getExtras();
                        } else {
                            extras = null;
                        }
                        dd8.b(extras);
                        intent2 = mainActivity.getIntent();
                        if (intent2 != null) {
                            extras2 = intent2.getExtras();
                        } else {
                            extras2 = null;
                        }
                        com.newleaf.app.android.victor.fcm.b.d(extras2, true);
                        com.newleaf.app.android.victor.deeplink.b bVar2 = com.newleaf.app.android.victor.deeplink.b.I;
                        intent3 = mainActivity.getIntent();
                        if (intent3 != null) {
                            data = intent3.getData();
                        } else {
                            data = null;
                        }
                        bVar2.b(data);
                        l.G0(xxa.a, false, null, 7);
                        bVar2.f(mainActivity);
                        c cVar2 = lt8.a;
                        if (!mainActivity.getIntent().getBooleanExtra("is_from_splash_activity", false)) {
                            Intent intent5 = mainActivity.getIntent();
                            intent5.getClass();
                            i2 = MainActivity.D(intent5) ? 2 : 1;
                        }
                        cVar2.a(mainActivity, i2);
                    }
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var3 = Result.Companion;
                    js1.u(th);
                }
            }
        }
        return Unit.a;
    }

    @Override // defpackage.ou9
    public final boolean d() {
        return false;
    }

    @Override // defpackage.ou9
    public final EmptyList dependencies() {
        return EmptyList.INSTANCE;
    }
}
