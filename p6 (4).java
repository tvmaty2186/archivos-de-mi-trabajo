package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class p6 extends n5 {
    private final JSONObject g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONObject f623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f624i;
    private final AppLovinAdLoadListener j;

    public p6(JSONObject jSONObject, JSONObject jSONObject2, long j, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.l lVar) {
        super("TaskRenderAppLovinAd", lVar);
        this.g = jSONObject;
        this.f623h = jSONObject2;
        this.f624i = j;
        this.j = appLovinAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Rendering ad...");
        }
        com.applovin.impl.sdk.ad.a aVar = new com.applovin.impl.sdk.ad.a(this.g, this.f623h, this.a);
        Boolean bool = JsonUtils.getBoolean(this.g, "gs_load_immediately", Boolean.FALSE);
        Boolean bool2 = JsonUtils.getBoolean(this.g, "vs_load_immediately", Boolean.TRUE);
        r5 r5Var = new r5(aVar, this.f624i, this.a, this.j);
        r5Var.c(bool2.booleanValue());
        r5Var.b(bool.booleanValue());
        this.a.s0().a((n5) r5Var, i6.b.CACHING);
    }
}
