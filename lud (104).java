package com.bytedance.adsdk.ugeno.yoga;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum lud {
    COLUMN(0),
    COLUMN_REVERSE(1),
    ROW(2),
    ROW_REVERSE(3);

    private final int lud;

    lud(int i2) {
        this.lud = i2;
    }

    public static lud ycx(String str) {
        str.getClass();
        switch (str) {
            case "column_reverse":
                return COLUMN_REVERSE;
            case "column":
                return COLUMN;
            case "row_reverse":
                return ROW_REVERSE;
            case "row":
                return ROW;
            default:
                zg0.p("Unknown enum value: ".concat(str));
                return null;
        }
    }

    public static lud ycx(int i2) {
        if (i2 == 0) {
            return COLUMN;
        }
        if (i2 == 1) {
            return COLUMN_REVERSE;
        }
        if (i2 == 2) {
            return ROW;
        }
        if (i2 == 3) {
            return ROW_REVERSE;
        }
        zg0.p("Unknown enum value: ".concat(String.valueOf(i2)));
        return null;
    }

    public int ycx() {
        return this.lud;
    }
}
