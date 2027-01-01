package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType implements Internal.EnumLite {
    SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN(0),
    CLIENT_SIDE_ONLY(1),
    SERVER_SIDE_STITCHED_CLIENT_TRACKER(2),
    SERVER_SIDE_ONLY(3);

    public static final int CLIENT_SIDE_ONLY_VALUE = 1;
    public static final int SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN_VALUE = 0;
    public static final int SERVER_SIDE_ONLY_VALUE = 3;
    public static final int SERVER_SIDE_STITCHED_CLIENT_TRACKER_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType> internalValueMap = new w0();
    private final int value;

    BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType forNumber(int i2) {
        if (i2 == 0) {
            return SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN;
        }
        if (i2 == 1) {
            return CLIENT_SIDE_ONLY;
        }
        if (i2 == 2) {
            return SERVER_SIDE_STITCHED_CLIENT_TRACKER;
        }
        if (i2 != 3) {
            return null;
        }
        return SERVER_SIDE_ONLY;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return x0.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType valueOf(int i2) {
        return forNumber(i2);
    }
}
