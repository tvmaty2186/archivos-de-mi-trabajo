package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum Init$SDKInitResponse$SupportedNetworks implements Internal.EnumLite {
    UNKNOWN(0),
    MAX(1),
    LEVEL_PLAY(2),
    UNRECOGNIZED(-1);

    public static final int LEVEL_PLAY_VALUE = 2;
    public static final int MAX_VALUE = 1;
    public static final int UNKNOWN_VALUE = 0;
    private static final Internal.EnumLiteMap<Init$SDKInitResponse$SupportedNetworks> internalValueMap = new a5();
    private final int value;

    Init$SDKInitResponse$SupportedNetworks(int i2) {
        this.value = i2;
    }

    public static Init$SDKInitResponse$SupportedNetworks forNumber(int i2) {
        if (i2 == 0) {
            return UNKNOWN;
        }
        if (i2 == 1) {
            return MAX;
        }
        if (i2 != 2) {
            return null;
        }
        return LEVEL_PLAY;
    }

    public static Internal.EnumLiteMap<Init$SDKInitResponse$SupportedNetworks> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b5.a;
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
    public static Init$SDKInitResponse$SupportedNetworks valueOf(int i2) {
        return forNumber(i2);
    }
}
