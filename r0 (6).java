package com.tapjoy.internal;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r0 {
    public final String a;
    public final Long b;

    public r0(JSONObject jSONObject) {
        this.a = null;
        this.b = null;
        this.a = jSONObject.optString("url");
        this.b = Long.valueOf(jSONObject.optLong("ttl"));
    }
}
