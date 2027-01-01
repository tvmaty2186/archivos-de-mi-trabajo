package com.facebook.hermes.intl;

import com.tapjoy.TJAdUnitConstants;
import defpackage.gx8;
import defpackage.op4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformCollator$CaseFirst {
    UPPER,
    LOWER,
    FALSE;

    @Override // java.lang.Enum
    public String toString() {
        int i2 = op4.c[ordinal()];
        if (i2 == 1) {
            return "upper";
        }
        if (i2 == 2) {
            return "lower";
        }
        if (i2 == 3) {
            return TJAdUnitConstants.String.FALSE;
        }
        gx8.c();
        return null;
    }
}
