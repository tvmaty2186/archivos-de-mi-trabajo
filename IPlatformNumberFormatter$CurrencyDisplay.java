package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.qp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformNumberFormatter$CurrencyDisplay {
    SYMBOL,
    NARROWSYMBOL,
    CODE,
    NAME;

    public int getNameStyle() {
        return qp4.f[ordinal()] != 4 ? 0 : 1;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i2 = qp4.f[ordinal()];
        if (i2 == 1) {
            return "symbol";
        }
        if (i2 == 2) {
            return "narrowSymbol";
        }
        if (i2 == 3) {
            return "code";
        }
        if (i2 == 4) {
            return "name";
        }
        gx8.c();
        return null;
    }
}
