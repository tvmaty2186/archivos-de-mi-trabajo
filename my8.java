package defpackage;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.ad.j;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class my8 extends FullScreenContentCallback {
    public final String a;
    public String b;
    public long c;
    public long d;
    public int e;
    public final ArrayList f;
    public RewardedAd g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AdReportInfo f3684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kc f3685i;
    public boolean j;
    public uc k;
    public final long l;
    public long m;

    public my8() {
        Lazy lazy = g.u;
        this.a = "AdmobAdManager";
        this.b = "";
        this.f = new ArrayList();
        lc lcVar = lc.c;
        this.f3685i = new kc(lc.d, "admob_reward");
        this.l = 3600000L;
    }

    public static String a(RewardedAd rewardedAd) {
        AdapterResponseInfo loadedAdapterResponseInfo;
        ResponseInfo responseInfo = rewardedAd != null ? rewardedAd.getResponseInfo() : null;
        String adSourceName = (responseInfo == null || (loadedAdapterResponseInfo = responseInfo.getLoadedAdapterResponseInfo()) == null) ? null : loadedAdapterResponseInfo.getAdSourceName();
        String mediationAdapterClassName = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
        if (adSourceName == null || adSourceName.length() == 0) {
            adSourceName = (mediationAdapterClassName == null || mediationAdapterClassName.length() == 0) ? "unknown" : mediationAdapterClassName;
        }
        return yz0.h("adSource=", adSourceName, "  ");
    }

    public static void c(my8 my8Var, String str, String str2, String str3, int i2) {
        Integer numValueOf;
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        String str4 = (i2 & 2) != 0 ? "" : str2;
        String str5 = (i2 & 4) != 0 ? "" : "show_fail";
        String str6 = (i2 & 8) != 0 ? "" : str3;
        my8Var.getClass();
        if (str.equals("start")) {
            my8Var.m = System.currentTimeMillis();
        }
        String responseId = null;
        if (!str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || my8Var.m == 0) {
            numValueOf = null;
        } else {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - my8Var.m);
            my8Var.m = 0L;
            numValueOf = Integer.valueOf(iCurrentTimeMillis);
        }
        c cVar = lt8.a;
        AdReportInfo adReportInfo = my8Var.f3684h;
        Integer numValueOf2 = adReportInfo != null ? Integer.valueOf(adReportInfo.getLocation()) : null;
        String str7 = my8Var.b;
        RewardedAd rewardedAd = my8Var.g;
        String mediationAdapterClassName = (rewardedAd == null || (responseInfo2 = rewardedAd.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
        AdReportInfo adReportInfo2 = my8Var.f3684h;
        String storyId = adReportInfo2 != null ? adReportInfo2.getStoryId() : null;
        AdReportInfo adReportInfo3 = my8Var.f3684h;
        String chapterId = adReportInfo3 != null ? adReportInfo3.getChapterId() : null;
        AdReportInfo adReportInfo4 = my8Var.f3684h;
        Integer numValueOf3 = adReportInfo4 != null ? Integer.valueOf(adReportInfo4.getChapOrder()) : null;
        AdReportInfo adReportInfo5 = my8Var.f3684h;
        String tBookId = adReportInfo5 != null ? adReportInfo5.getTBookId() : null;
        AdReportInfo adReportInfo6 = my8Var.f3684h;
        String playTraceId = adReportInfo6 != null ? adReportInfo6.getPlayTraceId() : null;
        RewardedAd rewardedAd2 = my8Var.g;
        if (rewardedAd2 != null && (responseInfo = rewardedAd2.getResponseInfo()) != null) {
            responseId = responseInfo.getResponseId();
        }
        c.n1(cVar, str, 0, numValueOf2, str7, mediationAdapterClassName, str4, storyId, chapterId, numValueOf3, tBookId, str6, numValueOf, null, null, 0, playTraceId, responseId, str5, null, null, null, null, null, null, null, null, 66875392);
    }

    public final void b() {
        this.d = System.currentTimeMillis();
        ArrayList arrayList = this.f;
        boolean zS = ji1.s(arrayList);
        String str = this.a;
        String str2 = "";
        if (zS) {
            rv.S(str, "RewardAdEcpmLoader: adUnitIdList is empty");
        } else if (this.e == arrayList.size()) {
            UserInfo userInfoB = xxa.a.B();
            if (userInfoB != null) {
                userInfoB.setEcpmGrade(null);
            }
        } else {
            Object obj = arrayList.get(this.e);
            obj.getClass();
            str2 = (String) obj;
        }
        this.b = str2;
        this.e++;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        c.n1(lt8.a, "request", null, null, this.b, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 67108854);
        rv.S(str, "RewardAdEcpmLoader: request reward ad adUnitId=" + this.b);
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        adRequestBuild.getClass();
        Lazy lazy = g.u;
        n39.o().getClass();
        if (g.b() != null) {
            n39.o().getClass();
            Activity activityB = g.b();
            activityB.getClass();
            RewardedAd.load(activityB, this.b, adRequestBuild, new j(this));
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdClicked() {
        String strA = a(this.g);
        String str = this.b;
        uc ucVar = this.k;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "Ad onAdClicked adUnitId=", str, " adListener = ");
        sbO.append(ucVar);
        rv.r(this.a, sbO.toString());
        uc ucVar2 = this.k;
        if (ucVar2 != null) {
            uc.f(ucVar2, this.b, null, 6);
        }
        c(this, "click", null, null, 14);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        String strA = a(this.g);
        String str = this.b;
        uc ucVar = this.k;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "onAdDismissedFullScreenContent  adUnitId=", str, " adListener = ");
        sbO.append(ucVar);
        rv.r(this.a, sbO.toString());
        this.f3685i.b();
        uc ucVar2 = this.k;
        if (ucVar2 != null) {
            uc.q(ucVar2, this.b, null, null, 6);
        }
        c(this, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null, null, 14);
        this.j = false;
        RewardedAd rewardedAd = this.g;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
        }
        this.g = null;
        this.f3684h = null;
        this.c = SystemClock.elapsedRealtime();
        Lazy lazy = g.u;
        n39.o().a = null;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        adError.getClass();
        String strA = a(this.g);
        String str = this.b;
        String message = adError.getMessage();
        uc ucVar = this.k;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "onAdDismissedFullScreenContent:adUnitId=", str, "  ");
        sbO.append(message);
        sbO.append(" adListener = ");
        sbO.append(ucVar);
        rv.r(this.a, sbO.toString());
        this.f3685i.b();
        c(this, "fail", null, adError.getMessage(), 2);
        uc ucVar2 = this.k;
        if (ucVar2 != null) {
            uc.n(ucVar2, adError, this.b, null, 12);
        }
        rea.g(R.string.video_not_ready);
        this.j = false;
        RewardedAd rewardedAd = this.g;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
        }
        this.g = null;
        this.f3684h = null;
        this.c = SystemClock.elapsedRealtime();
        Lazy lazy = g.u;
        n39.o().a = null;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdImpression() {
        String strA = a(this.g);
        String str = this.b;
        uc ucVar = this.k;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "Ad recorded an impression. adUnitId=", str, " adListener = ");
        sbO.append(ucVar);
        rv.r(this.a, sbO.toString());
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        String strA = a(this.g);
        String str = this.b;
        uc ucVar = this.k;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "Ad showed fullscreen content .adUnitId=", str, " adListener = ");
        sbO.append(ucVar);
        rv.r(this.a, sbO.toString());
        this.f3685i.c();
        uc ucVar2 = this.k;
        if (ucVar2 != null) {
            uc.p(ucVar2, this.b, null, null, 6);
        }
        this.j = true;
        c(this, "start", null, null, 14);
    }
}
