package io.adjoe.core.net;

import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ke implements m6 {
    public final pe a;
    public final we b;
    public final je c;

    public ke(me meVar) {
        meVar.getClass();
        this.a = new pe(meVar);
        this.b = new we(meVar);
        this.c = new je(meVar);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("device", this.a.a());
        jSONObject.put("os", this.b.a());
        jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.c.a());
        return jSONObject;
    }
}
