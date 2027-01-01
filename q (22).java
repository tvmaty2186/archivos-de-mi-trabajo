package com.tapjoy.internal;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class q {
    public static final void a(JSONObject jSONObject, String str, Object obj) throws JSONException {
        jSONObject.getClass();
        str.getClass();
        if (!(obj instanceof String) || ((CharSequence) obj).length() > 0) {
            jSONObject.putOpt(str, obj);
        }
    }
}
