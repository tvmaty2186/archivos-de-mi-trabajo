package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType implements Internal.EnumLite {
    UNKNOWN(0),
    WIFI(1),
    CELLULAR(2),
    NO_NETWORK(3),
    UNRECOGNIZED(-1);

    public static final int CELLULAR_VALUE = 2;
    public static final int NO_NETWORK_VALUE = 3;
    public static final int UNKNOWN_VALUE = 0;
    public static final int WIFI_VALUE = 1;
    private static final Internal.EnumLiteMap<BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType> internalValueMap = new t2();
    private final int value;

    BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType(int i2) {
        this.value = i2;
    }

    public static BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType forNumber(int i2) {
        if (i2 == 0) {
            return UNKNOWN;
        }
        if (i2 == 1) {
            return WIFI;
        }
        if (i2 == 2) {
            return CELLULAR;
        }
        if (i2 != 3) {
            return null;
        }
        return NO_NETWORK;
    }

    public static Internal.EnumLiteMap<BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return u2.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        zg0.p("Can't get the number of an unknown enum value.");
        return 0;
    }

    @Deprecated
    public static BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType valueOf(int i2) {
        return forNumber(i2);
    }
}
