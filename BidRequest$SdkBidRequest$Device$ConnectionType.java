package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Device$ConnectionType implements Internal.EnumLite {
    CONNECTION_UNKNOWN(0),
    ETHERNET(1),
    WIFI(2),
    CELL_UNKNOWN(3),
    CELL_2G(4),
    CELL_3G(5),
    CELL_4G(6),
    CELL_5G(7);

    public static final int CELL_2G_VALUE = 4;
    public static final int CELL_3G_VALUE = 5;
    public static final int CELL_4G_VALUE = 6;
    public static final int CELL_5G_VALUE = 7;
    public static final int CELL_UNKNOWN_VALUE = 3;
    public static final int CONNECTION_UNKNOWN_VALUE = 0;
    public static final int ETHERNET_VALUE = 1;
    public static final int WIFI_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$ConnectionType> internalValueMap = new a();
    private final int value;

    BidRequest$SdkBidRequest$Device$ConnectionType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Device$ConnectionType forNumber(int i2) {
        switch (i2) {
            case 0:
                return CONNECTION_UNKNOWN;
            case 1:
                return ETHERNET;
            case 2:
                return WIFI;
            case 3:
                return CELL_UNKNOWN;
            case 4:
                return CELL_2G;
            case 5:
                return CELL_3G;
            case 6:
                return CELL_4G;
            case 7:
                return CELL_5G;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$ConnectionType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$ConnectionType valueOf(int i2) {
        return forNumber(i2);
    }
}
