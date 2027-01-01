package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType implements Internal.EnumLite {
    ICON(1),
    LOGO(2),
    MAIN(3);

    public static final int ICON_VALUE = 1;

    @Deprecated
    public static final int LOGO_VALUE = 2;
    public static final int MAIN_VALUE = 3;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType> internalValueMap = new e0();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType forNumber(int i2) {
        if (i2 == 1) {
            return ICON;
        }
        if (i2 == 2) {
            return LOGO;
        }
        if (i2 != 3) {
            return null;
        }
        return MAIN;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return f0.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType valueOf(int i2) {
        return forNumber(i2);
    }
}
