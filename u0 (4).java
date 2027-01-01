package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u0 extends g1 {
    public final /* synthetic */ lg b;
    public final /* synthetic */ v0 c;

    public u0(v0 v0Var, lg lgVar) {
        this.c = v0Var;
        this.b = lgVar;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("TrackingLink", null);
        if (strOptString != null) {
            xf.a(strOptString, this.c.d, this.b.a, null, null, null, pf.AUTO, false, null);
        }
    }
}
