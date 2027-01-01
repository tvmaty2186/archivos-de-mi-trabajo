package defpackage;

import android.content.Context;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.newleaf.app.android.victor.ad.splash.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ed extends AppOpenAd.AppOpenAdLoadCallback {
    public final /* synthetic */ b a;
    public final /* synthetic */ Context b;

    public ed(b bVar, Context context) {
        this.a = bVar;
        this.b = context;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        loadAdError.getClass();
        b bVar = this.a;
        String str = bVar.a;
        ue ueVar = ue.c;
        ug.a(str, "app_open_high", (String) ueVar.b, loadAdError);
        c cVar = lt8.a;
        c.n1(cVar, "load_fail", null, Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), (String) ueVar.b, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, cVar.f2313h, 33554418);
        bVar.f1912h++;
        bVar.g = System.currentTimeMillis();
        bVar.d.set(false);
        Context context = this.b;
        b.b(bVar, context);
        bVar.f.postDelayed(new dd(bVar, context, 0), b.c(bVar.f1912h));
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(AppOpenAd appOpenAd) {
        AppOpenAd appOpenAd2 = appOpenAd;
        appOpenAd2.getClass();
        b bVar = this.a;
        String str = bVar.a;
        String adUnitId = appOpenAd2.getAdUnitId();
        adUnitId.getClass();
        ug.b(str, "app_open_high", adUnitId, appOpenAd2.getResponseInfo());
        tg tgVarO = ofa.O(appOpenAd2.getResponseInfo());
        Double d = tgVarO.a;
        String str2 = tgVarO.b;
        String str3 = tgVarO.c;
        c cVar = lt8.a;
        String adUnitId2 = appOpenAd2.getAdUnitId();
        ResponseInfo responseInfo = appOpenAd2.getResponseInfo();
        String mediationAdapterClassName = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
        ResponseInfo responseInfo2 = appOpenAd2.getResponseInfo();
        c.n1(cVar, "preload", null, Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), adUnitId2, mediationAdapterClassName, null, null, null, null, null, null, null, null, null, 0, null, responseInfo2 != null ? responseInfo2.getResponseId() : null, null, null, null, null, null, d, str2, str3, cVar.f2313h, 4128738);
        bVar.b.put(appOpenAd2.getAdUnitId(), new lf(appOpenAd2, System.currentTimeMillis()));
        bVar.f1912h = 0;
        bVar.g = 0L;
        bVar.d.set(false);
    }
}
