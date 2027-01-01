package com.bytedance.adsdk.ycx.zb.dj;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum sya implements lud {
    QUESTION("?", 0),
    COLON(":", 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS(Marker.ANY_NON_NULL_MARKER, 3),
    MINUS("-", 3),
    MULTI(Marker.ANY_MARKER, 4),
    DIVISION("/", 4),
    MOD("%", 4);

    private final String pmi;
    private final int uh;
    private static final Map<String, sya> dy = new HashMap(128);
    private static final Set<sya> wie = new HashSet();

    static {
        for (sya syaVar : values()) {
            dy.put(syaVar.ycx(), syaVar);
            wie.add(syaVar);
        }
    }

    sya(String str, int i2) {
        this.pmi = str;
        this.uh = i2;
    }

    public static sya ycx(String str) {
        return dy.get(str);
    }

    public int zb() {
        return this.uh;
    }

    public static boolean ycx(lud ludVar) {
        return ludVar instanceof sya;
    }

    public String ycx() {
        return this.pmi;
    }
}
