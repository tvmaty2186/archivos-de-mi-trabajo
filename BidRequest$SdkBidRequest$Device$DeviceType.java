package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Device$DeviceType implements Internal.EnumLite {
    MOBILE(1),
    PERSONAL_COMPUTER(2),
    CONNECTED_TV(3),
    HIGHEND_PHONE(4),
    TABLET(5),
    CONNECTED_DEVICE(6),
    SET_TOP_BOX(7),
    OOH_DEVICE(8);

    public static final int CONNECTED_DEVICE_VALUE = 6;
    public static final int CONNECTED_TV_VALUE = 3;
    public static final int HIGHEND_PHONE_VALUE = 4;
    public static final int MOBILE_VALUE = 1;
    public static final int OOH_DEVICE_VALUE = 8;
    public static final int PERSONAL_COMPUTER_VALUE = 2;
    public static final int SET_TOP_BOX_VALUE = 7;
    public static final int TABLET_VALUE = 5;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$DeviceType> internalValueMap = new c();
    private final int value;

    BidRequest$SdkBidRequest$Device$DeviceType(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Device$DeviceType forNumber(int i2) {
        switch (i2) {
            case 1:
                return MOBILE;
            case 2:
                return PERSONAL_COMPUTER;
            case 3:
                return CONNECTED_TV;
            case 4:
                return HIGHEND_PHONE;
            case 5:
                return TABLET;
            case 6:
                return CONNECTED_DEVICE;
            case 7:
                return SET_TOP_BOX;
            case 8:
                return OOH_DEVICE;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$DeviceType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return d.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$DeviceType valueOf(int i2) {
        return forNumber(i2);
    }
}
