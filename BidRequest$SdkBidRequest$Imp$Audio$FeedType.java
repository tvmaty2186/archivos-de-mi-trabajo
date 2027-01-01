package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Audio$FeedType implements Internal.EnumLite {
    MUSIC_SERVICE(1),
    BROADCAST(2),
    PODCAST(3);

    public static final int BROADCAST_VALUE = 2;
    public static final int MUSIC_SERVICE_VALUE = 1;
    public static final int PODCAST_VALUE = 3;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Audio$FeedType> internalValueMap = new o();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Audio$FeedType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Audio$FeedType forNumber(int i2) {
        if (i2 == 1) {
            return MUSIC_SERVICE;
        }
        if (i2 == 2) {
            return BROADCAST;
        }
        if (i2 != 3) {
            return null;
        }
        return PODCAST;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Audio$FeedType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return p.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Audio$FeedType valueOf(int i2) {
        return forNumber(i2);
    }
}
