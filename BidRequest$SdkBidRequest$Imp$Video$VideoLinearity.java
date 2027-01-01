package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Video$VideoLinearity implements Internal.EnumLite {
    LINEAR(1),
    NON_LINEAR(2);

    public static final int LINEAR_VALUE = 1;
    public static final int NON_LINEAR_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Video$VideoLinearity> internalValueMap = new e1();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Video$VideoLinearity(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Video$VideoLinearity forNumber(int i2) {
        if (i2 == 1) {
            return LINEAR;
        }
        if (i2 != 2) {
            return null;
        }
        return NON_LINEAR;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Video$VideoLinearity> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return f1.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Video$VideoLinearity valueOf(int i2) {
        return forNumber(i2);
    }
}
