package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode implements Internal.EnumLite {
    COMPLETION_OR_USER(1),
    LEAVING_OR_USER(2),
    LEAVING_CONTINUES_OR_USER(3);

    public static final int COMPLETION_OR_USER_VALUE = 1;
    public static final int LEAVING_CONTINUES_OR_USER_VALUE = 3;
    public static final int LEAVING_OR_USER_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode> internalValueMap = new a1();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode forNumber(int i2) {
        if (i2 == 1) {
            return COMPLETION_OR_USER;
        }
        if (i2 == 2) {
            return LEAVING_OR_USER;
        }
        if (i2 != 3) {
            return null;
        }
        return LEAVING_CONTINUES_OR_USER;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b1.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode valueOf(int i2) {
        return forNumber(i2);
    }
}
