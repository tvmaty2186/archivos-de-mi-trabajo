package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class d6 extends w5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f533i;
    private final AppLovinAdLoadListener j;

    public d6(u uVar, long j, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.l lVar) {
        this(uVar, j, appLovinAdLoadListener, "TaskFetchNextAd", lVar);
    }

    @Override // com.applovin.impl.w5
    public void a(int i2, String str) {
        super.a(i2, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.j;
        if (!(appLovinAdLoadListener instanceof q2)) {
            appLovinAdLoadListener.failedToReceiveAd(i2);
        } else {
            ((q2) this.j).failedToReceiveAdV2(new AppLovinError(i2, str));
        }
    }

    @Override // com.applovin.impl.w5
    public String e() {
        return s0.a(this.a);
    }

    @Override // com.applovin.impl.w5
    public String f() {
        return s0.b(this.a);
    }

    public d6(u uVar, long j, AppLovinAdLoadListener appLovinAdLoadListener, String str, com.applovin.impl.sdk.l lVar) {
        super(uVar, str, lVar);
        this.f533i = j;
        this.j = appLovinAdLoadListener;
    }

    @Override // com.applovin.impl.w5
    public n5 a(JSONObject jSONObject) {
        return new j6(jSONObject, this.g, this.f533i, this.j, this.a);
    }
}
