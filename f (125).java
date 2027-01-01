package com.newleaf.app.android.victor.ad;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.manager.l;
import defpackage.aj1;
import defpackage.b17;
import defpackage.c0;
import defpackage.ck6;
import defpackage.do3;
import defpackage.dv9;
import defpackage.enb;
import defpackage.ez9;
import defpackage.gz6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.jw;
import defpackage.lt8;
import defpackage.oc;
import defpackage.pc;
import defpackage.q;
import defpackage.qc;
import defpackage.rc;
import defpackage.rv;
import defpackage.v10;
import defpackage.xh5;
import defpackage.xw5;
import defpackage.xxa;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.StartupInitializer;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public static final LinkedHashSet a = new LinkedHashSet();
    public static String b = "";
    public static String c = "";
    public static boolean d;
    public static qc e;
    public static long f;

    public static pc a() {
        String adjoeSdkHash;
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        if (userInfoB == null || (adjoeSdkHash = userInfoB.getAdjoeSdkHash()) == null) {
            adjoeSdkHash = "";
        }
        if (adjoeSdkHash.length() == 0) {
            rv.C("AdJoeOfferWallManager", "buildPlaytimeOptions but sdk hash is empty!!!");
            return null;
        }
        String strA = lVar.A();
        if (strA.length() == 0) {
            rv.C("AdJoeOfferWallManager", "buildPlaytimeOptions but userId is empty, sdkHash=".concat(g(adjoeSdkHash)));
            return null;
        }
        PlaytimeParams.Builder builder = new PlaytimeParams.Builder();
        builder.uaSubPublisherCleartext = "reelShort";
        builder.placement = "earn_reward";
        PlaytimeParams playtimeParams = new PlaytimeParams(builder);
        PlaytimeOptions playtimeOptions = new PlaytimeOptions();
        playtimeOptions.setUserId(strA);
        playtimeOptions.sdkHash = adjoeSdkHash;
        playtimeOptions.e = playtimeParams;
        return new pc(playtimeOptions, js1.i(strA, SubSlotAdStatusManager.SPLIT_S, adjoeSdkHash), do3.j("userId=", jl5.f(strA.length(), "len=", ", tail=", ez9.L(strA)), ", sdkHash=", g(adjoeSdkHash)));
    }

    public static void b(qc qcVar) {
        if (e == qcVar) {
            e = null;
        }
    }

    public static boolean c(qc qcVar, AdJoeOfferWallManager$ShowResult adJoeOfferWallManager$ShowResult, String str) {
        xh5 xh5Var = qcVar.d;
        long j = qcVar.a;
        if (e != qcVar) {
            rv.S("AdJoeOfferWallManager", "AdJoe " + str + " ignored, request already changed, requestId=" + j);
            return false;
        }
        if (((kotlinx.coroutines.d) xh5Var).isActive()) {
            return ((aj1) xh5Var).e0(adJoeOfferWallManager$ShowResult);
        }
        rv.S("AdJoeOfferWallManager", "AdJoe " + str + " ignored, task already completed, requestId=" + j);
        return false;
    }

    public static void d(qc qcVar, boolean z) {
        xw5 xw5Var = qcVar.e;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        if (z) {
            qcVar.e = null;
        }
        e(qcVar);
    }

    public static void e(qc qcVar) {
        Handler handler;
        a aVar = qcVar.f;
        if (aVar != null && (handler = qcVar.g) != null) {
            handler.removeCallbacks(aVar);
        }
        qcVar.f = null;
        qcVar.g = null;
    }

    public static boolean f(String str) {
        if (d) {
            return true;
        }
        try {
            jw.k(AppConfig.INSTANCE.getApplication()).n(StartupInitializer.class);
            d = true;
            rv.S("AdJoeOfferWallManager", "AdJoe StartupInitializer init success, from=".concat(str));
            return true;
        } catch (Exception e2) {
            String simpleName = e2.getClass().getSimpleName();
            String message = e2.getMessage();
            StringBuilder sbO = dv9.o("AdJoe StartupInitializer init fail, from=", str, ", type=", simpleName, ", msg=");
            sbO.append(message);
            rv.C("AdJoeOfferWallManager", sbO.toString());
            return false;
        }
    }

    public static String g(String str) {
        return jl5.f(str.length(), "len=", ", tail=", ez9.L(str));
    }

    public static qc h(String str) {
        qc qcVar = e;
        if (qcVar == null) {
            rv.S("AdJoeOfferWallManager", "AdJoe " + str + " ignored, current show task is null");
            return null;
        }
        if (((kotlinx.coroutines.d) qcVar.d).isActive()) {
            return qcVar;
        }
        rv.S("AdJoeOfferWallManager", "AdJoe " + str + " ignored, task already completed, requestId=" + qcVar.a);
        return null;
    }

    public static boolean i(FragmentActivity fragmentActivity, String str) {
        int iHashCode = fragmentActivity.hashCode();
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            boolean zIsFinishing = fragmentActivity.isFinishing();
            boolean zIsDestroyed = fragmentActivity.isDestroyed();
            StringBuilder sbL = v10.l(iHashCode, "AdJoe ", str, " aborted, activity unavailable, activityHash=", ", isFinishing=");
            sbL.append(zIsFinishing);
            sbL.append(", isDestroyed=");
            sbL.append(zIsDestroyed);
            rv.C("AdJoeOfferWallManager", sbL.toString());
            return false;
        }
        if (fragmentActivity.getLifecycle().b() != Lifecycle$State.DESTROYED) {
            return true;
        }
        rv.C("AdJoeOfferWallManager", "AdJoe " + str + " aborted, lifecycle destroyed, activityHash=" + iHashCode);
        return false;
    }

    public static void j() {
        rv.C("AdJoeOfferWallManager", "AdJoe request failure");
        k(new q(8));
    }

    public static void k(Function0 function0) {
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
            return;
        }
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.post(new oc(1, function0));
        } else {
            rv.C("AdJoeOfferWallManager", "runOnMainThread fail, mainHandler is null");
            new Handler(Looper.getMainLooper()).post(new oc(0, function0));
        }
    }

    public static void l(String str) {
        lt8.a.I("m_custom_event", "adjoe_info", jl5.o("_action", str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [com.newleaf.app.android.victor.ad.a, java.lang.Runnable] */
    public static void m(FragmentActivity fragmentActivity, enb enbVar) {
        final qc qcVar;
        Handler handler;
        if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            k(new c0(1, fragmentActivity, enbVar));
            return;
        }
        int iHashCode = fragmentActivity.hashCode();
        if (!i(fragmentActivity, "showAdJoe start")) {
            j();
            return;
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        LinkedHashSet linkedHashSet = a;
        if (!linkedHashSet.contains(numValueOf)) {
            linkedHashSet.add(Integer.valueOf(iHashCode));
            try {
                fragmentActivity.getLifecycle().a(new rc(iHashCode, 0));
            } catch (Exception e2) {
                linkedHashSet.remove(Integer.valueOf(iHashCode));
                String simpleName = e2.getClass().getSimpleName();
                String message = e2.getMessage();
                StringBuilder sbN = dv9.n(iHashCode, "AdJoe lifecycle observer register fail, activityHash=", ", type=", simpleName, ", msg=");
                sbN.append(message);
                rv.C("AdJoeOfferWallManager", sbN.toString());
            }
        }
        pc pcVarA = a();
        if (pcVarA == null) {
            j();
            return;
        }
        String str = pcVarA.c;
        if (!f("showAdJoe")) {
            l("show_fail");
            j();
            return;
        }
        qc qcVar2 = e;
        if (qcVar2 != null) {
            int i2 = qcVar2.b;
            long j = qcVar2.a;
            boolean z = qcVar2.f3952h;
            StringBuilder sbM = jl5.m(iHashCode, i2, "showAdJoe ignored, request is running, activityHash=", ", runningActivityHash=", ", runningRequestId=");
            sbM.append(j);
            sbM.append(", timeoutNotified=");
            sbM.append(z);
            rv.S("AdJoeOfferWallManager", sbM.toString());
            if (qcVar2.f3952h) {
                j();
            }
            qcVar = null;
        } else {
            long j2 = f + 1;
            f = j2;
            qcVar = new qc(j2, iHashCode, str);
            e = qcVar;
        }
        if (qcVar == null) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, new AdJoeOfferWallManager$observeShowResult$1(qcVar, null), new AdJoeOfferWallManager$observeShowResult$2(qcVar, null));
        try {
            Playtime.setCatalogListener(new ck6(4));
            rv.S("AdJoeOfferWallManager", "AdJoe global CatalogListener set for showCatalog");
            if (!n(qcVar, fragmentActivity)) {
                c(qcVar, AdJoeOfferWallManager$ShowResult.LAUNCH_FAILED, "showLoadingDialog fail");
                return;
            }
            enbVar.invoke();
            e(qcVar);
            ?? r9 = new Runnable() { // from class: com.newleaf.app.android.victor.ad.a
                @Override // java.lang.Runnable
                public final void run() {
                    qc qcVar3 = qcVar;
                    long j3 = qcVar3.a;
                    LinkedHashSet linkedHashSet2 = f.a;
                    if (f.e != qcVar3) {
                        dv9.s(j3, "AdJoe timeout ignored, request already changed, requestId=", "AdJoeOfferWallManager");
                        return;
                    }
                    if (!((kotlinx.coroutines.d) qcVar3.d).isActive()) {
                        dv9.s(j3, "AdJoe timeout ignored, task already completed, requestId=", "AdJoeOfferWallManager");
                        return;
                    }
                    if (qcVar3.f3952h) {
                        dv9.s(j3, "AdJoe timeout ignored, timeout already notified, requestId=", "AdJoeOfferWallManager");
                        return;
                    }
                    qcVar3.f3952h = true;
                    rv.C("AdJoeOfferWallManager", "showAdJoe timeout, catalog not opened in 30000ms, release current task");
                    if (f.c(qcVar3, AdJoeOfferWallManager$ShowResult.LAUNCH_FAILED, "timeout")) {
                        f.l("show_fail");
                        f.b(qcVar3);
                        f.d(qcVar3, true);
                        f.j();
                    }
                }
            };
            qcVar.f = r9;
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler == null) {
                handler = mainHandler;
                Handler handler2 = new Handler(Looper.getMainLooper());
                rv.C("AdJoeOfferWallManager", "showAdJoe timeout use fallback main handler");
                handler = handler2;
            }
            handler = mainHandler;
            qcVar.g = handler;
            handler.postDelayed(r9, 30000L);
            Context applicationContext = fragmentActivity.getApplicationContext();
            rv.S("AdJoeOfferWallManager", "showAdJoe prepare launch, activityHash=" + iHashCode + ", requestId=" + qcVar.a + ", " + str);
            Playtime.showCatalog(fragmentActivity, pcVarA.a, new b17(iHashCode, qcVar, pcVarA, applicationContext));
        } catch (Exception e3) {
            String simpleName2 = e3.getClass().getSimpleName();
            String message2 = e3.getMessage();
            StringBuilder sbO = dv9.o("showAdJoe exception, ", str, ", type=", simpleName2, ", msg=");
            sbO.append(message2);
            rv.C("AdJoeOfferWallManager", sbO.toString());
            l("show_fail");
            c(qcVar, AdJoeOfferWallManager$ShowResult.LAUNCH_FAILED, "showCatalog exception");
        }
    }

    public static boolean n(qc qcVar, FragmentActivity fragmentActivity) {
        if (!i(fragmentActivity, "showLoadingDialog")) {
            return false;
        }
        try {
            xw5 xw5Var = qcVar.e;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            xw5 xw5Var2 = new xw5(fragmentActivity);
            xw5Var2.setCancelable(false);
            xw5Var2.show();
            qcVar.e = xw5Var2;
            return true;
        } catch (Exception e2) {
            qcVar.e = null;
            int i2 = qcVar.b;
            long j = qcVar.a;
            String simpleName = e2.getClass().getSimpleName();
            String message = e2.getMessage();
            StringBuilder sb = new StringBuilder("showAdJoe loading dialog show fail, activityHash=");
            sb.append(i2);
            sb.append(", requestId=");
            sb.append(j);
            rv.C("AdJoeOfferWallManager", v10.j(sb, ", type=", simpleName, ", msg=", message));
            return false;
        }
    }

    public static void o() {
        if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            k(new q(7));
            return;
        }
        pc pcVarA = a();
        if (pcVarA == null) {
            return;
        }
        String str = pcVarA.c;
        String str2 = pcVarA.b;
        if (!f("warmUpPlaytimeOptions")) {
            l("init_fail");
            return;
        }
        if (str2.equals(c) || str2.equals(b)) {
            return;
        }
        b = str2;
        rv.S("AdJoeOfferWallManager", "warmUpPlaytimeOptions start warm up, ".concat(str));
        try {
            Playtime.setPlaytimeOptions(pcVarA.a, new gz6(pcVarA, 3));
        } catch (Exception e2) {
            if (Intrinsics.b(b, str2)) {
                b = "";
            }
            String simpleName = e2.getClass().getSimpleName();
            String message = e2.getMessage();
            StringBuilder sbO = dv9.o("warmUpPlaytimeOptions exception, ", str, ", type=", simpleName, ", msg=");
            sbO.append(message);
            rv.C("AdJoeOfferWallManager", sbO.toString());
            l("init_fail");
        }
    }
}
