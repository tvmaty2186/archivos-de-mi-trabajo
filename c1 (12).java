package com.facebook.internal;

import java.util.EnumSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {
    public static EnumSet a(long j) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(SmartLoginOption.class);
        for (SmartLoginOption smartLoginOption : SmartLoginOption.ALL) {
            if ((smartLoginOption.getValue() & j) != 0) {
                enumSetNoneOf.add(smartLoginOption);
            }
        }
        enumSetNoneOf.getClass();
        return enumSetNoneOf;
    }
}
