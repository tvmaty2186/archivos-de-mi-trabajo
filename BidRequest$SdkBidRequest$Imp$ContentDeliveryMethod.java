package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod implements Internal.EnumLite {
    STREAMING(1),
    PROGRESSIVE(2),
    DOWNLOAD(3);

    public static final int DOWNLOAD_VALUE = 3;
    public static final int PROGRESSIVE_VALUE = 2;
    public static final int STREAMING_VALUE = 1;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod> internalValueMap = new y();
    private final int value;

    BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod forNumber(int i2) {
        if (i2 == 1) {
            return STREAMING;
        }
        if (i2 == 2) {
            return PROGRESSIVE;
        }
        if (i2 != 3) {
            return null;
        }
        return DOWNLOAD;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return z.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod valueOf(int i2) {
        return forNumber(i2);
    }
}
