package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$PodSequence implements Internal.EnumLite {
    POD_SEQUENCE_ANY(0),
    POD_SEQUENCE_LAST(-1),
    POD_SEQUENCE_FIRST(1);

    public static final int POD_SEQUENCE_ANY_VALUE = 0;
    public static final int POD_SEQUENCE_FIRST_VALUE = 1;
    public static final int POD_SEQUENCE_LAST_VALUE = -1;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$PodSequence> internalValueMap = new s0();
    private final int value;

    BidRequest$SdkBidRequest$Imp$PodSequence(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$PodSequence forNumber(int i2) {
        if (i2 == -1) {
            return POD_SEQUENCE_LAST;
        }
        if (i2 == 0) {
            return POD_SEQUENCE_ANY;
        }
        if (i2 != 1) {
            return null;
        }
        return POD_SEQUENCE_FIRST;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$PodSequence> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return t0.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$PodSequence valueOf(int i2) {
        return forNumber(i2);
    }
}
