package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType implements Internal.EnumLite {
    IN_FEED(1),
    ATOMIC_UNIT(2),
    OUTSIDE(3),
    RECOMMENDATION(4);

    public static final int ATOMIC_UNIT_VALUE = 2;
    public static final int IN_FEED_VALUE = 1;
    public static final int OUTSIDE_VALUE = 3;
    public static final int RECOMMENDATION_VALUE = 4;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType> internalValueMap = new o0();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType forNumber(int i2) {
        if (i2 == 1) {
            return IN_FEED;
        }
        if (i2 == 2) {
            return ATOMIC_UNIT;
        }
        if (i2 == 3) {
            return OUTSIDE;
        }
        if (i2 != 4) {
            return null;
        }
        return RECOMMENDATION;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return p0.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType valueOf(int i2) {
        return forNumber(i2);
    }
}
