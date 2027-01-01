package defpackage;

import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.report.kissreport.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b55 extends FullScreenContentCallback {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public b55(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.b = abstractAdViewAdapter;
        this.c = mediationInterstitialListener;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdClicked() {
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        switch (this.a) {
            case 0:
                c cVar = lt8.a;
                c55 c55Var = (c55) this.c;
                String str = c55Var.a;
                InterstitialAd interstitialAd = c55Var.b;
                String responseId = null;
                String mediationAdapterClassName = (interstitialAd == null || (responseInfo2 = interstitialAd.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
                AdReportInfo adReportInfo = c55Var.e;
                String storyId = adReportInfo != null ? adReportInfo.getStoryId() : null;
                AdReportInfo adReportInfo2 = c55Var.e;
                String chapterId = adReportInfo2 != null ? adReportInfo2.getChapterId() : null;
                AdReportInfo adReportInfo3 = c55Var.e;
                Integer numValueOf = adReportInfo3 != null ? Integer.valueOf(adReportInfo3.getChapOrder()) : null;
                AdReportInfo adReportInfo4 = c55Var.e;
                String tBookId = adReportInfo4 != null ? adReportInfo4.getTBookId() : null;
                AdReportInfo adReportInfo5 = c55Var.e;
                String playTraceId = adReportInfo5 != null ? adReportInfo5.getPlayTraceId() : null;
                InterstitialAd interstitialAd2 = c55Var.b;
                if (interstitialAd2 != null && (responseInfo = interstitialAd2.getResponseInfo()) != null) {
                    responseId = responseInfo.getResponseId();
                }
                c.n1(cVar, "click", 0, 20006, str, mediationAdapterClassName, "", storyId, chapterId, numValueOf, tBookId, null, null, null, null, 0, playTraceId, responseId, null, null, null, null, null, null, null, null, null, 67009536);
                break;
            default:
                super.onAdClicked();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        Integer numValueOf;
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                ((kc) obj).b();
                c55 c55Var = (c55) obj2;
                if (c55Var.f != 0) {
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() - c55Var.f);
                    c55Var.f = 0L;
                    numValueOf = Integer.valueOf(iCurrentTimeMillis);
                } else {
                    numValueOf = null;
                }
                c cVar = lt8.a;
                String str = c55Var.a;
                InterstitialAd interstitialAd = c55Var.b;
                String mediationAdapterClassName = (interstitialAd == null || (responseInfo2 = interstitialAd.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
                AdReportInfo adReportInfo = c55Var.e;
                String storyId = adReportInfo != null ? adReportInfo.getStoryId() : null;
                AdReportInfo adReportInfo2 = c55Var.e;
                String chapterId = adReportInfo2 != null ? adReportInfo2.getChapterId() : null;
                AdReportInfo adReportInfo3 = c55Var.e;
                Integer numValueOf2 = adReportInfo3 != null ? Integer.valueOf(adReportInfo3.getChapOrder()) : null;
                AdReportInfo adReportInfo4 = c55Var.e;
                String tBookId = adReportInfo4 != null ? adReportInfo4.getTBookId() : null;
                AdReportInfo adReportInfo5 = c55Var.e;
                String playTraceId = adReportInfo5 != null ? adReportInfo5.getPlayTraceId() : null;
                InterstitialAd interstitialAd2 = c55Var.b;
                c.n1(cVar, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, 0, 20006, str, mediationAdapterClassName, "", storyId, chapterId, numValueOf2, tBookId, null, numValueOf, null, null, 0, playTraceId, (interstitialAd2 == null || (responseInfo = interstitialAd2.getResponseInfo()) == null) ? null : responseInfo.getResponseId(), null, null, null, null, null, null, null, null, null, 67007488);
                uc ucVar = c55Var.d;
                if (ucVar != null) {
                    uc.q(ucVar, c55Var.a, null, AdFormat.INTERSTITIAL, 2);
                }
                c55Var.b = null;
                c55Var.e = null;
                break;
            default:
                ((MediationInterstitialListener) obj2).onAdClosed((AbstractAdViewAdapter) obj);
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdFailedToShowFullScreenContent(AdError adError) {
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        switch (this.a) {
            case 0:
                adError.getClass();
                ((kc) this.b).b();
                c55 c55Var = (c55) this.c;
                c cVar = lt8.a;
                String str = c55Var.a;
                InterstitialAd interstitialAd = c55Var.b;
                String mediationAdapterClassName = (interstitialAd == null || (responseInfo2 = interstitialAd.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
                AdReportInfo adReportInfo = c55Var.e;
                String storyId = adReportInfo != null ? adReportInfo.getStoryId() : null;
                AdReportInfo adReportInfo2 = c55Var.e;
                String chapterId = adReportInfo2 != null ? adReportInfo2.getChapterId() : null;
                AdReportInfo adReportInfo3 = c55Var.e;
                Integer numValueOf = adReportInfo3 != null ? Integer.valueOf(adReportInfo3.getChapOrder()) : null;
                AdReportInfo adReportInfo4 = c55Var.e;
                String tBookId = adReportInfo4 != null ? adReportInfo4.getTBookId() : null;
                AdReportInfo adReportInfo5 = c55Var.e;
                String playTraceId = adReportInfo5 != null ? adReportInfo5.getPlayTraceId() : null;
                InterstitialAd interstitialAd2 = c55Var.b;
                c.n1(cVar, "fail", 0, 20006, str, mediationAdapterClassName, "", storyId, chapterId, numValueOf, tBookId, adError.getMessage(), null, null, null, 0, playTraceId, (interstitialAd2 == null || (responseInfo = interstitialAd2.getResponseInfo()) == null) ? null : responseInfo.getResponseId(), "show_fail", null, null, null, null, null, null, null, null, 66877440);
                uc ucVar = c55Var.d;
                if (ucVar != null) {
                    uc.n(ucVar, adError, c55Var.a, AdFormat.INTERSTITIAL, 4);
                }
                c55Var.b = null;
                c55Var.e = null;
                break;
            default:
                super.onAdFailedToShowFullScreenContent(adError);
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdImpression() {
        switch (this.a) {
            case 0:
                break;
            default:
                super.onAdImpression();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                ((kc) obj).a();
                c55 c55Var = (c55) obj2;
                c55Var.f = System.currentTimeMillis();
                c cVar = lt8.a;
                String str = c55Var.a;
                InterstitialAd interstitialAd = c55Var.b;
                String mediationAdapterClassName = (interstitialAd == null || (responseInfo2 = interstitialAd.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
                AdReportInfo adReportInfo = c55Var.e;
                String storyId = adReportInfo != null ? adReportInfo.getStoryId() : null;
                AdReportInfo adReportInfo2 = c55Var.e;
                String chapterId = adReportInfo2 != null ? adReportInfo2.getChapterId() : null;
                AdReportInfo adReportInfo3 = c55Var.e;
                Integer numValueOf = adReportInfo3 != null ? Integer.valueOf(adReportInfo3.getChapOrder()) : null;
                AdReportInfo adReportInfo4 = c55Var.e;
                String tBookId = adReportInfo4 != null ? adReportInfo4.getTBookId() : null;
                AdReportInfo adReportInfo5 = c55Var.e;
                String playTraceId = adReportInfo5 != null ? adReportInfo5.getPlayTraceId() : null;
                InterstitialAd interstitialAd2 = c55Var.b;
                c.n1(cVar, "start", 0, 20006, str, mediationAdapterClassName, "", storyId, chapterId, numValueOf, tBookId, null, null, null, null, 0, playTraceId, (interstitialAd2 == null || (responseInfo = interstitialAd2.getResponseInfo()) == null) ? null : responseInfo.getResponseId(), null, null, null, null, null, null, null, null, null, 67009536);
                uc ucVar = c55Var.d;
                if (ucVar != null) {
                    uc.p(ucVar, c55Var.a, null, AdFormat.INTERSTITIAL, 2);
                }
                break;
            default:
                ((MediationInterstitialListener) obj2).onAdOpened((AbstractAdViewAdapter) obj);
                break;
        }
    }

    public b55(kc kcVar, c55 c55Var) {
        this.b = kcVar;
        this.c = c55Var;
    }

    private final void a() {
    }
}
