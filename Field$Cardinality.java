package androidx.datastore.preferences.protobuf;

import defpackage.kl4;
import defpackage.nf2;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum Field$Cardinality implements v35 {
    CARDINALITY_UNKNOWN(0),
    CARDINALITY_OPTIONAL(1),
    CARDINALITY_REQUIRED(2),
    CARDINALITY_REPEATED(3),
    UNRECOGNIZED(-1);

    public static final int CARDINALITY_OPTIONAL_VALUE = 1;
    public static final int CARDINALITY_REPEATED_VALUE = 3;
    public static final int CARDINALITY_REQUIRED_VALUE = 2;
    public static final int CARDINALITY_UNKNOWN_VALUE = 0;
    private static final x35 internalValueMap = new kl4(10);
    private final int value;

    Field$Cardinality(int i2) {
        this.value = i2;
    }

    public static Field$Cardinality forNumber(int i2) {
        if (i2 == 0) {
            return CARDINALITY_UNKNOWN;
        }
        if (i2 == 1) {
            return CARDINALITY_OPTIONAL;
        }
        if (i2 == 2) {
            return CARDINALITY_REQUIRED;
        }
        if (i2 != 3) {
            return null;
        }
        return CARDINALITY_REPEATED;
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.s;
    }

    @Override // defpackage.v35
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        zg0.p("Can't get the number of an unknown enum value.");
        return 0;
    }

    @Deprecated
    public static Field$Cardinality valueOf(int i2) {
        return forNumber(i2);
    }
}
