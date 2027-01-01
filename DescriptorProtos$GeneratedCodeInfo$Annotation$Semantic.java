package androidx.datastore.preferences.protobuf;

import defpackage.nf2;
import defpackage.oya;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic implements v35 {
    NONE(0),
    SET(1),
    ALIAS(2);

    public static final int ALIAS_VALUE = 2;
    public static final int NONE_VALUE = 0;
    public static final int SET_VALUE = 1;
    private static final x35 internalValueMap = new oya(8);
    private final int value;

    DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic(int i2) {
        this.value = i2;
    }

    public static DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic forNumber(int i2) {
        if (i2 == 0) {
            return NONE;
        }
        if (i2 == 1) {
            return SET;
        }
        if (i2 != 2) {
            return null;
        }
        return ALIAS;
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.q;
    }

    @Override // defpackage.v35
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic valueOf(int i2) {
        return forNumber(i2);
    }
}
