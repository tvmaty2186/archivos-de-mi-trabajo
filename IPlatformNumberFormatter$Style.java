package com.facebook.hermes.intl;

import defpackage.gx8;
import defpackage.qp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformNumberFormatter$Style {
    DECIMAL,
    PERCENT,
    CURRENCY,
    UNIT;

    public int getInitialNumberFormatStyle(IPlatformNumberFormatter$Notation iPlatformNumberFormatter$Notation, IPlatformNumberFormatter$CurrencySign iPlatformNumberFormatter$CurrencySign) throws JSRangeErrorException {
        int i2 = qp4.a[ordinal()];
        if (i2 == 2) {
            return 2;
        }
        if (i2 != 3) {
            return (iPlatformNumberFormatter$Notation == IPlatformNumberFormatter$Notation.SCIENTIFIC || iPlatformNumberFormatter$Notation == IPlatformNumberFormatter$Notation.ENGINEERING) ? 3 : 0;
        }
        if (iPlatformNumberFormatter$CurrencySign == IPlatformNumberFormatter$CurrencySign.ACCOUNTING) {
            return 7;
        }
        if (iPlatformNumberFormatter$CurrencySign == IPlatformNumberFormatter$CurrencySign.STANDARD) {
            return 1;
        }
        throw new JSRangeErrorException("Unrecognized formatting style requested.");
    }

    @Override // java.lang.Enum
    public String toString() {
        int i2 = qp4.a[ordinal()];
        if (i2 == 1) {
            return "decimal";
        }
        if (i2 == 2) {
            return "percent";
        }
        if (i2 == 3) {
            return "currency";
        }
        if (i2 == 4) {
            return "unit";
        }
        gx8.c();
        return null;
    }
}
