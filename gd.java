package defpackage;

import android.app.Activity;
import android.content.Context;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.ad.splash.a;
import com.newleaf.app.android.victor.ad.splash.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gd extends FullScreenContentCallback {
    public final /* synthetic */ AppOpenAd a;
    public final /* synthetic */ b b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Activity d;

    public gd(AppOpenAd appOpenAd, b bVar, String str, Activity activity) {
        this.a = appOpenAd;
        this.b = bVar;
        this.c = str;
        this.d = activity;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdClicked() {
        Lazy lazy = g.u;
        c cVar = lt8.a;
        Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE);
        AppOpenAd appOpenAd = this.a;
        String adUnitId = appOpenAd.getAdUnitId();
        ResponseInfo responseInfo = appOpenAd.getResponseInfo();
        String mediationAdapterClassName = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
        ResponseInfo responseInfo2 = appOpenAd.getResponseInfo();
        c.n1(cVar, "click", 0, numValueOf, adUnitId, mediationAdapterClassName, null, null, null, null, null, null, null, null, null, 0, null, responseInfo2 != null ? responseInfo2.getResponseId() : null, null, null, null, null, null, null, null, null, this.c, 33488864);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        Integer numValueOf;
        b bVar = this.b;
        if (bVar.m != 0) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - bVar.m);
            bVar.m = 0L;
            numValueOf = Integer.valueOf(iCurrentTimeMillis);
        } else {
            numValueOf = null;
        }
        c cVar = lt8.a;
        AppOpenAd appOpenAd = this.a;
        String adUnitId = appOpenAd.getAdUnitId();
        ResponseInfo responseInfo = appOpenAd.getResponseInfo();
        String responseId = responseInfo != null ? responseInfo.getResponseId() : null;
        ResponseInfo responseInfo2 = appOpenAd.getResponseInfo();
        c.n1(cVar, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, 0, Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), adUnitId, responseInfo2 != null ? responseInfo2.getMediationAdapterClassName() : null, null, null, null, null, null, null, numValueOf, null, null, 0, null, responseId, null, null, null, null, null, null, null, null, this.c, 33486816);
        b.a(bVar);
        bVar.c.set(false);
        bVar.k = System.currentTimeMillis();
        bVar.b.remove(appOpenAd.getAdUnitId());
        appOpenAd.setFullScreenContentCallback(null);
        if (Intrinsics.b(appOpenAd.getAdUnitId(), (String) ue.c.b)) {
            Context applicationContext = AppConfig.INSTANCE.getApplication().getApplicationContext();
            applicationContext.getClass();
            bVar.h(applicationContext);
            Lazy lazy = g.u;
            return;
        }
        Context applicationContext2 = AppConfig.INSTANCE.getApplication().getApplicationContext();
        applicationContext2.getClass();
        b.b(bVar, applicationContext2);
        Lazy lazy2 = g.u;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        adError.getClass();
        c cVar = lt8.a;
        AppOpenAd appOpenAd = this.a;
        String adUnitId = appOpenAd.getAdUnitId();
        ResponseInfo responseInfo = appOpenAd.getResponseInfo();
        String responseId = responseInfo != null ? responseInfo.getResponseId() : null;
        ResponseInfo responseInfo2 = appOpenAd.getResponseInfo();
        c.n1(cVar, "fail", 0, Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), adUnitId, responseInfo2 != null ? responseInfo2.getMediationAdapterClassName() : null, null, null, null, null, null, adError.getMessage(), null, null, null, 0, null, responseId, "show_fail", null, null, null, null, null, null, null, this.c, 33356768);
        b bVar = this.b;
        bVar.c.set(false);
        bVar.b.remove(appOpenAd.getAdUnitId());
        appOpenAd.setFullScreenContentCallback(null);
        a aVar = b.n;
        String str = this.c;
        Activity activity = this.d;
        if (a.b(activity, str, false, false)) {
            bVar.k(activity);
        }
        if (Intrinsics.b(appOpenAd.getAdUnitId(), (String) ue.c.b)) {
            Lazy lazy = g.u;
        } else {
            Lazy lazy2 = g.u;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdImpression() {
        Lazy lazy = g.u;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        AppOpenAd appOpenAd = this.a;
        if (Intrinsics.b(appOpenAd.getAdUnitId(), (String) ue.c.b)) {
            Lazy lazy = g.u;
        } else {
            Lazy lazy2 = g.u;
        }
        this.b.m = System.currentTimeMillis();
        c cVar = lt8.a;
        String adUnitId = appOpenAd.getAdUnitId();
        ResponseInfo responseInfo = appOpenAd.getResponseInfo();
        String responseId = responseInfo != null ? responseInfo.getResponseId() : null;
        ResponseInfo responseInfo2 = appOpenAd.getResponseInfo();
        c.n1(cVar, "start", 0, Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), adUnitId, responseInfo2 != null ? responseInfo2.getMediationAdapterClassName() : null, null, null, null, null, null, null, null, null, null, 0, null, responseId, null, null, null, null, null, null, null, null, this.c, 33488864);
    }
}
