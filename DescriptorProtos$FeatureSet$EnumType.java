package androidx.datastore.preferences.protobuf;

import defpackage.nf2;
import defpackage.t57;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$EnumType implements v35 {
    ENUM_TYPE_UNKNOWN(0),
    OPEN(1),
    CLOSED(2);

    public static final int CLOSED_VALUE = 2;
    public static final int ENUM_TYPE_UNKNOWN_VALUE = 0;
    public static final int OPEN_VALUE = 1;
    private static final x35 internalValueMap = new t57(7);
    private final int value;

    DescriptorProtos$FeatureSet$EnumType(int i2) {
        this.value = i2;
    }

    public static DescriptorProtos$FeatureSet$EnumType forNumber(int i2) {
        if (i2 == 0) {
            return ENUM_TYPE_UNKNOWN;
        }
        if (i2 == 1) {
            return OPEN;
        }
        if (i2 != 2) {
            return null;
        }
        return CLOSED;
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.d;
    }

    @Override // defpackage.v35
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$EnumType valueOf(int i2) {
        return forNumber(i2);
    }
}
