package androidx.datastore.preferences.protobuf;

import defpackage.k05;
import defpackage.nf2;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$Utf8Validation implements v35 {
    UTF8_VALIDATION_UNKNOWN(0),
    VERIFY(2),
    NONE(3);

    public static final int NONE_VALUE = 3;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    public static final int VERIFY_VALUE = 2;
    private static final x35 internalValueMap = new k05(8);
    private final int value;

    DescriptorProtos$FeatureSet$Utf8Validation(int i2) {
        this.value = i2;
    }

    public static DescriptorProtos$FeatureSet$Utf8Validation forNumber(int i2) {
        if (i2 == 0) {
            return UTF8_VALIDATION_UNKNOWN;
        }
        if (i2 == 2) {
            return VERIFY;
        }
        if (i2 != 3) {
            return null;
        }
        return NONE;
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.f3719i;
    }

    @Override // defpackage.v35
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$Utf8Validation valueOf(int i2) {
        return forNumber(i2);
    }
}
