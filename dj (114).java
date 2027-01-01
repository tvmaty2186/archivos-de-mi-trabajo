package com.bytedance.adsdk.ycx.zb.dj;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum dj implements lud {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(",");

    private static final Map<String, dj> lt;
    private final String ul;

    static {
        HashMap map = new HashMap(128);
        lt = map;
        for (dj djVar : map.values()) {
            lt.put(djVar.ycx(), djVar);
        }
    }

    dj(String str) {
        this.ul = str;
    }

    public static boolean ycx(lud ludVar) {
        return ludVar instanceof dj;
    }

    public String ycx() {
        return this.ul;
    }
}
