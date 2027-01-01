package com.crazymaple.eventtracking.apm;

import com.google.protobuf.Internal;
import defpackage.nx4;
import defpackage.ox4;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IngestStatus implements Internal.EnumLite {
    INGEST_STATUS_UNSPECIFIED(0),
    INGEST_STATUS_VALIDATED(1),
    INGEST_STATUS_ACCEPTED(2),
    INGEST_STATUS_REJECTED(3),
    UNRECOGNIZED(-1);

    public static final int INGEST_STATUS_ACCEPTED_VALUE = 2;
    public static final int INGEST_STATUS_REJECTED_VALUE = 3;
    public static final int INGEST_STATUS_UNSPECIFIED_VALUE = 0;
    public static final int INGEST_STATUS_VALIDATED_VALUE = 1;
    private static final Internal.EnumLiteMap<IngestStatus> internalValueMap = new nx4();
    private final int value;

    IngestStatus(int i2) {
        this.value = i2;
    }

    public static IngestStatus forNumber(int i2) {
        if (i2 == 0) {
            return INGEST_STATUS_UNSPECIFIED;
        }
        if (i2 == 1) {
            return INGEST_STATUS_VALIDATED;
        }
        if (i2 == 2) {
            return INGEST_STATUS_ACCEPTED;
        }
        if (i2 != 3) {
            return null;
        }
        return INGEST_STATUS_REJECTED;
    }

    public static Internal.EnumLiteMap<IngestStatus> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return ox4.a;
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
    public static IngestStatus valueOf(int i2) {
        return forNumber(i2);
    }
}
