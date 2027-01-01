package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class l6 {
    public static final Float a(JSONObject jSONObject, String str) {
        jSONObject.getClass();
        str.getClass();
        try {
            return Float.valueOf((float) jSONObject.getDouble(str));
        } catch (Exception unused) {
            return null;
        }
    }
}
