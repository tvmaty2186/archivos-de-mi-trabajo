package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Protocol implements Internal.EnumLite {
    VAST_1_0(1),
    VAST_2_0(2),
    VAST_3_0(3),
    VAST_1_0_WRAPPER(4),
    VAST_2_0_WRAPPER(5),
    VAST_3_0_WRAPPER(6),
    VAST_4_0(7),
    VAST_4_0_WRAPPER(8),
    DAAST_1_0(9),
    DAAST_1_0_WRAPPER(10),
    VAST_4_1(11),
    VAST_4_1_WRAPPER(12),
    VAST_4_2(13),
    VAST_4_2_WRAPPER(14);

    public static final int DAAST_1_0_VALUE = 9;
    public static final int DAAST_1_0_WRAPPER_VALUE = 10;
    public static final int VAST_1_0_VALUE = 1;
    public static final int VAST_1_0_WRAPPER_VALUE = 4;
    public static final int VAST_2_0_VALUE = 2;
    public static final int VAST_2_0_WRAPPER_VALUE = 5;
    public static final int VAST_3_0_VALUE = 3;
    public static final int VAST_3_0_WRAPPER_VALUE = 6;
    public static final int VAST_4_0_VALUE = 7;
    public static final int VAST_4_0_WRAPPER_VALUE = 8;
    public static final int VAST_4_1_VALUE = 11;
    public static final int VAST_4_1_WRAPPER_VALUE = 12;
    public static final int VAST_4_2_VALUE = 13;
    public static final int VAST_4_2_WRAPPER_VALUE = 14;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Protocol> internalValueMap = new u0();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Protocol(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Protocol forNumber(int i2) {
        switch (i2) {
            case 1:
                return VAST_1_0;
            case 2:
                return VAST_2_0;
            case 3:
                return VAST_3_0;
            case 4:
                return VAST_1_0_WRAPPER;
            case 5:
                return VAST_2_0_WRAPPER;
            case 6:
                return VAST_3_0_WRAPPER;
            case 7:
                return VAST_4_0;
            case 8:
                return VAST_4_0_WRAPPER;
            case 9:
                return DAAST_1_0;
            case 10:
                return DAAST_1_0_WRAPPER;
            case 11:
                return VAST_4_1;
            case 12:
                return VAST_4_1_WRAPPER;
            case 13:
                return VAST_4_2;
            case 14:
                return VAST_4_2_WRAPPER;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Protocol> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return v0.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Protocol valueOf(int i2) {
        return forNumber(i2);
    }
}
