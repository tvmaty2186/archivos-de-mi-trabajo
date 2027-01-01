package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.pp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformDateTimeFormatter$HourCycle {
    H11,
    H12,
    H23,
    H24,
    UNDEFINED;

    @Override // java.lang.Enum
    public String toString() {
        int i2 = pp4.b[ordinal()];
        if (i2 == 1) {
            return "h11";
        }
        if (i2 == 2) {
            return "h12";
        }
        if (i2 == 3) {
            return "h23";
        }
        if (i2 == 4) {
            return "h24";
        }
        if (i2 == 5) {
            return "";
        }
        gx8.c();
        return null;
    }
}
