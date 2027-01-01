package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum Init$SDKInitResponse$Region implements Internal.EnumLite {
    UNKNOWN_REGION(0),
    US(1),
    ASIA(2),
    EU(3),
    LOCAL(4),
    UNIT(5),
    INDIA(6),
    UNRECOGNIZED(-1);

    public static final int ASIA_VALUE = 2;
    public static final int EU_VALUE = 3;
    public static final int INDIA_VALUE = 6;
    public static final int LOCAL_VALUE = 4;
    public static final int UNIT_VALUE = 5;
    public static final int UNKNOWN_REGION_VALUE = 0;
    public static final int US_VALUE = 1;
    private static final Internal.EnumLiteMap<Init$SDKInitResponse$Region> internalValueMap = new y4();
    private final int value;

    Init$SDKInitResponse$Region(int i2) {
        this.value = i2;
    }

    public static Init$SDKInitResponse$Region forNumber(int i2) {
        switch (i2) {
            case 0:
                return UNKNOWN_REGION;
            case 1:
                return US;
            case 2:
                return ASIA;
            case 3:
                return EU;
            case 4:
                return LOCAL;
            case 5:
                return UNIT;
            case 6:
                return INDIA;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<Init$SDKInitResponse$Region> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return z4.a;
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
    public static Init$SDKInitResponse$Region valueOf(int i2) {
        return forNumber(i2);
    }
}
