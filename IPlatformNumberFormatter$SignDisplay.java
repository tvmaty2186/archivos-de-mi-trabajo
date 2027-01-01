package com.facebook.hermes.intl;

import com.tiktok.util.TTConst;
import defpackage.gx8;
import defpackage.qp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformNumberFormatter$SignDisplay {
    AUTO,
    ALWAYS,
    NEVER,
    EXCEPTZERO;

    @Override // java.lang.Enum
    public String toString() {
        int i2 = qp4.d[ordinal()];
        if (i2 == 1) {
            return TTConst.TRACK_TYPE_AUTO;
        }
        if (i2 == 2) {
            return "always";
        }
        if (i2 == 3) {
            return "never";
        }
        if (i2 == 4) {
            return "exceptZero";
        }
        gx8.c();
        return null;
    }
}
