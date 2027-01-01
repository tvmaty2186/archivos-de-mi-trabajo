package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$AdPosition implements Internal.EnumLite {
    UNKNOWN(0),
    ABOVE_THE_FOLD(1),
    LOCKED(2),
    BELOW_THE_FOLD(3),
    HEADER(4),
    FOOTER(5),
    SIDEBAR(6),
    AD_POSITION_FULLSCREEN(7);

    public static final int ABOVE_THE_FOLD_VALUE = 1;
    public static final int AD_POSITION_FULLSCREEN_VALUE = 7;
    public static final int BELOW_THE_FOLD_VALUE = 3;
    public static final int FOOTER_VALUE = 5;
    public static final int HEADER_VALUE = 4;
    public static final int LOCKED_VALUE = 2;
    public static final int SIDEBAR_VALUE = 6;
    public static final int UNKNOWN_VALUE = 0;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$AdPosition> internalValueMap = new m();
    private final int value;

    BidRequest$SdkBidRequest$Imp$AdPosition(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$AdPosition forNumber(int i2) {
        switch (i2) {
            case 0:
                return UNKNOWN;
            case 1:
                return ABOVE_THE_FOLD;
            case 2:
                return LOCKED;
            case 3:
                return BELOW_THE_FOLD;
            case 4:
                return HEADER;
            case 5:
                return FOOTER;
            case 6:
                return SIDEBAR;
            case 7:
                return AD_POSITION_FULLSCREEN;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$AdPosition> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return n.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$AdPosition valueOf(int i2) {
        return forNumber(i2);
    }
}
