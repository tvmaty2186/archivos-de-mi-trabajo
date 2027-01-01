package com.applovin.adview;

import android.content.Context;
import com.applovin.impl.r2;
import com.applovin.impl.sdk.l;
import com.applovin.sdk.AppLovinSdk;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppLovinInterstitialAd {
    @Deprecated
    public static AppLovinInterstitialAdDialog create(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk == null) {
            zg0.p("No sdk specified");
            return null;
        }
        if (context != null) {
            return new r2(appLovinSdk, context);
        }
        zg0.p("No context specified");
        return null;
    }

    public String toString() {
        return "AppLovinInterstitialAd{}";
    }

    public static AppLovinInterstitialAdDialog create() {
        return create(AppLovinSdk.getInstance(l.p()), l.p());
    }
}
