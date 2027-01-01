package com.moloco.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Native$RequestOneofCase {
    REQUEST(1),
    REQUEST_NATIVE(50),
    REQUESTONEOF_NOT_SET(0);

    private final int value;

    BidRequest$SdkBidRequest$Imp$Native$RequestOneofCase(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$RequestOneofCase forNumber(int i2) {
        if (i2 == 0) {
            return REQUESTONEOF_NOT_SET;
        }
        if (i2 == 1) {
            return REQUEST;
        }
        if (i2 != 50) {
            return null;
        }
        return REQUEST_NATIVE;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$RequestOneofCase valueOf(int i2) {
        return forNumber(i2);
    }
}
