package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class s6 extends u6 {
    private final com.applovin.impl.sdk.ad.b g;

    public s6(com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.l lVar) {
        super("TaskReportAppLovinReward", lVar);
        this.g = bVar;
    }

    @Override // com.applovin.impl.w6
    public void a(int i2) {
        super.a(i2);
        if (com.applovin.impl.sdk.p.a()) {
            this.c.b(this.b, "Failed to report reward for ad: " + this.g + " - error code: " + i2);
        }
        this.a.g().a(h2.K, this.g, CollectionUtils.map("code", String.valueOf(i2)));
    }

    @Override // com.applovin.impl.u6
    public void b(JSONObject jSONObject) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Reported reward successfully for ad: " + this.g);
        }
    }

    @Override // com.applovin.impl.w6
    public String f() {
        return "2.0/cr";
    }

    @Override // com.applovin.impl.u6
    public t4 h() {
        return this.g.j();
    }

    @Override // com.applovin.impl.u6
    public void i() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.b(this.b, "No reward result was found for ad: " + this.g);
        }
    }

    @Override // com.applovin.impl.w6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, this.g.getAdZone().e());
        JsonUtils.putInt(jSONObject, "fire_percent", this.g.R());
        String clCode = this.g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }
}
