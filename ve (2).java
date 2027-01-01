package io.adjoe.core.net;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ve implements m6 {
    public final String a;

    public ve(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("formatted", this.a);
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }
}
