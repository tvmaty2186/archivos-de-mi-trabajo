package com.bytedance.adsdk.ugeno.yoga;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum xkz {
    NO_WRAP(0),
    WRAP(1),
    WRAP_REVERSE(2);

    private final int dj;

    xkz(int i2) {
        this.dj = i2;
    }

    public static xkz ycx(String str) {
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "nowrap":
                return NO_WRAP;
            case "wrap":
                return WRAP;
            case "wrap_reverse":
                return WRAP_REVERSE;
            default:
                zg0.p("Unknown enum value: ".concat(lowerCase));
                return null;
        }
    }

    public static xkz ycx(int i2) {
        if (i2 == 0) {
            return NO_WRAP;
        }
        if (i2 == 1) {
            return WRAP;
        }
        if (i2 == 2) {
            return WRAP_REVERSE;
        }
        zg0.p("Unknown enum value: ".concat(String.valueOf(i2)));
        return null;
    }

    public int ycx() {
        return this.dj;
    }
}
