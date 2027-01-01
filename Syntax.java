package androidx.datastore.preferences.protobuf;

import defpackage.h36;
import defpackage.nf2;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum Syntax implements v35 {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    SYNTAX_EDITIONS(2),
    UNRECOGNIZED(-1);

    public static final int SYNTAX_EDITIONS_VALUE = 2;
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private static final x35 internalValueMap = new h36(17);
    private final int value;

    Syntax(int i2) {
        this.value = i2;
    }

    public static Syntax forNumber(int i2) {
        if (i2 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i2 == 1) {
            return SYNTAX_PROTO3;
        }
        if (i2 != 2) {
            return null;
        }
        return SYNTAX_EDITIONS;
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.w;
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
    public static Syntax valueOf(int i2) {
        return forNumber(i2);
    }
}
