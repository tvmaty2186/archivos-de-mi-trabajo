package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public enum TJSegment {
    NON_PAYER,
    PAYER,
    VIP,
    UNKNOWN;

    TJSegment() {
    }

    public static TJSegment valueOf(int i2) {
        if (i2 == 0) {
            return NON_PAYER;
        }
        if (i2 != 1) {
            return i2 != 2 ? UNKNOWN : VIP;
        }
        return PAYER;
    }

    public int getValue() {
        int i2 = e0.a[ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? -1 : 2;
        }
        return 1;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(getValue());
    }
}
