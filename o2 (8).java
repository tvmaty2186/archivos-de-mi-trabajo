package com.vungle.ads.internal.model;

import defpackage.t76;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public enum o2 {
    /* JADX INFO: Fake field, exist only in values array */
    ALLOW_ID(0),
    /* JADX INFO: Fake field, exist only in values array */
    DISABLE_ID(1),
    /* JADX INFO: Fake field, exist only in values array */
    LEGACY(2);

    public static final LinkedHashMap b;
    public final int a;

    static {
        o2[] o2VarArrValues = values();
        int iB = t76.b(o2VarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB < 16 ? 16 : iB);
        for (o2 o2Var : o2VarArrValues) {
            linkedHashMap.put(Integer.valueOf(o2Var.a), o2Var);
        }
        b = linkedHashMap;
    }

    o2(int i2) {
        this.a = i2;
    }
}
