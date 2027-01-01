package io.adjoe.core.net;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z6 extends i1 {
    public final String a;
    public final String b;

    public z6(JSONObject jSONObject) throws JSONException {
        this.a = jSONObject.getString("AppID");
        jSONObject.getString("Title");
        this.b = jSONObject.getString("Message");
    }
}
