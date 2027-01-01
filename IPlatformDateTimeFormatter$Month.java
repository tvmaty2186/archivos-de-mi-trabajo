package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.pp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformDateTimeFormatter$Month {
    NUMERIC,
    DIGIT2,
    LONG,
    SHORT,
    NARROW,
    UNDEFINED;

    public String getSkeleonSymbol() {
        switch (pp4.f[ordinal()]) {
            case 1:
                return "M";
            case 2:
                return "MM";
            case 3:
                return "MMMM";
            case 4:
                return "MMM";
            case 5:
                return "MMMMM";
            case 6:
                return "";
            default:
                gx8.c();
                return null;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (pp4.f[ordinal()]) {
            case 1:
                return "numeric";
            case 2:
                return "2-digit";
            case 3:
                return "long";
            case 4:
                return "short";
            case 5:
                return "narrow";
            case 6:
                return "";
            default:
                gx8.c();
                return null;
        }
    }
}
