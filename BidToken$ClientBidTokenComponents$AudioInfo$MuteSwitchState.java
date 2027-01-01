package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState implements Internal.EnumLite {
    SILENT(0),
    VIBRATE(1),
    NORMAL(2),
    UNRECOGNIZED(-1);

    public static final int NORMAL_VALUE = 2;
    public static final int SILENT_VALUE = 0;
    public static final int VIBRATE_VALUE = 1;
    private static final Internal.EnumLiteMap<BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState> internalValueMap = new w1();
    private final int value;

    BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState(int i2) {
        this.value = i2;
    }

    public static BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState forNumber(int i2) {
        if (i2 == 0) {
            return SILENT;
        }
        if (i2 == 1) {
            return VIBRATE;
        }
        if (i2 != 2) {
            return null;
        }
        return NORMAL;
    }

    public static Internal.EnumLiteMap<BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return x1.a;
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
    public static BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState valueOf(int i2) {
        return forNumber(i2);
    }
}
