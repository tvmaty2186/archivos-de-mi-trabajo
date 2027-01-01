package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod implements Internal.EnumLite {
    AUTO_PLAY_SOUND_ON(1),
    AUTO_PLAY_SOUND_OFF(2),
    CLICK_TO_PLAY(3),
    MOUSE_OVER(4),
    ENTER_SOUND_ON(5),
    ENTER_SOUND_OFF(6),
    CONTINUOUS(7);

    public static final int AUTO_PLAY_SOUND_OFF_VALUE = 2;
    public static final int AUTO_PLAY_SOUND_ON_VALUE = 1;
    public static final int CLICK_TO_PLAY_VALUE = 3;
    public static final int CONTINUOUS_VALUE = 7;
    public static final int ENTER_SOUND_OFF_VALUE = 6;
    public static final int ENTER_SOUND_ON_VALUE = 5;
    public static final int MOUSE_OVER_VALUE = 4;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod> internalValueMap = new c1();
    private final int value;

    BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod forNumber(int i2) {
        switch (i2) {
            case 1:
                return AUTO_PLAY_SOUND_ON;
            case 2:
                return AUTO_PLAY_SOUND_OFF;
            case 3:
                return CLICK_TO_PLAY;
            case 4:
                return MOUSE_OVER;
            case 5:
                return ENTER_SOUND_ON;
            case 6:
                return ENTER_SOUND_OFF;
            case 7:
                return CONTINUOUS;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return d1.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod valueOf(int i2) {
        return forNumber(i2);
    }
}
