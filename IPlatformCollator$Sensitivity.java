package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.op4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformCollator$Sensitivity {
    BASE,
    ACCENT,
    CASE,
    VARIANT,
    LOCALE;

    @Override // java.lang.Enum
    public String toString() {
        int i2 = op4.a[ordinal()];
        if (i2 == 1) {
            return "base";
        }
        if (i2 == 2) {
            return "accent";
        }
        if (i2 == 3) {
            return "case";
        }
        if (i2 == 4) {
            return "variant";
        }
        if (i2 == 5) {
            return "";
        }
        gx8.c();
        return null;
    }
}
