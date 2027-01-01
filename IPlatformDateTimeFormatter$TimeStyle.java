package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.pp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformDateTimeFormatter$TimeStyle {
    FULL,
    LONG,
    MEDIUM,
    SHORT,
    UNDEFINED;

    @Override // java.lang.Enum
    public String toString() {
        int i2 = pp4.m[ordinal()];
        if (i2 == 1) {
            return "full";
        }
        if (i2 == 2) {
            return "long";
        }
        if (i2 == 3) {
            return "medium";
        }
        if (i2 == 4) {
            return "short";
        }
        if (i2 == 5) {
            return "";
        }
        gx8.c();
        return null;
    }
}
