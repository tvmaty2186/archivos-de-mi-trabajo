package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public enum TJStatus {
    FALSE,
    TRUE,
    UNKNOWN;

    TJStatus() {
    }

    public static TJStatus valueOf(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? UNKNOWN : TRUE;
        }
        return FALSE;
    }

    public Boolean getBoolean() {
        int i2 = j0.a[ordinal()];
        if (i2 == 1) {
            return Boolean.FALSE;
        }
        if (i2 != 2) {
            return null;
        }
        return Boolean.TRUE;
    }

    public int getValue() {
        int i2 = j0.a[ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? 2 : 1;
        }
        return 0;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(getValue());
    }
}
