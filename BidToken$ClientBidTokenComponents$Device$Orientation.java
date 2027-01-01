package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidToken$ClientBidTokenComponents$Device$Orientation implements Internal.EnumLite {
    UNKNOWN(0),
    PORTRAIT(1),
    LANDSCAPE(2),
    UNRECOGNIZED(-1);

    public static final int LANDSCAPE_VALUE = 2;
    public static final int PORTRAIT_VALUE = 1;
    public static final int UNKNOWN_VALUE = 0;
    private static final Internal.EnumLiteMap<BidToken$ClientBidTokenComponents$Device$Orientation> internalValueMap = new f2();
    private final int value;

    BidToken$ClientBidTokenComponents$Device$Orientation(int i2) {
        this.value = i2;
    }

    public static BidToken$ClientBidTokenComponents$Device$Orientation forNumber(int i2) {
        if (i2 == 0) {
            return UNKNOWN;
        }
        if (i2 == 1) {
            return PORTRAIT;
        }
        if (i2 != 2) {
            return null;
        }
        return LANDSCAPE;
    }

    public static Internal.EnumLiteMap<BidToken$ClientBidTokenComponents$Device$Orientation> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return g2.a;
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
    public static BidToken$ClientBidTokenComponents$Device$Orientation valueOf(int i2) {
        return forNumber(i2);
    }
}
