package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus implements Internal.EnumLite {
    UNKNOWN(0),
    CHARGING(1),
    DISCHARGING(2),
    NOT_CHARGING(3),
    FULL(4),
    UNRECOGNIZED(-1);

    public static final int CHARGING_VALUE = 1;
    public static final int DISCHARGING_VALUE = 2;
    public static final int FULL_VALUE = 4;
    public static final int NOT_CHARGING_VALUE = 3;
    public static final int UNKNOWN_VALUE = 0;
    private static final Internal.EnumLiteMap<BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus> internalValueMap = new z1();
    private final int value;

    BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus(int i2) {
        this.value = i2;
    }

    public static BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus forNumber(int i2) {
        if (i2 == 0) {
            return UNKNOWN;
        }
        if (i2 == 1) {
            return CHARGING;
        }
        if (i2 == 2) {
            return DISCHARGING;
        }
        if (i2 == 3) {
            return NOT_CHARGING;
        }
        if (i2 != 4) {
            return null;
        }
        return FULL;
    }

    public static Internal.EnumLiteMap<BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return a2.a;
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
    public static BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus valueOf(int i2) {
        return forNumber(i2);
    }
}
