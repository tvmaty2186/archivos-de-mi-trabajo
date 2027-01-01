package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Banner$BannerAdType implements Internal.EnumLite {
    XHTML_TEXT_AD(1),
    XHTML_BANNER_AD(2),
    JAVASCRIPT_AD(3),
    IFRAME(4);

    public static final int IFRAME_VALUE = 4;
    public static final int JAVASCRIPT_AD_VALUE = 3;
    public static final int XHTML_BANNER_AD_VALUE = 2;
    public static final int XHTML_TEXT_AD_VALUE = 1;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Banner$BannerAdType> internalValueMap = new s();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Banner$BannerAdType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Banner$BannerAdType forNumber(int i2) {
        if (i2 == 1) {
            return XHTML_TEXT_AD;
        }
        if (i2 == 2) {
            return XHTML_BANNER_AD;
        }
        if (i2 == 3) {
            return JAVASCRIPT_AD;
        }
        if (i2 != 4) {
            return null;
        }
        return IFRAME;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Banner$BannerAdType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return t.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Banner$BannerAdType valueOf(int i2) {
        return forNumber(i2);
    }
}
