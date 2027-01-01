package com.moloco.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum MetricsRequest$SDKInitTrackingRequest$InitStatusCase {
    SUCCESS(1),
    FAILURE(2),
    INITSTATUS_NOT_SET(0);

    private final int value;

    MetricsRequest$SDKInitTrackingRequest$InitStatusCase(int i2) {
        this.value = i2;
    }

    public static MetricsRequest$SDKInitTrackingRequest$InitStatusCase forNumber(int i2) {
        if (i2 == 0) {
            return INITSTATUS_NOT_SET;
        }
        if (i2 == 1) {
            return SUCCESS;
        }
        if (i2 != 2) {
            return null;
        }
        return FAILURE;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static MetricsRequest$SDKInitTrackingRequest$InitStatusCase valueOf(int i2) {
        return forNumber(i2);
    }
}
