package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.pp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformDateTimeFormatter$TimeZoneName {
    LONG,
    LONGOFFSET,
    LONGGENERIC,
    SHORT,
    SHORTOFFSET,
    SHORTGENERIC,
    UNDEFINED;

    public String getSkeleonSymbol() {
        switch (pp4.k[ordinal()]) {
            case 1:
                return "zzzz";
            case 2:
                return "OOOO";
            case 3:
                return "vvvv";
            case 4:
                return "z";
            case 5:
                return "O";
            case 6:
                return "v";
            case 7:
                return "";
            default:
                gx8.c();
                return null;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (pp4.k[ordinal()]) {
            case 1:
                return "long";
            case 2:
                return "longOffset";
            case 3:
                return "longGeneric";
            case 4:
                return "short";
            case 5:
                return "shortOffset";
            case 6:
                return "shortGeneric";
            case 7:
                return "";
            default:
                gx8.c();
                return null;
        }
    }
}
