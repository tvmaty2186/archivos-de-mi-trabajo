package com.facebook.yoga;

import defpackage.dv9;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public enum YogaPositionType {
    STATIC(0),
    RELATIVE(1),
    ABSOLUTE(2);

    private final int mIntValue;

    YogaPositionType(int i2) {
        this.mIntValue = i2;
    }

    public static YogaPositionType fromInt(int i2) {
        if (i2 == 0) {
            return STATIC;
        }
        if (i2 == 1) {
            return RELATIVE;
        }
        if (i2 == 2) {
            return ABSOLUTE;
        }
        zg0.p(dv9.h("Unknown enum value: ", i2));
        return null;
    }

    public int intValue() {
        return this.mIntValue;
    }
}
