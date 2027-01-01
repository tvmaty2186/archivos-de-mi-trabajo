package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType implements Internal.EnumLite {
    FIRST_PRICE(1),
    SECOND_PRICE(2),
    FIXED_PRICE(3);

    public static final int FIRST_PRICE_VALUE = 1;
    public static final int FIXED_PRICE_VALUE = 3;
    public static final int SECOND_PRICE_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType> internalValueMap = new q0();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType forNumber(int i2) {
        if (i2 == 1) {
            return FIRST_PRICE;
        }
        if (i2 == 2) {
            return SECOND_PRICE;
        }
        if (i2 != 3) {
            return null;
        }
        return FIXED_PRICE;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return r0.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType valueOf(int i2) {
        return forNumber(i2);
    }
}
