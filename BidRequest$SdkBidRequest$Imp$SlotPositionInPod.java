package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$SlotPositionInPod implements Internal.EnumLite {
    SLOT_POSITION_POD_ANY(0),
    SLOT_POSITION_POD_LAST(-1),
    SLOT_POSITION_POD_FIRST(1),
    SLOT_POSITION_POD_FIRST_OR_LAST(2);

    public static final int SLOT_POSITION_POD_ANY_VALUE = 0;
    public static final int SLOT_POSITION_POD_FIRST_OR_LAST_VALUE = 2;
    public static final int SLOT_POSITION_POD_FIRST_VALUE = 1;
    public static final int SLOT_POSITION_POD_LAST_VALUE = -1;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$SlotPositionInPod> internalValueMap = new y0();
    private final int value;

    BidRequest$SdkBidRequest$Imp$SlotPositionInPod(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$SlotPositionInPod forNumber(int i2) {
        if (i2 == -1) {
            return SLOT_POSITION_POD_LAST;
        }
        if (i2 == 0) {
            return SLOT_POSITION_POD_ANY;
        }
        if (i2 == 1) {
            return SLOT_POSITION_POD_FIRST;
        }
        if (i2 != 2) {
            return null;
        }
        return SLOT_POSITION_POD_FIRST_OR_LAST;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$SlotPositionInPod> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return z0.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$SlotPositionInPod valueOf(int i2) {
        return forNumber(i2);
    }
}
