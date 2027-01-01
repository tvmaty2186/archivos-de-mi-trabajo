package com.moloco.sdk;

import com.google.protobuf.Internal;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum UserIntent$UserAdInteractionExt$Device$OsType implements Internal.EnumLite {
    UNKNOWN(0),
    ANDROID(1),
    IOS(2),
    UNRECOGNIZED(-1);

    public static final int ANDROID_VALUE = 1;
    public static final int IOS_VALUE = 2;
    public static final int UNKNOWN_VALUE = 0;
    private static final Internal.EnumLiteMap<UserIntent$UserAdInteractionExt$Device$OsType> internalValueMap = new l6();
    private final int value;

    UserIntent$UserAdInteractionExt$Device$OsType(int i2) {
        this.value = i2;
    }

    public static UserIntent$UserAdInteractionExt$Device$OsType forNumber(int i2) {
        if (i2 == 0) {
            return UNKNOWN;
        }
        if (i2 == 1) {
            return ANDROID;
        }
        if (i2 != 2) {
            return null;
        }
        return IOS;
    }

    public static Internal.EnumLiteMap<UserIntent$UserAdInteractionExt$Device$OsType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return m6.a;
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
    public static UserIntent$UserAdInteractionExt$Device$OsType valueOf(int i2) {
        return forNumber(i2);
    }
}
