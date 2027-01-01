package com.newleaf.app.android.victor.ad;

import android.os.Handler;
import android.os.SystemClock;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import defpackage.dv9;
import defpackage.hf6;
import defpackage.lt8;
import defpackage.ny8;
import defpackage.ofa;
import defpackage.rs9;
import defpackage.rv;
import defpackage.s2b;
import defpackage.tg;
import defpackage.uc;
import defpackage.ug;
import kotlin.Lazy;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k extends RewardedAdLoadCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FullScreenContentCallback c;

    public /* synthetic */ k(FullScreenContentCallback fullScreenContentCallback, boolean z, int i2) {
        this.a = i2;
        this.c = fullScreenContentCallback;
        this.b = z;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        int i2 = this.a;
        FullScreenContentCallback fullScreenContentCallback = this.c;
        loadAdError.getClass();
        switch (i2) {
            case 0:
                ny8 ny8Var = (ny8) fullScreenContentCallback;
                ug.a(ny8Var.e, "rewarded", ny8Var.l, loadAdError);
                String str = ny8Var.e;
                String str2 = ny8Var.l;
                String message = loadAdError.getMessage();
                uc ucVar = ny8Var.f3768h;
                StringBuilder sbO = dv9.o("RewardAdLoader: load ad fail adUnitId=", str2, "  msg=", message, " adListener = ");
                sbO.append(ucVar);
                rv.r(str, sbO.toString());
                ny8Var.n = false;
                ny8.e(ny8Var, "fail", null, "load_fail", loadAdError.getMessage(), 2);
                uc ucVar2 = ny8Var.f3768h;
                if (ucVar2 != null) {
                    ucVar2.s(loadAdError, ny8Var.l, AdFormat.REWARDED);
                }
                int i3 = ny8Var.j + 1;
                ny8Var.j = i3;
                if (i3 > ny8Var.f3769i) {
                    ny8Var.j = 0;
                } else {
                    Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                    if (mainHandler != null) {
                        mainHandler.postDelayed(ny8Var.m, ny8Var.k);
                    }
                }
                break;
            default:
                rs9 rs9Var = (rs9) fullScreenContentCallback;
                String str3 = rs9Var.a;
                String str4 = rs9Var.f4073h;
                if (str4 == null) {
                    str4 = "";
                }
                ug.a(str3, "rewarded_split_ab", str4, loadAdError);
                String str5 = rs9Var.f4073h;
                String message2 = loadAdError.getMessage();
                uc ucVar3 = rs9Var.q;
                StringBuilder sbO2 = dv9.o("load ad fail adUnitId=", str5, "  msg=", message2, " adListener = ");
                sbO2.append(ucVar3);
                rs9Var.c(sbO2.toString());
                rs9Var.f4074i = false;
                rs9.d(rs9Var, "fail", null, "load_fail", loadAdError.getMessage(), 2);
                uc ucVar4 = rs9Var.q;
                if (ucVar4 != null) {
                    String str6 = rs9Var.f4073h;
                    ucVar4.s(loadAdError, str6 != null ? str6 : "", AdFormat.REWARDED);
                }
                int i4 = rs9Var.e + 1;
                rs9Var.e = i4;
                if (i4 > rs9Var.d) {
                    rs9Var.e = 0;
                } else {
                    Handler mainHandler2 = AppConfig.INSTANCE.getMainHandler();
                    if (mainHandler2 != null) {
                        mainHandler2.postDelayed(rs9Var.g, rs9Var.f);
                    }
                }
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(RewardedAd rewardedAd) {
        uc ucVar;
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        ResponseInfo responseInfo3;
        uc ucVar2;
        ResponseInfo responseInfo4;
        ResponseInfo responseInfo5;
        ResponseInfo responseInfo6;
        int i2 = this.a;
        boolean z = this.b;
        FullScreenContentCallback fullScreenContentCallback = this.c;
        switch (i2) {
            case 0:
                RewardedAd rewardedAd2 = rewardedAd;
                rewardedAd2.getClass();
                ny8 ny8Var = (ny8) fullScreenContentCallback;
                try {
                    ug.b(ny8Var.e, "rewarded", ny8Var.l, rewardedAd2.getResponseInfo());
                    ny8Var.n = false;
                    ny8Var.j = 0;
                    ny8Var.f = rewardedAd2;
                    ny8Var.o = SystemClock.elapsedRealtime();
                    String str = ny8Var.e;
                    String strA = ny8.a(rewardedAd2);
                    String str2 = ny8Var.l;
                    RewardedAd rewardedAd3 = ny8Var.f;
                    String mediationAdapterClassName = (rewardedAd3 == null || (responseInfo3 = rewardedAd3.getResponseInfo()) == null) ? null : responseInfo3.getMediationAdapterClassName();
                    rv.r(str, "RewardAdLoader: " + strA + "request reward ad success adUnitId=" + str2 + "  adapter=" + mediationAdapterClassName + " adListener = " + ny8Var.f3768h);
                    if (ny8Var.r != 0) {
                        tg tgVarO = ofa.O(rewardedAd2.getResponseInfo());
                        Double d = tgVarO.a;
                        String str3 = tgVarO.b;
                        String str4 = tgVarO.c;
                        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                        String str5 = ny8Var.l;
                        RewardedAd rewardedAd4 = ny8Var.f;
                        String mediationAdapterClassName2 = (rewardedAd4 == null || (responseInfo2 = rewardedAd4.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
                        Integer numValueOf = Integer.valueOf((int) (System.currentTimeMillis() - ny8Var.r));
                        RewardedAd rewardedAd5 = ny8Var.f;
                        com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "preload", null, null, str5, mediationAdapterClassName2, null, null, null, null, null, null, numValueOf, null, null, 0, null, (rewardedAd5 == null || (responseInfo = rewardedAd5.getResponseInfo()) == null) ? null : responseInfo.getResponseId(), null, null, null, null, null, d, str3, str4, null, 37681126);
                        Lazy lazy = s2b.a;
                        if (!s2b.p(ny8Var.d)) {
                            Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, null, null, new RewardAdLoader$loadRewardAd$2$onAdLoaded$1$1(ny8Var, d, null));
                        }
                    }
                    rewardedAd2.setOnPaidEventListener(new hf6(this, ny8Var, rewardedAd2, 8));
                    if (z && (ucVar = ny8Var.f3768h) != null) {
                        ucVar.t(ny8Var.l);
                        break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            default:
                RewardedAd rewardedAd6 = rewardedAd;
                rewardedAd6.getClass();
                rs9 rs9Var = (rs9) fullScreenContentCallback;
                try {
                    String str6 = rs9Var.a;
                    String str7 = rs9Var.f4073h;
                    String str8 = "";
                    if (str7 == null) {
                        str7 = "";
                    }
                    ug.b(str6, "rewarded_split_ab", str7, rewardedAd6.getResponseInfo());
                    rs9Var.f4074i = false;
                    rs9Var.e = 0;
                    rs9Var.c = rewardedAd6;
                    rs9Var.j = SystemClock.elapsedRealtime();
                    String strA2 = rs9.a(rewardedAd6);
                    String str9 = rs9Var.f4073h;
                    RewardedAd rewardedAd7 = rs9Var.c;
                    String mediationAdapterClassName3 = (rewardedAd7 == null || (responseInfo6 = rewardedAd7.getResponseInfo()) == null) ? null : responseInfo6.getMediationAdapterClassName();
                    rs9Var.c(strA2 + "request reward ad success adUnitId=" + str9 + "  adapter=" + mediationAdapterClassName3 + " adListener = " + rs9Var.q);
                    if (rs9Var.m != 0) {
                        tg tgVarO2 = ofa.O(rewardedAd6.getResponseInfo());
                        Double d2 = tgVarO2.a;
                        String str10 = tgVarO2.b;
                        String str11 = tgVarO2.c;
                        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                        String str12 = rs9Var.f4073h;
                        RewardedAd rewardedAd8 = rs9Var.c;
                        String mediationAdapterClassName4 = (rewardedAd8 == null || (responseInfo5 = rewardedAd8.getResponseInfo()) == null) ? null : responseInfo5.getMediationAdapterClassName();
                        Integer numValueOf2 = Integer.valueOf((int) (System.currentTimeMillis() - rs9Var.m));
                        RewardedAd rewardedAd9 = rs9Var.c;
                        com.newleaf.app.android.victor.report.kissreport.c.n1(cVar2, "preload", null, null, str12, mediationAdapterClassName4, null, null, null, null, null, null, numValueOf2, null, null, 0, null, (rewardedAd9 == null || (responseInfo4 = rewardedAd9.getResponseInfo()) == null) ? null : responseInfo4.getResponseId(), null, null, null, null, null, d2, str10, str11, null, 37681126);
                        Lazy lazy3 = s2b.a;
                        if (!s2b.k().a("ecpm_report_recordAB", false).booleanValue()) {
                            Lazy lazy4 = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, null, null, new SplitABRewardAdLoader$loadRewardAd$1$onAdLoaded$1$1(rs9Var, d2, null));
                        }
                    }
                    rewardedAd6.setOnPaidEventListener(new hf6(this, rs9Var, rewardedAd6, 10));
                    if (z && (ucVar2 = rs9Var.q) != null) {
                        String str13 = rs9Var.f4073h;
                        if (str13 != null) {
                            str8 = str13;
                        }
                        ucVar2.t(str8);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    th.printStackTrace();
                    rs9Var.c("onAdLoaded  Exception=" + th);
                    Unit unit2 = Unit.a;
                }
                break;
        }
    }
}
