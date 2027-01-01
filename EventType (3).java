package com.crazymaple.eventtracking.apm;

import com.google.protobuf.Internal;
import defpackage.id3;
import defpackage.kd3;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public enum EventType implements Internal.EnumLite {
    EVENT_TYPE_UNSPECIFIED(0),
    EVENT_TYPE_CRASH(1),
    EVENT_TYPE_ERROR(2),
    EVENT_TYPE_SESSION(3),
    EVENT_TYPE_PERFORMANCE(4),
    UNRECOGNIZED(-1);

    public static final int EVENT_TYPE_CRASH_VALUE = 1;
    public static final int EVENT_TYPE_ERROR_VALUE = 2;
    public static final int EVENT_TYPE_PERFORMANCE_VALUE = 4;
    public static final int EVENT_TYPE_SESSION_VALUE = 3;
    public static final int EVENT_TYPE_UNSPECIFIED_VALUE = 0;
    private static final Internal.EnumLiteMap<EventType> internalValueMap = new id3();
    private final int value;

    EventType(int i2) {
        this.value = i2;
    }

    public static EventType forNumber(int i2) {
        if (i2 == 0) {
            return EVENT_TYPE_UNSPECIFIED;
        }
        if (i2 == 1) {
            return EVENT_TYPE_CRASH;
        }
        if (i2 == 2) {
            return EVENT_TYPE_ERROR;
        }
        if (i2 == 3) {
            return EVENT_TYPE_SESSION;
        }
        if (i2 != 4) {
            return null;
        }
        return EVENT_TYPE_PERFORMANCE;
    }

    public static Internal.EnumLiteMap<EventType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return kd3.a;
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
    public static EventType valueOf(int i2) {
        return forNumber(i2);
    }
}
