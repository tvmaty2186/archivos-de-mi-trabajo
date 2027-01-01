package com.facebook.hermes.intl;

import android.icu.text.MeasureFormat;
import defpackage.gx8;
import defpackage.qp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformNumberFormatter$UnitDisplay {
    SHORT,
    NARROW,
    LONG;

    public MeasureFormat.FormatWidth getFormatWidth() {
        int i2 = qp4.e[ordinal()];
        if (i2 != 2) {
            return i2 != 3 ? MeasureFormat.FormatWidth.SHORT : MeasureFormat.FormatWidth.WIDE;
        }
        return MeasureFormat.FormatWidth.NARROW;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i2 = qp4.e[ordinal()];
        if (i2 == 1) {
            return "short";
        }
        if (i2 == 2) {
            return "narrow";
        }
        if (i2 == 3) {
            return "long";
        }
        gx8.c();
        return null;
    }
}
