package com.mbridge.msdk.preload;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public void a(Map<String, Object> map, int i2) {
        try {
            com.mbridge.msdk.mbnative.service.a.class.getMethod("preload", Map.class, Integer.TYPE).invoke(com.mbridge.msdk.mbnative.service.a.class.newInstance(), map, Integer.valueOf(i2));
        } catch (Exception unused) {
        }
    }

    public void b(Map<String, Object> map) {
    }

    public void a(Map<String, Object> map) {
    }
}
