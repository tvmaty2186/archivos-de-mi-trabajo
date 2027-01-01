package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class u6 extends w6 {
    public u6(String str, com.applovin.impl.sdk.l lVar) {
        super(str, lVar);
    }

    private JSONObject a(t4 t4Var) {
        JSONObject jSONObjectE = e();
        JsonUtils.putString(jSONObjectE, "result", t4Var.b());
        Map mapA = t4Var.a();
        if (mapA != null) {
            JsonUtils.putJSONObject(jSONObjectE, TJAdUnitConstants.String.BEACON_PARAMS, new JSONObject(mapA));
        }
        return jSONObjectE;
    }

    public abstract void b(JSONObject jSONObject);

    @Override // com.applovin.impl.w6
    public int g() {
        return ((Integer) this.a.a(c5.m1)).intValue();
    }

    public abstract t4 h();

    public abstract void i();

    @Override // java.lang.Runnable
    public void run() {
        t4 t4VarH = h();
        if (t4VarH == null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Pending reward not found");
            }
            i();
            return;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Reporting pending reward: " + t4VarH + "...");
        }
        a(a(t4VarH), new a());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements r0.e {
        public a() {
        }

        @Override // com.applovin.impl.r0.e
        public void a(String str, JSONObject jSONObject, int i2) {
            u6.this.b(jSONObject);
        }

        @Override // com.applovin.impl.r0.e
        public void a(String str, int i2, String str2, JSONObject jSONObject) {
            u6.this.a(i2);
        }
    }
}
