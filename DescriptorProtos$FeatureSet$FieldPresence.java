package androidx.datastore.preferences.protobuf;

import defpackage.nf2;
import defpackage.u57;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$FieldPresence implements v35 {
    FIELD_PRESENCE_UNKNOWN(0),
    EXPLICIT(1),
    IMPLICIT(2),
    LEGACY_REQUIRED(3);

    public static final int EXPLICIT_VALUE = 1;
    public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
    public static final int IMPLICIT_VALUE = 2;
    public static final int LEGACY_REQUIRED_VALUE = 3;
    private static final x35 internalValueMap = new u57(7);
    private final int value;

    DescriptorProtos$FeatureSet$FieldPresence(int i2) {
        this.value = i2;
    }

    public static DescriptorProtos$FeatureSet$FieldPresence forNumber(int i2) {
        if (i2 == 0) {
            return FIELD_PRESENCE_UNKNOWN;
        }
        if (i2 == 1) {
            return EXPLICIT;
        }
        if (i2 == 2) {
            return IMPLICIT;
        }
        if (i2 != 3) {
            return null;
        }
        return LEGACY_REQUIRED;
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.e;
    }

    @Override // defpackage.v35
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$FieldPresence valueOf(int i2) {
        return forNumber(i2);
    }
}
