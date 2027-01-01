package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum Init$SDKInitResponse$AdUnit$Native$Type implements Internal.EnumLite {
    UNKNOWN_TYPE(0),
    LOGO(1),
    IMAGE(2),
    VIDEO(3),
    UNRECOGNIZED(-1);

    public static final int IMAGE_VALUE = 2;
    public static final int LOGO_VALUE = 1;
    public static final int UNKNOWN_TYPE_VALUE = 0;
    public static final int VIDEO_VALUE = 3;
    private static final Internal.EnumLiteMap<Init$SDKInitResponse$AdUnit$Native$Type> internalValueMap = new c4();
    private final int value;

    Init$SDKInitResponse$AdUnit$Native$Type(int i2) {
        this.value = i2;
    }

    public static Init$SDKInitResponse$AdUnit$Native$Type forNumber(int i2) {
        if (i2 == 0) {
            return UNKNOWN_TYPE;
        }
        if (i2 == 1) {
            return LOGO;
        }
        if (i2 == 2) {
            return IMAGE;
        }
        if (i2 != 3) {
            return null;
        }
        return VIDEO;
    }

    public static Internal.EnumLiteMap<Init$SDKInitResponse$AdUnit$Native$Type> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return d4.a;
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
    public static Init$SDKInitResponse$AdUnit$Native$Type valueOf(int i2) {
        return forNumber(i2);
    }
}
