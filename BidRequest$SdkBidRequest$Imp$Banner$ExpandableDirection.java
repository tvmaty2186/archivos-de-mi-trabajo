package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection implements Internal.EnumLite {
    LEFT(1),
    RIGHT(2),
    UP(3),
    DOWN(4),
    EXPANDABLE_FULLSCREEN(5),
    RESIZE_MINIMIZE(6);

    public static final int DOWN_VALUE = 4;
    public static final int EXPANDABLE_FULLSCREEN_VALUE = 5;
    public static final int LEFT_VALUE = 1;
    public static final int RESIZE_MINIMIZE_VALUE = 6;
    public static final int RIGHT_VALUE = 2;
    public static final int UP_VALUE = 3;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection> internalValueMap = new u();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection forNumber(int i2) {
        switch (i2) {
            case 1:
                return LEFT;
            case 2:
                return RIGHT;
            case 3:
                return UP;
            case 4:
                return DOWN;
            case 5:
                return EXPANDABLE_FULLSCREEN;
            case 6:
                return RESIZE_MINIMIZE;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return v.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection valueOf(int i2) {
        return forNumber(i2);
    }
}
