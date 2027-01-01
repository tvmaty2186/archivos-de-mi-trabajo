package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Device$Geo$LocationType implements Internal.EnumLite {
    GPS_LOCATION(1),
    IP(2),
    USER_PROVIDED(3);

    public static final int GPS_LOCATION_VALUE = 1;
    public static final int IP_VALUE = 2;
    public static final int USER_PROVIDED_VALUE = 3;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$Geo$LocationType> internalValueMap = new g();
    private final int value;

    BidRequest$SdkBidRequest$Device$Geo$LocationType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Device$Geo$LocationType forNumber(int i2) {
        if (i2 == 1) {
            return GPS_LOCATION;
        }
        if (i2 == 2) {
            return IP;
        }
        if (i2 != 3) {
            return null;
        }
        return USER_PROVIDED;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$Geo$LocationType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return h.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$Geo$LocationType valueOf(int i2) {
        return forNumber(i2);
    }
}
