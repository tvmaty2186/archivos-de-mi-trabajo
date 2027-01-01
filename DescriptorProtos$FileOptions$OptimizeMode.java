package androidx.datastore.preferences.protobuf;

import defpackage.mf9;
import defpackage.nf2;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$FileOptions$OptimizeMode implements v35 {
    SPEED(1),
    CODE_SIZE(2),
    LITE_RUNTIME(3);

    public static final int CODE_SIZE_VALUE = 2;
    public static final int LITE_RUNTIME_VALUE = 3;
    public static final int SPEED_VALUE = 1;
    private static final x35 internalValueMap = new mf9(8);
    private final int value;

    DescriptorProtos$FileOptions$OptimizeMode(int i2) {
        this.value = i2;
    }

    public static DescriptorProtos$FileOptions$OptimizeMode forNumber(int i2) {
        if (i2 == 1) {
            return SPEED;
        }
        if (i2 == 2) {
            return CODE_SIZE;
        }
        if (i2 != 3) {
            return null;
        }
        return LITE_RUNTIME;
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.p;
    }

    @Override // defpackage.v35
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FileOptions$OptimizeMode valueOf(int i2) {
        return forNumber(i2);
    }
}
