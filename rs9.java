package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.SystemClock;
import com.crazymaple.common.base.AppConfig;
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
import com.newleaf.app.android.victor.ad.k;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rs9 extends FullScreenContentCallback {
    public final String a;
    public final String b;
    public RewardedAd c;
    public final int d;
    public int e;
    public final long f;
    public final yz7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4074i;
    public long j;
    public final kc k;
    public boolean l;
    public long m;
    public AdReportInfo n;
    public final long o;
    public long p;
    public uc q;

    public rs9() {
        Lazy lazy = g.u;
        this.a = "AdmobAdManager";
        this.b = rs9.class.getSimpleName().concat(":");
        this.d = 3;
        this.f = 10000L;
        this.g = new yz7(this, 26);
        this.f4073h = "";
        this.k = new kc(lc.d, "admob_reward");
        this.o = 3600000L;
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

    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void d(rs9 rs9Var, String str, String str2, String str3, String str4, int i2) {
        Integer numValueOf;
        int changeAmount;
        Integer numValueOf2;
        AdReportInfo adReportInfo;
        Integer numValueOf3;
        String str5;
        RewardedAd rewardedAd;
        String mediationAdapterClassName;
        AdReportInfo adReportInfo2;
        String storyId;
        AdReportInfo adReportInfo3;
        String chapterId;
        AdReportInfo adReportInfo4;
        Object objValueOf;
        AdReportInfo adReportInfo5;
        String tBookId;
        AdReportInfo adReportInfo6;
        String playTraceId;
        RewardedAd rewardedAd2;
        String responseId;
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        String str6 = (i2 & 2) != 0 ? "" : str2;
        String str7 = (i2 & 4) != 0 ? "" : str3;
        String str8 = (i2 & 8) != 0 ? "" : str4;
        rs9Var.getClass();
        if (str.equals("start")) {
            rs9Var.p = System.currentTimeMillis();
        }
        if (!str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || rs9Var.p == 0) {
            numValueOf = null;
        } else {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - rs9Var.p);
            rs9Var.p = 0L;
            numValueOf = Integer.valueOf(iCurrentTimeMillis);
        }
        c cVar = lt8.a;
        if (str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)) {
            AdReportInfo adReportInfo7 = rs9Var.n;
            if (adReportInfo7 != null) {
                changeAmount = adReportInfo7.getChangeAmount();
            } else {
                numValueOf2 = null;
            }
            adReportInfo = rs9Var.n;
            if (adReportInfo != null) {
                numValueOf3 = Integer.valueOf(adReportInfo.getLocation());
                str5 = null;
            } else {
                numValueOf3 = null;
                str5 = null;
            }
            String str9 = rs9Var.f4073h;
            rewardedAd = rs9Var.c;
            if (rewardedAd != null || (responseInfo2 = rewardedAd.getResponseInfo()) == null) {
                mediationAdapterClassName = str5;
            } else {
                mediationAdapterClassName = responseInfo2.getMediationAdapterClassName();
            }
            adReportInfo2 = rs9Var.n;
            if (adReportInfo2 != null) {
                storyId = adReportInfo2.getStoryId();
            } else {
                storyId = str5;
            }
            adReportInfo3 = rs9Var.n;
            if (adReportInfo3 != null) {
                chapterId = adReportInfo3.getChapterId();
            } else {
                chapterId = str5;
            }
            adReportInfo4 = rs9Var.n;
            if (adReportInfo4 != null) {
                objValueOf = Integer.valueOf(adReportInfo4.getChapOrder());
            } else {
                objValueOf = str5;
            }
            adReportInfo5 = rs9Var.n;
            if (adReportInfo5 != null) {
                tBookId = adReportInfo5.getTBookId();
            } else {
                tBookId = str5;
            }
            adReportInfo6 = rs9Var.n;
            if (adReportInfo6 != null) {
                playTraceId = adReportInfo6.getPlayTraceId();
            } else {
                playTraceId = str5;
            }
            rewardedAd2 = rs9Var.c;
            if (rewardedAd2 != null || (responseInfo = rewardedAd2.getResponseInfo()) == null) {
                responseId = str5;
            } else {
                responseId = responseInfo.getResponseId();
            }
            c.n1(cVar, str, numValueOf2, numValueOf3, str9, mediationAdapterClassName, str6, storyId, chapterId, objValueOf, tBookId, str8, numValueOf, null, null, 0, playTraceId, responseId, str7, null, null, null, null, null, null, null, null, 66875392);
        }
        changeAmount = 0;
        numValueOf2 = Integer.valueOf(changeAmount);
        adReportInfo = rs9Var.n;
        if (adReportInfo != null) {
            numValueOf3 = Integer.valueOf(adReportInfo.getLocation());
            str5 = null;
        } else {
            numValueOf3 = null;
            str5 = null;
        }
        String str10 = rs9Var.f4073h;
        rewardedAd = rs9Var.c;
        if (rewardedAd != null) {
            mediationAdapterClassName = str5;
        } else {
            mediationAdapterClassName = str5;
        }
        adReportInfo2 = rs9Var.n;
        if (adReportInfo2 != null) {
            storyId = adReportInfo2.getStoryId();
        } else {
            storyId = str5;
        }
        adReportInfo3 = rs9Var.n;
        if (adReportInfo3 != null) {
            chapterId = adReportInfo3.getChapterId();
        } else {
            chapterId = str5;
        }
        adReportInfo4 = rs9Var.n;
        if (adReportInfo4 != null) {
            objValueOf = Integer.valueOf(adReportInfo4.getChapOrder());
        } else {
            objValueOf = str5;
        }
        adReportInfo5 = rs9Var.n;
        if (adReportInfo5 != null) {
            tBookId = adReportInfo5.getTBookId();
        } else {
            tBookId = str5;
        }
        adReportInfo6 = rs9Var.n;
        if (adReportInfo6 != null) {
            playTraceId = adReportInfo6.getPlayTraceId();
        } else {
            playTraceId = str5;
        }
        rewardedAd2 = rs9Var.c;
        if (rewardedAd2 != null) {
            responseId = str5;
        } else {
            responseId = str5;
        }
        c.n1(cVar, str, numValueOf2, numValueOf3, str10, mediationAdapterClassName, str6, storyId, chapterId, objValueOf, tBookId, str8, numValueOf, null, null, 0, playTraceId, responseId, str7, null, null, null, null, null, null, null, null, 66875392);
    }

    public final void b(boolean z) {
        UserInfo userInfoB = xxa.a.B();
        String incentive_video_ad_unit = userInfoB != null ? userInfoB.getIncentive_video_ad_unit() : null;
        if (this.c != null || incentive_video_ad_unit == null || incentive_video_ad_unit.length() <= 0 || this.f4074i) {
            return;
        }
        int i2 = 1;
        this.f4074i = true;
        this.m = System.currentTimeMillis();
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.removeCallbacks(this.g);
        }
        c.n1(lt8.a, "request", null, null, incentive_video_ad_unit, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 67108854);
        c("request reward ad adUnitId=".concat(incentive_video_ad_unit));
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        adRequestBuild.getClass();
        Lazy lazy = g.u;
        n39.o().getClass();
        if (g.b() != null) {
            this.f4073h = incentive_video_ad_unit;
            n39.o().getClass();
            Activity activityB = g.b();
            activityB.getClass();
            String str = this.f4073h;
            if (str == null) {
                str = "";
            }
            RewardedAd.load(activityB, str, adRequestBuild, new k(this, z, i2));
        }
    }

    public final void c(String str) {
        rv.S(this.a, this.b + "  " + str);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdClicked() {
        c(a(this.c) + "Ad onAdClicked adUnitId=" + this.f4073h + " adListener = " + this.q);
        uc ucVar = this.q;
        if (ucVar != null) {
            String str = this.f4073h;
            if (str == null) {
                str = "";
            }
            uc.f(ucVar, str, null, 6);
        }
        d(this, "click", null, null, null, 14);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        c(a(this.c) + "onAdDismissedFullScreenContent  adUnitId=" + this.f4073h + " adListener = " + this.q);
        this.k.b();
        uc ucVar = this.q;
        if (ucVar != null) {
            String str = this.f4073h;
            if (str == null) {
                str = "";
            }
            uc.q(ucVar, str, null, null, 6);
        }
        d(this, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null, null, null, 14);
        this.l = false;
        RewardedAd rewardedAd = this.c;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
        }
        this.c = null;
        this.n = null;
        this.j = SystemClock.elapsedRealtime();
        Lazy lazy = g.u;
        n39.o().n(false);
        n39.o().a = null;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        adError.getClass();
        c(a(this.c) + "onAdDismissedFullScreenContent:adUnitId=" + this.f4073h + "  " + adError.getMessage() + " adListener = " + this.q);
        this.k.b();
        d(this, "fail", null, "show_fail", adError.getMessage(), 2);
        uc ucVar = this.q;
        if (ucVar != null) {
            String str = this.f4073h;
            if (str == null) {
                str = "";
            }
            uc.n(ucVar, adError, str, null, 12);
        }
        rea.g(R.string.video_not_ready);
        this.l = false;
        RewardedAd rewardedAd = this.c;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
        }
        this.c = null;
        this.n = null;
        this.j = SystemClock.elapsedRealtime();
        Lazy lazy = g.u;
        n39.o().n(false);
        n39.o().a = null;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdImpression() {
        c(a(this.c) + "Ad recorded an impression. adUnitId=" + this.f4073h + " adListener = " + this.q);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        c(a(this.c) + "Ad showed fullscreen content .adUnitId=" + this.f4073h + " adListener = " + this.q);
        this.k.c();
        uc ucVar = this.q;
        if (ucVar != null) {
            String str = this.f4073h;
            if (str == null) {
                str = "";
            }
            uc.p(ucVar, str, null, null, 6);
        }
        this.l = true;
        d(this, "start", null, null, null, 14);
    }
}
