package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode implements Internal.EnumLite {
    NONE(0),
    AVERAGE_VOLUME(1),
    PEAK_VOLUME(2),
    LOUDNESS(3),
    CUSTOM_VOLUME(4);

    public static final int AVERAGE_VOLUME_VALUE = 1;
    public static final int CUSTOM_VOLUME_VALUE = 4;
    public static final int LOUDNESS_VALUE = 3;
    public static final int NONE_VALUE = 0;
    public static final int PEAK_VOLUME_VALUE = 2;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode> internalValueMap = new q();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode forNumber(int i2) {
        if (i2 == 0) {
            return NONE;
        }
        if (i2 == 1) {
            return AVERAGE_VOLUME;
        }
        if (i2 == 2) {
            return PEAK_VOLUME;
        }
        if (i2 == 3) {
            return LOUDNESS;
        }
        if (i2 != 4) {
            return null;
        }
        return CUSTOM_VOLUME;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return r.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode valueOf(int i2) {
        return forNumber(i2);
    }
}
