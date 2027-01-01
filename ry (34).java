package com.bytedance.adsdk.ugeno.yoga;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum ry {
    STATIC(0),
    RELATIVE(1),
    ABSOLUTE(2);

    private final int dj;

    ry(int i2) {
        this.dj = i2;
    }

    public static ry ycx(String str) {
        str.getClass();
        switch (str) {
            case "static":
                return STATIC;
            case "relative":
                return RELATIVE;
            case "absolute":
                return ABSOLUTE;
            default:
                zg0.p("Unknown enum value: ".concat(str));
                return null;
        }
    }

    public static ry ycx(int i2) {
        if (i2 == 0) {
            return STATIC;
        }
        if (i2 == 1) {
            return RELATIVE;
        }
        if (i2 == 2) {
            return ABSOLUTE;
        }
        zg0.p("Unknown enum value: ".concat(String.valueOf(i2)));
        return null;
    }

    public int ycx() {
        return this.dj;
    }
}
