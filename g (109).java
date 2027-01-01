package com.newleaf.app.android.victor.ad;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.c55;
import defpackage.da8;
import defpackage.db;
import defpackage.fa4;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.my8;
import defpackage.n39;
import defpackage.ny8;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pg;
import defpackage.ps6;
import defpackage.q;
import defpackage.qc4;
import defpackage.rea;
import defpackage.rs9;
import defpackage.rv;
import defpackage.sg;
import defpackage.tc2;
import defpackage.u82;
import defpackage.uc;
import defpackage.xw5;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g {
    public static final Lazy u = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new q(15));
    public RewardedAd a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1907i;
    public uc j;
    public my8 n;
    public long q;
    public final tc2 r;
    public xw5 s;
    public final sg t;
    public final Lazy b = kotlin.a.b(new q(16));
    public final Lazy c = kotlin.a.b(new q(17));
    public final int d = 1;
    public final int e = 2;
    public final int f = 3;
    public int g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1906h = 1099;
    public final Lazy k = kotlin.a.b(new q(this, 18));
    public final Lazy l = kotlin.a.b(new q(this, 19));
    public final Lazy m = kotlin.a.b(new q(20));
    public final Lazy o = kotlin.a.b(new q(this, 21));
    public final Lazy p = kotlin.a.b(new q(this, 22));

    public g() {
        Looper mainLooper = Looper.getMainLooper();
        mainLooper.getClass();
        this.r = new tc2(mainLooper, 1099, new db(this, 6));
        this.t = new sg(this, 0);
    }

    public static final void a(g gVar, Activity activity, InitializationStatus initializationStatus) {
        gVar.getClass();
        rv.r("AdmobAdManager", "AdmobManager init success " + MobileAds.getVersion());
        initializationStatus.getClass();
        Map<String, AdapterStatus> adapterStatusMap = initializationStatus.getAdapterStatusMap();
        adapterStatusMap.getClass();
        rv.S("AdmobAdManager", "AdmobInitialization: adapterCount=" + adapterStatusMap.size());
        for (Map.Entry<String, AdapterStatus> entry : adapterStatusMap.entrySet()) {
            entry.getKey();
            entry.getValue();
        }
        ArrayList arrayList = new ArrayList();
        Map<String, AdapterStatus> adapterStatusMap2 = initializationStatus.getAdapterStatusMap();
        adapterStatusMap2.getClass();
        for (Map.Entry<String, AdapterStatus> entry2 : adapterStatusMap2.entrySet()) {
            AdapterState adapterState = new AdapterState();
            adapterState.setName(entry2.getKey());
            adapterState.setStatus(entry2.getValue().getInitializationState().name());
            adapterState.setLatency(entry2.getValue().getLatency());
            arrayList.add(adapterState);
        }
        gVar.g = gVar.f;
        if (gVar.q != 0) {
            com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "sdk_init_done", null, null, null, null, null, null, null, null, null, null, Integer.valueOf((int) (System.currentTimeMillis() - gVar.q)), null, null, 0, null, null, null, qc4.a.toJson(arrayList), null, null, null, null, null, null, null, 66844670);
        }
        abc.I(activity);
    }

    public static Activity b() {
        ps6 ps6Var = os6.a;
        if (ps6Var.i()) {
            return ps6Var.e();
        }
        if (ps6Var.d() != null) {
            return ps6Var.d();
        }
        return null;
    }

    public static boolean l() {
        try {
            UserInfo userInfoB = xxa.a.B();
            String incentive_video_ad_unit = userInfoB != null ? userInfoB.getIncentive_video_ad_unit() : null;
            return incentive_video_ad_unit != null && incentive_video_ad_unit.length() > 0;
        } catch (Exception e) {
            rv.S("AdmobAdManager", "isSplitRewardAdTest Exception=" + e);
            return false;
        }
    }

    public static void q(String str) {
        com.newleaf.app.android.victor.report.kissreport.c.r(lt8.a, "-100000", str, null, null, null, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
    }

    public final c55 c() {
        return (c55) this.o.getValue();
    }

    public final ny8 d() {
        return (ny8) this.k.getValue();
    }

    public final int e() {
        return this.g;
    }

    public final c55 f() {
        return (c55) this.p.getValue();
    }

    public final ny8 g() {
        return (ny8) this.l.getValue();
    }

    public final rs9 h() {
        return (rs9) this.m.getValue();
    }

    public final boolean i() {
        if (l()) {
            return (d().f == null && g().f == null && h().c == null) ? false : true;
        }
        if (d().f == null && g().f == null) {
            return false;
        }
        return true;
    }

    public final void j(Activity activity) {
        activity.getClass();
        pa2 pa2Var = ow2.a;
        ki1.C(fa4.a, u82.b, null, new AdmobAdManager$init$1(this, activity, null), 2);
    }

    public final void k(boolean z) {
        Handler mainHandler;
        UserInfo userInfoB = xxa.a.B();
        int i2 = 0;
        if (((userInfoB != null ? userInfoB.getHasInsertScreenAdv() : 0) == 1 || z) && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
            mainHandler.post(new pg(this, i2));
        }
    }

    public final void m() {
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.post(new pg(this, 3));
        }
    }

    public final void n(boolean z) {
        if (this.g == this.d && b() != null) {
            Activity activityB = b();
            activityB.getClass();
            j(activityB);
        } else if (b() == null) {
            if (this.j != null) {
                rea.g(R.string.video_not_ready);
            }
        } else if (l()) {
            h().b(z);
        } else {
            d().d(z);
            g().d(false);
        }
    }

    public final void o(uc ucVar) {
        ucVar.getClass();
        this.j = ucVar;
        ny8 ny8VarD = d();
        sg sgVar = this.t;
        ny8VarD.f3768h = sgVar;
        g().f3768h = sgVar;
        c().d = sgVar;
        f().d = sgVar;
        h().q = sgVar;
        my8 my8Var = this.n;
        if (my8Var != null) {
            my8Var.k = sgVar;
        }
    }

    public final void p() {
        this.j = null;
        d().f3768h = null;
        g().f3768h = null;
        c().d = null;
        f().d = null;
        h().q = null;
        my8 my8Var = this.n;
        if (my8Var != null) {
            my8Var.k = null;
        }
        try {
            xw5 xw5Var = this.s;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            this.s = null;
        } catch (Exception unused) {
        }
    }

    public final void r(AdReportInfo adReportInfo, boolean z) {
        Unit unit = null;
        Unit unit2 = null;
        try {
            xw5 xw5Var = this.s;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            this.s = null;
        } catch (Exception unused) {
        }
        if (z) {
            Activity activityD = os6.a.d();
            xw5 xw5Var2 = activityD != null ? new xw5(activityD) : null;
            this.s = xw5Var2;
            if (xw5Var2 != null) {
                xw5Var2.show();
            }
        }
        my8 my8Var = this.n;
        if ((my8Var != null ? my8Var.g : null) != null) {
            this.a = my8Var != null ? my8Var.g : null;
            if (my8Var != null) {
                my8Var.f3684h = adReportInfo;
                n39.o().getClass();
                if (b() == null) {
                    rea.g(R.string.video_not_ready);
                    return;
                }
                RewardedAd rewardedAd = my8Var.g;
                if (rewardedAd != null) {
                    rewardedAd.setFullScreenContentCallback(my8Var);
                    rv.r(my8Var.a, "RewardAdLoader: " + my8.a(my8Var.g) + "User show the reward ad.   adUnitId=" + my8Var.b);
                    n39.o().getClass();
                    Activity activityB = b();
                    if (activityB != null) {
                        my8.c(my8Var, "show", null, null, 14);
                        RewardedAd rewardedAd2 = my8Var.g;
                        if (rewardedAd2 != null) {
                            rewardedAd2.show(activityB, new da8(my8Var, 8));
                            unit = Unit.a;
                        }
                        if (unit != null) {
                            return;
                        }
                    }
                    rea.g(R.string.video_not_ready);
                    return;
                }
                return;
            }
            return;
        }
        if (!l()) {
            ny8 ny8VarD = d();
            if ((ny8VarD != null ? ny8VarD.f : null) != null) {
                ny8 ny8VarD2 = d();
                this.a = ny8VarD2 != null ? ny8VarD2.f : null;
                ny8 ny8VarD3 = d();
                if (ny8VarD3 != null) {
                    ny8VarD3.f(adReportInfo);
                    return;
                }
                return;
            }
            ny8 ny8VarG = g();
            if ((ny8VarG != null ? ny8VarG.f : null) != null) {
                ny8 ny8VarG2 = g();
                this.a = ny8VarG2 != null ? ny8VarG2.f : null;
                ny8 ny8VarG3 = g();
                if (ny8VarG3 != null) {
                    ny8VarG3.f(adReportInfo);
                    return;
                }
                return;
            }
            ArrayList arrayList = com.newleaf.app.android.victor.ad.backup.a.a;
            if (com.newleaf.app.android.victor.ad.backup.a.c()) {
                com.newleaf.app.android.victor.ad.backup.a.d(adReportInfo, null);
                return;
            }
            rea.g(R.string.video_not_ready);
            xw5 xw5Var3 = this.s;
            if (xw5Var3 != null) {
                xw5Var3.dismiss();
            }
            this.s = null;
            n(false);
            rv.r("AdmobAdManager", "AdmobManager The rewarded ad wasn't ready yet.");
            return;
        }
        if (d().f != null) {
            this.a = d().f;
            d().f(adReportInfo);
            return;
        }
        if (g().f != null) {
            this.a = g().f;
            g().f(adReportInfo);
            return;
        }
        if (h().c == null) {
            ArrayList arrayList2 = com.newleaf.app.android.victor.ad.backup.a.a;
            if (com.newleaf.app.android.victor.ad.backup.a.c()) {
                com.newleaf.app.android.victor.ad.backup.a.d(adReportInfo, null);
                return;
            }
            rea.g(R.string.video_not_ready);
            xw5 xw5Var4 = this.s;
            if (xw5Var4 != null) {
                xw5Var4.dismiss();
            }
            this.s = null;
            n(false);
            rv.r("AdmobAdManager", "AdmobManager The rewarded split ad wasn't ready yet.");
            return;
        }
        this.a = h().c;
        rs9 rs9VarH = h();
        rs9VarH.n = adReportInfo;
        n39.o().getClass();
        if (b() == null) {
            rea.g(R.string.video_not_ready);
            return;
        }
        RewardedAd rewardedAd3 = rs9VarH.c;
        if (rewardedAd3 != null) {
            rewardedAd3.setFullScreenContentCallback(rs9VarH);
            rs9VarH.c(rs9.a(rs9VarH.c) + "User show the reward ad.   adUnitId=" + rs9VarH.f4073h);
            n39.o().getClass();
            Activity activityB2 = b();
            if (activityB2 != null) {
                rs9.d(rs9VarH, "show", null, null, null, 14);
                RewardedAd rewardedAd4 = rs9VarH.c;
                if (rewardedAd4 != null) {
                    rewardedAd4.show(activityB2, new da8(rs9VarH, 23));
                    unit2 = Unit.a;
                }
                if (unit2 != null) {
                    return;
                }
            }
            rea.g(R.string.video_not_ready);
        }
    }
}
