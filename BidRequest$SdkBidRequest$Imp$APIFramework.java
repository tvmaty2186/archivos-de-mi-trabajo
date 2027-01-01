package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$APIFramework implements Internal.EnumLite {
    VPAID_1(1),
    VPAID_2(2),
    MRAID_1(3),
    ORMMA(4),
    MRAID_2(5),
    MRAID_3(6),
    OMID_1(7),
    SIMID_1_0(8),
    SIMID_1_1(9);

    public static final int MRAID_1_VALUE = 3;
    public static final int MRAID_2_VALUE = 5;
    public static final int MRAID_3_VALUE = 6;
    public static final int OMID_1_VALUE = 7;
    public static final int ORMMA_VALUE = 4;
    public static final int SIMID_1_0_VALUE = 8;
    public static final int SIMID_1_1_VALUE = 9;
    public static final int VPAID_1_VALUE = 1;
    public static final int VPAID_2_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$APIFramework> internalValueMap = new k();
    private final int value;

    BidRequest$SdkBidRequest$Imp$APIFramework(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$APIFramework forNumber(int i2) {
        switch (i2) {
            case 1:
                return VPAID_1;
            case 2:
                return VPAID_2;
            case 3:
                return MRAID_1;
            case 4:
                return ORMMA;
            case 5:
                return MRAID_2;
            case 6:
                return MRAID_3;
            case 7:
                return OMID_1;
            case 8:
                return SIMID_1_0;
            case 9:
                return SIMID_1_1;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$APIFramework> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return l.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$APIFramework valueOf(int i2) {
        return forNumber(i2);
    }
}
