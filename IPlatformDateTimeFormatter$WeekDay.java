package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.pp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformDateTimeFormatter$WeekDay {
    LONG,
    SHORT,
    NARROW,
    UNDEFINED;

    public String getSkeleonSymbol() {
        int i2 = pp4.c[ordinal()];
        if (i2 == 1) {
            return "EEEE";
        }
        if (i2 == 2) {
            return "EEE";
        }
        if (i2 == 3) {
            return "EEEEE";
        }
        if (i2 == 4) {
            return "";
        }
        gx8.c();
        return null;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i2 = pp4.c[ordinal()];
        if (i2 == 1) {
            return "long";
        }
        if (i2 == 2) {
            return "short";
        }
        if (i2 == 3) {
            return "narrow";
        }
        if (i2 == 4) {
            return "";
        }
        gx8.c();
        return null;
    }
}
