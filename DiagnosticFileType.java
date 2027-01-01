package com.crazymaple.eventtracking.apm;

import com.google.protobuf.Internal;
import defpackage.pi2;
import defpackage.qi2;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum DiagnosticFileType implements Internal.EnumLite {
    DIAGNOSTIC_FILE_TYPE_UNSPECIFIED(0),
    DIAGNOSTIC_FILE_TYPE_STACKTRACE(1),
    DIAGNOSTIC_FILE_TYPE_MINIDUMP(2),
    DIAGNOSTIC_FILE_TYPE_DIAGNOSTIC(3),
    UNRECOGNIZED(-1);

    public static final int DIAGNOSTIC_FILE_TYPE_DIAGNOSTIC_VALUE = 3;
    public static final int DIAGNOSTIC_FILE_TYPE_MINIDUMP_VALUE = 2;
    public static final int DIAGNOSTIC_FILE_TYPE_STACKTRACE_VALUE = 1;
    public static final int DIAGNOSTIC_FILE_TYPE_UNSPECIFIED_VALUE = 0;
    private static final Internal.EnumLiteMap<DiagnosticFileType> internalValueMap = new pi2();
    private final int value;

    DiagnosticFileType(int i2) {
        this.value = i2;
    }

    public static DiagnosticFileType forNumber(int i2) {
        if (i2 == 0) {
            return DIAGNOSTIC_FILE_TYPE_UNSPECIFIED;
        }
        if (i2 == 1) {
            return DIAGNOSTIC_FILE_TYPE_STACKTRACE;
        }
        if (i2 == 2) {
            return DIAGNOSTIC_FILE_TYPE_MINIDUMP;
        }
        if (i2 != 3) {
            return null;
        }
        return DIAGNOSTIC_FILE_TYPE_DIAGNOSTIC;
    }

    public static Internal.EnumLiteMap<DiagnosticFileType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return qi2.a;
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
    public static DiagnosticFileType valueOf(int i2) {
        return forNumber(i2);
    }
}
