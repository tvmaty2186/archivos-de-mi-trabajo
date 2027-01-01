package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum Init$SDKInitResponse$AdUnit$InventoryType implements Internal.EnumLite {
    INVALID(0),
    BANNER(1),
    INTERSTITIAL(2),
    NATIVE(3),
    REWARD_VIDEO(4),
    MREC(6),
    UNRECOGNIZED(-1);

    public static final int BANNER_VALUE = 1;
    public static final int INTERSTITIAL_VALUE = 2;
    public static final int INVALID_VALUE = 0;
    public static final int MREC_VALUE = 6;
    public static final int NATIVE_VALUE = 3;
    public static final int REWARD_VIDEO_VALUE = 4;
    private static final Internal.EnumLiteMap<Init$SDKInitResponse$AdUnit$InventoryType> internalValueMap = new z3();
    private final int value;

    Init$SDKInitResponse$AdUnit$InventoryType(int i2) {
        this.value = i2;
    }

    public static Init$SDKInitResponse$AdUnit$InventoryType forNumber(int i2) {
        if (i2 == 0) {
            return INVALID;
        }
        if (i2 == 1) {
            return BANNER;
        }
        if (i2 == 2) {
            return INTERSTITIAL;
        }
        if (i2 == 3) {
            return NATIVE;
        }
        if (i2 == 4) {
            return REWARD_VIDEO;
        }
        if (i2 != 6) {
            return null;
        }
        return MREC;
    }

    public static Internal.EnumLiteMap<Init$SDKInitResponse$AdUnit$InventoryType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return a4.a;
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
    public static Init$SDKInitResponse$AdUnit$InventoryType valueOf(int i2) {
        return forNumber(i2);
    }
}
