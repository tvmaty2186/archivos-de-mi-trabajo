package defpackage;

import android.os.SystemClock;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAdPreloader;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.report.kissreport.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pg implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;

    public /* synthetic */ pg(g gVar, int i2) {
        this.a = i2;
        this.b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RewardedAd rewardedAd;
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        ResponseInfo responseInfo3;
        RewardedAd rewardedAd2;
        ResponseInfo responseInfo4;
        ResponseInfo responseInfo5;
        ResponseInfo responseInfo6;
        int i2 = this.a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                c55 c55VarC = gVar.c();
                String str = (String) gVar.b.getValue();
                c55VarC.getClass();
                str.getClass();
                c55VarC.a = str;
                c55 c55VarF = gVar.f();
                String str2 = (String) gVar.c.getValue();
                c55VarF.getClass();
                str2.getClass();
                c55VarF.a = str2;
                c cVar = lt8.a;
                c.n1(cVar, "request", null, null, gVar.c().a, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 67108854);
                c.n1(cVar, "request", null, null, gVar.f().a, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 67108854);
                c55 c55VarC2 = gVar.c();
                PreloadConfiguration preloadConfigurationBuild = new PreloadConfiguration.Builder(c55VarC2.a).setBufferSize(2).build();
                preloadConfigurationBuild.getClass();
                InterstitialAdPreloader.start(c55VarC2.a, preloadConfigurationBuild, new a55(c55VarC2));
                c55 c55VarF2 = gVar.f();
                PreloadConfiguration preloadConfigurationBuild2 = new PreloadConfiguration.Builder(c55VarF2.a).setBufferSize(2).build();
                preloadConfigurationBuild2.getClass();
                InterstitialAdPreloader.start(c55VarF2.a, preloadConfigurationBuild2, new a55(c55VarF2));
                gVar.f1907i = true;
                break;
            case 1:
                gVar.h().b(false);
                break;
            case 2:
                gVar.d().d(false);
                gVar.g().d(false);
                break;
            default:
                if (g.l()) {
                    rs9 rs9VarH = gVar.h();
                    rs9VarH.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j = rs9VarH.j;
                    if (jElapsedRealtime - j > rs9VarH.o && j != 0 && !rs9VarH.l && (rewardedAd2 = rs9VarH.c) != null && !rs9VarH.f4074i) {
                        String strA = rs9.a(rewardedAd2);
                        String str3 = rs9VarH.f4073h;
                        RewardedAd rewardedAd3 = rs9VarH.c;
                        rs9VarH.c(do3.k(strA, "ad expired adUnitId = ", str3, "  responseId = ", (rewardedAd3 == null || (responseInfo6 = rewardedAd3.getResponseInfo()) == null) ? null : responseInfo6.getResponseId()));
                        c cVar2 = lt8.a;
                        String str4 = rs9VarH.f4073h;
                        RewardedAd rewardedAd4 = rs9VarH.c;
                        String mediationAdapterClassName = (rewardedAd4 == null || (responseInfo5 = rewardedAd4.getResponseInfo()) == null) ? null : responseInfo5.getMediationAdapterClassName();
                        RewardedAd rewardedAd5 = rs9VarH.c;
                        c.n1(cVar2, "ad_invalid", null, null, str4, mediationAdapterClassName, null, null, null, null, null, null, null, null, null, 0, null, (rewardedAd5 == null || (responseInfo4 = rewardedAd5.getResponseInfo()) == null) ? null : responseInfo4.getResponseId(), null, null, null, null, null, null, null, null, null, 67043302);
                        rs9VarH.c = null;
                        rs9VarH.b(false);
                    }
                } else {
                    ny8 ny8VarD = gVar.d();
                    if (ny8VarD != null) {
                        ny8VarD.c();
                    }
                    ny8 ny8VarG = gVar.g();
                    if (ny8VarG != null) {
                        ny8VarG.c();
                    }
                }
                my8 my8Var = gVar.n;
                if (my8Var != null) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j2 = my8Var.c;
                    if (jElapsedRealtime2 - j2 > my8Var.l && j2 != 0 && !my8Var.j && (rewardedAd = my8Var.g) != null) {
                        String str5 = my8Var.a;
                        String strA2 = my8.a(rewardedAd);
                        String str6 = my8Var.b;
                        RewardedAd rewardedAd6 = my8Var.g;
                        String responseId = (rewardedAd6 == null || (responseInfo3 = rewardedAd6.getResponseInfo()) == null) ? null : responseInfo3.getResponseId();
                        StringBuilder sbO = dv9.o("RewardAdLoader ", strA2, "ad expired adUnitId = ", str6, "  responseId = ");
                        sbO.append(responseId);
                        rv.S(str5, sbO.toString());
                        c cVar3 = lt8.a;
                        String str7 = my8Var.b;
                        RewardedAd rewardedAd7 = my8Var.g;
                        String mediationAdapterClassName2 = (rewardedAd7 == null || (responseInfo2 = rewardedAd7.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
                        RewardedAd rewardedAd8 = my8Var.g;
                        c.n1(cVar3, "ad_invalid", null, null, str7, mediationAdapterClassName2, null, null, null, null, null, null, null, null, null, 0, null, (rewardedAd8 == null || (responseInfo = rewardedAd8.getResponseInfo()) == null) ? null : responseInfo.getResponseId(), null, null, null, null, null, null, null, null, null, 67043302);
                        my8Var.g = null;
                        break;
                    }
                }
                break;
        }
    }
}
