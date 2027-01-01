package com.newleaf.app.android.victor.task.victor.activity;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.aa4;
import defpackage.ap3;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.ou9;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.qx4;
import defpackage.tt8;
import defpackage.u82;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/task/victor/activity/MainActivityPlayerInitializer;", "Lou9;", "", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainActivityPlayerInitializer implements ou9 {
    @Override // defpackage.ou9
    public final u82 a() {
        pa2 pa2Var = ow2.a;
        return u82.b;
    }

    @Override // defpackage.ou9
    public final List b() {
        return EmptyList.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b4 A[Catch: all -> 0x00bd, TryCatch #2 {all -> 0x00bd, blocks: (B:33:0x0079, B:35:0x00b4, B:37:0x00ba, B:42:0x00c2, B:43:0x00c5, B:45:0x00cb, B:46:0x00d0), top: B:54:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[Catch: all -> 0x00bd, TryCatch #2 {all -> 0x00bd, blocks: (B:33:0x0079, B:35:0x00b4, B:37:0x00ba, B:42:0x00c2, B:43:0x00c5, B:45:0x00cb, B:46:0x00d0), top: B:54:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 A[Catch: all -> 0x00bd, TryCatch #2 {all -> 0x00bd, blocks: (B:33:0x0079, B:35:0x00b4, B:37:0x00ba, B:42:0x00c2, B:43:0x00c5, B:45:0x00cb, B:46:0x00d0), top: B:54:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb A[Catch: all -> 0x00bd, TryCatch #2 {all -> 0x00bd, blocks: (B:33:0x0079, B:35:0x00b4, B:37:0x00ba, B:42:0x00c2, B:43:0x00c5, B:45:0x00cb, B:46:0x00d0), top: B:54:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ou9
    public final Object c(Context context, Continuation continuation) throws Exception {
        MainActivityPlayerInitializer$create$1 mainActivityPlayerInitializer$create$1;
        qx4 qx4Var;
        AppConfig appConfig;
        FirebaseCrashlytics firebaseCrashlyticsC;
        Application application;
        VictorApplication victorApplication;
        if (continuation instanceof MainActivityPlayerInitializer$create$1) {
            mainActivityPlayerInitializer$create$1 = (MainActivityPlayerInitializer$create$1) continuation;
            int i2 = mainActivityPlayerInitializer$create$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mainActivityPlayerInitializer$create$1.label = i2 - Integer.MIN_VALUE;
            } else {
                mainActivityPlayerInitializer$create$1 = new MainActivityPlayerInitializer$create$1(this, continuation);
            }
        } else {
            mainActivityPlayerInitializer$create$1 = new MainActivityPlayerInitializer$create$1(this, continuation);
        }
        Object obj = mainActivityPlayerInitializer$create$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = mainActivityPlayerInitializer$create$1.label;
        Unit unit = null;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qx4Var = (qx4) mainActivityPlayerInitializer$create$1.L$2;
            try {
                b.b(obj);
                return Unit.a;
            } catch (Exception e) {
                e = e;
                qx4Var.getClass();
                try {
                    px8 px8Var = Result.Companion;
                    aa4 aa4Var = tt8.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("AliYunInit", "-1");
                    appConfig = AppConfig.INSTANCE;
                    linkedHashMap.put("AliStatus", Integer.valueOf(appConfig.getInitAliPlayerSDK()));
                    linkedHashMap.put(TrackingParamKeys.APP_PROCESS_ID, Integer.valueOf(Process.myPid()));
                    Unit unit2 = Unit.a;
                    aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
                    if (appConfig.getInitAliPlayerSDK() == 0) {
                        application = qx4Var.a;
                        if (application instanceof VictorApplication) {
                            victorApplication = (VictorApplication) application;
                        } else {
                            victorApplication = null;
                        }
                        if (victorApplication != null) {
                            victorApplication.a();
                        }
                    }
                    firebaseCrashlyticsC = ap3.c();
                    if (firebaseCrashlyticsC != null) {
                        firebaseCrashlyticsC.recordException(e);
                        unit = Unit.a;
                    }
                    Result.m806constructorimpl(unit);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
                throw e;
            }
        }
        b.b(obj);
        Context applicationContext = context.getApplicationContext();
        Application application2 = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application2 == null) {
            application2 = AppConfig.INSTANCE.getApplication();
        }
        qx4 qx4Var2 = new qx4(application2);
        try {
            mainActivityPlayerInitializer$create$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            mainActivityPlayerInitializer$create$1.L$1 = SpillingKt.nullOutSpilledVariable(application2);
            mainActivityPlayerInitializer$create$1.L$2 = qx4Var2;
            mainActivityPlayerInitializer$create$1.label = 1;
            if (qx4Var2.a(mainActivityPlayerInitializer$create$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        } catch (Exception e2) {
            e = e2;
            qx4Var = qx4Var2;
            qx4Var.getClass();
            px8 px8Var3 = Result.Companion;
            aa4 aa4Var2 = tt8.a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("AliYunInit", "-1");
            appConfig = AppConfig.INSTANCE;
            linkedHashMap2.put("AliStatus", Integer.valueOf(appConfig.getInitAliPlayerSDK()));
            linkedHashMap2.put(TrackingParamKeys.APP_PROCESS_ID, Integer.valueOf(Process.myPid()));
            Unit unit3 = Unit.a;
            aa4Var2.m("m_performance_event", "rs_player", linkedHashMap2);
            if (appConfig.getInitAliPlayerSDK() == 0) {
                application = qx4Var.a;
                if (application instanceof VictorApplication) {
                    victorApplication = (VictorApplication) application;
                } else {
                    victorApplication = null;
                }
                if (victorApplication != null) {
                    victorApplication.a();
                }
            }
            firebaseCrashlyticsC = ap3.c();
            if (firebaseCrashlyticsC != null) {
                firebaseCrashlyticsC.recordException(e);
                unit = Unit.a;
            }
            Result.m806constructorimpl(unit);
            throw e;
        }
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
