package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e6 extends w5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinNativeAdLoadListener f539i;

    public e6(u uVar, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, com.applovin.impl.sdk.l lVar) {
        super(uVar, str, lVar);
        this.f539i = appLovinNativeAdLoadListener;
    }

    @Override // com.applovin.impl.w5
    public void a(int i2, String str) {
        super.a(i2, str);
        this.f539i.onNativeAdLoadFailed(new AppLovinError(i2, str));
    }

    @Override // com.applovin.impl.w5
    public String e() {
        return s0.d(this.a);
    }

    @Override // com.applovin.impl.w5
    public String f() {
        return s0.e(this.a);
    }

    @Override // com.applovin.impl.w5
    public n5 a(JSONObject jSONObject) {
        return new m6(jSONObject, this.f539i, this.a);
    }
}
