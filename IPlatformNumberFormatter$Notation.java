package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.qp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformNumberFormatter$Notation {
    STANDARD,
    SCIENTIFIC,
    ENGINEERING,
    COMPACT;

    @Override // java.lang.Enum
    public String toString() {
        int i2 = qp4.b[ordinal()];
        if (i2 == 1) {
            return "standard";
        }
        if (i2 == 2) {
            return "scientific";
        }
        if (i2 == 3) {
            return "engineering";
        }
        if (i2 == 4) {
            return "compact";
        }
        gx8.c();
        return null;
    }
}
