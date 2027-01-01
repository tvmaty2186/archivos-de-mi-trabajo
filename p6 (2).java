package io.adjoe.core.net;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p6 {
    public final HashMap a;

    public p6(HashMap map) {
        map.getClass();
        this.a = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            a((String) entry.getKey(), entry.getValue());
        }
    }

    public final p6 a(String str, Object obj) {
        str.getClass();
        if (str != null && str.length() != 0) {
            this.a.put(str, String.valueOf(obj));
        }
        return this;
    }

    public p6(p6 p6Var) {
        p6Var.getClass();
        HashMap map = new HashMap();
        this.a = map;
        map.putAll(p6Var.a);
    }

    public p6() {
        this.a = new HashMap();
    }
}
