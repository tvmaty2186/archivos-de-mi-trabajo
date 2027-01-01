package androidx.datastore.preferences.protobuf;

import defpackage.nf2;
import defpackage.s57;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$ExtensionRangeOptions$VerificationState implements v35 {
    DECLARATION(0),
    UNVERIFIED(1);

    public static final int DECLARATION_VALUE = 0;
    public static final int UNVERIFIED_VALUE = 1;
    private static final x35 internalValueMap = new s57(7);
    private final int value;

    DescriptorProtos$ExtensionRangeOptions$VerificationState(int i2) {
        this.value = i2;
    }

    public static DescriptorProtos$ExtensionRangeOptions$VerificationState forNumber(int i2) {
        if (i2 == 0) {
            return DECLARATION;
        }
        if (i2 != 1) {
            return null;
        }
        return UNVERIFIED;
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.c;
    }

    @Override // defpackage.v35
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$ExtensionRangeOptions$VerificationState valueOf(int i2) {
        return forNumber(i2);
    }
}
