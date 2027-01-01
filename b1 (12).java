package com.facebook.internal;

import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b1 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final JSONObject a(String str) {
        str.getClass();
        return (JSONObject) a.get(str);
    }
}
