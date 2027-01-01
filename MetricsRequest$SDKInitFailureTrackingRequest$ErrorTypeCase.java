package com.moloco.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public enum MetricsRequest$SDKInitFailureTrackingRequest$ErrorTypeCase {
    SERVER_ERROR(1),
    CLIENT_ERROR(2),
    ERRORTYPE_NOT_SET(0);

    private final int value;

    MetricsRequest$SDKInitFailureTrackingRequest$ErrorTypeCase(int i2) {
        this.value = i2;
    }

    public static MetricsRequest$SDKInitFailureTrackingRequest$ErrorTypeCase forNumber(int i2) {
        if (i2 == 0) {
            return ERRORTYPE_NOT_SET;
        }
        if (i2 == 1) {
            return SERVER_ERROR;
        }
        if (i2 != 2) {
            return null;
        }
        return CLIENT_ERROR;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static MetricsRequest$SDKInitFailureTrackingRequest$ErrorTypeCase valueOf(int i2) {
        return forNumber(i2);
    }
}
