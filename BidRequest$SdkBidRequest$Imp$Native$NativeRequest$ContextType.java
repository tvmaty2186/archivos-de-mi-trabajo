package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType implements Internal.EnumLite {
    CONTENT(1),
    SOCIAL(2),
    PRODUCT(3);

    public static final int CONTENT_VALUE = 1;
    public static final int PRODUCT_VALUE = 3;
    public static final int SOCIAL_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType> internalValueMap = new i0();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType forNumber(int i2) {
        if (i2 == 1) {
            return CONTENT;
        }
        if (i2 == 2) {
            return SOCIAL;
        }
        if (i2 != 3) {
            return null;
        }
        return PRODUCT;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return j0.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType valueOf(int i2) {
        return forNumber(i2);
    }
}
