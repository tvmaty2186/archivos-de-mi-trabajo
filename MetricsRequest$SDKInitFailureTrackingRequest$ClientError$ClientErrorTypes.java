package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes implements Internal.EnumLite {
    UNKNOWN(0),
    HTTP_SSL_ERROR(1),
    HTTP_UKNOWN_HOST(2),
    HTTP_REQUEST_TIMEOUT(3),
    HTTP_SOCKET(4),
    ANDROID_WORK_MANAGER_ISSUE(5),
    UNRECOGNIZED(-1);

    public static final int ANDROID_WORK_MANAGER_ISSUE_VALUE = 5;
    public static final int HTTP_REQUEST_TIMEOUT_VALUE = 3;
    public static final int HTTP_SOCKET_VALUE = 4;
    public static final int HTTP_SSL_ERROR_VALUE = 1;
    public static final int HTTP_UKNOWN_HOST_VALUE = 2;
    public static final int UNKNOWN_VALUE = 0;
    private static final Internal.EnumLiteMap<MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes> internalValueMap = new m5();
    private final int value;

    MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes(int i2) {
        this.value = i2;
    }

    public static MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes forNumber(int i2) {
        if (i2 == 0) {
            return UNKNOWN;
        }
        if (i2 == 1) {
            return HTTP_SSL_ERROR;
        }
        if (i2 == 2) {
            return HTTP_UKNOWN_HOST;
        }
        if (i2 == 3) {
            return HTTP_REQUEST_TIMEOUT;
        }
        if (i2 == 4) {
            return HTTP_SOCKET;
        }
        if (i2 != 5) {
            return null;
        }
        return ANDROID_WORK_MANAGER_ISSUE;
    }

    public static Internal.EnumLiteMap<MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return n5.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        zg0.p("Can't get the number of an unknown enum value.");
        return 0;
    }

    @Deprecated
    public static MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes valueOf(int i2) {
        return forNumber(i2);
    }
}
