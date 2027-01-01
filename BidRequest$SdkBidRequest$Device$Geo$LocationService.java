package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Device$Geo$LocationService implements Internal.EnumLite {
    IP2LOCATION(1),
    NEUSTAR(2),
    MAXMIND(3),
    NETACUITY(4);

    public static final int IP2LOCATION_VALUE = 1;
    public static final int MAXMIND_VALUE = 3;
    public static final int NETACUITY_VALUE = 4;
    public static final int NEUSTAR_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$Geo$LocationService> internalValueMap = new e();
    private final int value;

    BidRequest$SdkBidRequest$Device$Geo$LocationService(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Device$Geo$LocationService forNumber(int i2) {
        if (i2 == 1) {
            return IP2LOCATION;
        }
        if (i2 == 2) {
            return NEUSTAR;
        }
        if (i2 == 3) {
            return MAXMIND;
        }
        if (i2 != 4) {
            return null;
        }
        return NETACUITY;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$Geo$LocationService> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return f.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$Geo$LocationService valueOf(int i2) {
        return forNumber(i2);
    }
}
