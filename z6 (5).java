package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class z6 extends b7 {
    private final com.applovin.impl.sdk.ad.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppLovinAdRewardListener f703h;

    public z6(com.applovin.impl.sdk.ad.b bVar, AppLovinAdRewardListener appLovinAdRewardListener, com.applovin.impl.sdk.l lVar) {
        super("TaskValidateAppLovinReward", lVar);
        this.g = bVar;
        this.f703h = appLovinAdRewardListener;
    }

    @Override // com.applovin.impl.b7
    public void a(t4 t4Var) {
        this.g.a(t4Var);
        String strB = t4Var.b();
        Map<String, String> mapA = t4Var.a();
        if (strB.equals("accepted")) {
            this.f703h.userRewardVerified(this.g, mapA);
            return;
        }
        if (strB.equals("quota_exceeded")) {
            this.f703h.userOverQuota(this.g, mapA);
            return;
        }
        boolean zEquals = strB.equals("rejected");
        AppLovinAdRewardListener appLovinAdRewardListener = this.f703h;
        if (zEquals) {
            appLovinAdRewardListener.userRewardRejected(this.g, mapA);
        } else {
            appLovinAdRewardListener.validationRequestFailed(this.g, AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR);
        }
    }

    @Override // com.applovin.impl.w6
    public String f() {
        return "2.0/vr";
    }

    @Override // com.applovin.impl.b7
    public boolean h() {
        return this.g.K0();
    }

    @Override // com.applovin.impl.w6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, this.g.getAdZone().e());
        String clCode = this.g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.w6
    public void a(int i2) {
        String str;
        super.a(i2);
        if (i2 >= 400 && i2 < 500) {
            this.f703h.userRewardRejected(this.g, Collections.EMPTY_MAP);
            str = "rejected";
        } else {
            this.f703h.validationRequestFailed(this.g, i2);
            str = "network_timeout";
        }
        this.g.a(t4.a(str));
    }
}
