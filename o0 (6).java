package com.tapjoy.internal;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o0 {
    public final String a;

    public o0(JSONObject jSONObject) {
        this.a = null;
        jSONObject.optString("currency_id");
        this.a = jSONObject.optString("currency_type");
    }
}
