package com.moloco.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$AssetOneofCase {
    TITLE(3),
    IMG(4),
    VIDEO(5),
    DATA(6),
    ASSETONEOF_NOT_SET(0);

    private final int value;

    BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$AssetOneofCase(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$AssetOneofCase forNumber(int i2) {
        if (i2 == 0) {
            return ASSETONEOF_NOT_SET;
        }
        if (i2 == 3) {
            return TITLE;
        }
        if (i2 == 4) {
            return IMG;
        }
        if (i2 == 5) {
            return VIDEO;
        }
        if (i2 != 6) {
            return null;
        }
        return DATA;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$AssetOneofCase valueOf(int i2) {
        return forNumber(i2);
    }
}
