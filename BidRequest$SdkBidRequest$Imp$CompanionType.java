package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$CompanionType implements Internal.EnumLite {
    STATIC(1),
    HTML(2),
    COMPANION_IFRAME(3);

    public static final int COMPANION_IFRAME_VALUE = 3;
    public static final int HTML_VALUE = 2;
    public static final int STATIC_VALUE = 1;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$CompanionType> internalValueMap = new w();
    private final int value;

    BidRequest$SdkBidRequest$Imp$CompanionType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$CompanionType forNumber(int i2) {
        if (i2 == 1) {
            return STATIC;
        }
        if (i2 == 2) {
            return HTML;
        }
        if (i2 != 3) {
            return null;
        }
        return COMPANION_IFRAME;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$CompanionType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return x.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$CompanionType valueOf(int i2) {
        return forNumber(i2);
    }
}
