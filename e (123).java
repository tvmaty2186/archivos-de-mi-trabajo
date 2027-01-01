package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import defpackage.lw;
import defpackage.pw;
import defpackage.uw;
import defpackage.vw;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements pw {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(Object obj, Bundle bundle, Context context, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = bundle;
        this.c = context;
    }

    @Override // defpackage.pw
    public final void a() {
        int i2 = this.a;
        Context context = this.c;
        Bundle bundle = this.b;
        Object obj = this.d;
        switch (i2) {
            case 0:
                uw uwVar = (uw) obj;
                String strRetrieveZoneId = AppLovinUtils.retrieveZoneId(bundle);
                uwVar.zoneId = strRetrieveZoneId;
                HashMap map = uw.c;
                if (map.containsKey(strRetrieveZoneId) && ((WeakReference) map.get(uwVar.zoneId)).get() != null) {
                    AdError adError = new AdError(105, a.ERROR_MSG_MULTIPLE_INTERSTITIAL_AD, AppLovinMediationAdapter.ERROR_DOMAIN);
                    Log.e(a.TAG, adError.getMessage());
                    uwVar.interstitialAdLoadCallback.onFailure(adError);
                } else {
                    map.put(uwVar.zoneId, new WeakReference(uwVar));
                    uwVar.a = uwVar.appLovinInitializer.a.a(context);
                    boolean zIsEmpty = TextUtils.isEmpty(uwVar.zoneId);
                    AppLovinSdk appLovinSdk = uwVar.a;
                    if (!zIsEmpty) {
                        appLovinSdk.getAdService().loadNextAdForZoneId(uwVar.zoneId, uwVar);
                    } else {
                        appLovinSdk.getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, uwVar);
                    }
                }
                break;
            default:
                vw vwVar = (vw) obj;
                vwVar.a = AppLovinUtils.retrieveZoneId(bundle);
                vwVar.appLovinSdk = vwVar.appLovinInitializer.a.a(context);
                String str = vwVar.a;
                HashMap map2 = vw.c;
                if (!map2.containsKey(str)) {
                    map2.put(vwVar.a, new WeakReference(vwVar));
                    boolean zEquals = Objects.equals(vwVar.a, "");
                    lw lwVar = vwVar.appLovinAdFactory;
                    if (zEquals) {
                        AppLovinSdk appLovinSdk2 = vwVar.appLovinSdk;
                        lwVar.getClass();
                        vwVar.incentivizedInterstitial = AppLovinIncentivizedInterstitial.create(appLovinSdk2);
                    } else {
                        String str2 = vwVar.a;
                        AppLovinSdk appLovinSdk3 = vwVar.appLovinSdk;
                        lwVar.getClass();
                        vwVar.incentivizedInterstitial = AppLovinIncentivizedInterstitial.create(str2, appLovinSdk3);
                    }
                    vwVar.incentivizedInterstitial.preload(vwVar);
                } else {
                    AdError adError2 = new AdError(105, "Cannot load multiple rewarded ads with the same Zone ID. Let the first ad finish loading before attempting to load another.", AppLovinMediationAdapter.ERROR_DOMAIN);
                    Log.e(d.TAG, adError2.toString());
                    vwVar.adLoadCallback.onFailure(adError2);
                }
                break;
        }
    }
}
