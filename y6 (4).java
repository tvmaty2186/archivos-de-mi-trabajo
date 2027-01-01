package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class y6 extends n5 {
    private final t2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Exception f702h;

    public y6(com.applovin.impl.sdk.l lVar, t2 t2Var, Exception exc) {
        super("TaskValidateLicense", lVar);
        this.g = t2Var;
        this.f702h = exc;
    }

    private String e() {
        return s0.a((String) this.a.a(c5.w0), (String) this.a.a(c5.x0), this.a);
    }

    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        v.a aVarF = this.a.B().f();
        JsonUtils.putBoolean(jSONObject, "dnt", aVarF.c());
        JsonUtils.putString(jSONObject, "dnt_code", aVarF.b().b());
        if (((Boolean) this.a.a(c5.I3)).booleanValue() && StringUtils.isValidString(aVarF.a())) {
            JsonUtils.putString(jSONObject, "idfa", aVarF.a());
        }
        com.applovin.impl.sdk.m.b bVarI = this.a.B().I();
        if (((Boolean) this.a.a(c5.J3)).booleanValue() && bVarI != null) {
            JsonUtils.putString(jSONObject, "idfv", bVarI.a);
            JsonUtils.putInt(jSONObject, "idfv_scope", bVarI.b);
        }
        String strE = this.a.z0().e();
        if (((Boolean) this.a.a(c5.K3)).booleanValue() && StringUtils.isValidString(strE)) {
            JsonUtils.putString(jSONObject, "cuid", strE);
        }
        if (((Boolean) this.a.a(c5.N3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.a.v());
        }
        if (((Boolean) this.a.a(c5.P3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.a.j0());
        }
        JsonUtils.putAll(jSONObject, (Map<String, ?>) this.a.B().e());
        JSONObject jSONObject2 = new JSONObject();
        t2 t2Var = this.g;
        if (t2Var != null) {
            JsonUtils.putString(jSONObject2, "lsig", t2Var.d());
            JsonUtils.putString(jSONObject2, "lsigd", this.g.e());
            JsonUtils.putInt(jSONObject2, "r_code", this.g.c());
            JsonUtils.putInt(jSONObject2, "n", this.g.b());
        }
        Exception exc = this.f702h;
        if (exc != null) {
            JsonUtils.putStringIfValid(jSONObject2, "lvfr", exc.toString());
        }
        JsonUtils.putObject(jSONObject, "lvd", jSONObject2);
        return jSONObject;
    }

    private String g() {
        return s0.a((String) this.a.a(c5.v0), (String) this.a.a(c5.x0), this.a);
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.a).b(g()).a(e()).a(f()).c("POST").b(((Boolean) this.a.a(c5.e6)).booleanValue()).a((Object) new JSONObject()).a(((Integer) this.a.a(c5.C3)).intValue()).a(z4.a.a(((Integer) this.a.a(c5.L5)).intValue())).a(), this.a);
        aVar.c(c5.v0);
        aVar.b(c5.w0);
        this.a.s0().a(aVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends r6 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar) {
            super(aVar, lVar);
        }

        @Override // com.applovin.impl.r6, com.applovin.impl.r0.e
        public void a(String str, int i2, String str2, JSONObject jSONObject) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Failed to validate license: ");
            }
            if (!this.a.c(c5.A).contains(String.valueOf(i2))) {
                f5.b(e5.f538i, Boolean.FALSE, com.applovin.impl.sdk.l.p());
            }
            Map map = CollectionUtils.map("error_code", String.valueOf(i2));
            CollectionUtils.putStringIfValid("error_message", str2, map);
            CollectionUtils.putStringIfValid("url", str, map);
            this.a.y0().d(h2.o, map);
        }

        @Override // com.applovin.impl.r6, com.applovin.impl.r0.e
        public void a(String str, JSONObject jSONObject, int i2) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "License Validation successful");
            }
            f5.b(e5.f538i, Boolean.FALSE, com.applovin.impl.sdk.l.p());
            Map map = CollectionUtils.map("code", String.valueOf(i2));
            CollectionUtils.putStringIfValid("url", str, map);
            this.a.y0().d(h2.n, map);
        }
    }
}
