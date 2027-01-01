package androidx.datastore.preferences.protobuf;

import defpackage.nf2;
import defpackage.q57;
import defpackage.v35;
import defpackage.x35;
import defpackage.z35;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorProtos$Edition implements v35 {
    EDITION_UNKNOWN(0),
    EDITION_LEGACY(EDITION_LEGACY_VALUE),
    EDITION_PROTO2(EDITION_PROTO2_VALUE),
    EDITION_PROTO3(999),
    EDITION_2023(1000),
    EDITION_2024(1001),
    EDITION_1_TEST_ONLY(1),
    EDITION_2_TEST_ONLY(2),
    EDITION_99997_TEST_ONLY(EDITION_99997_TEST_ONLY_VALUE),
    EDITION_99998_TEST_ONLY(EDITION_99998_TEST_ONLY_VALUE),
    EDITION_99999_TEST_ONLY(EDITION_99999_TEST_ONLY_VALUE),
    EDITION_MAX(Integer.MAX_VALUE);

    public static final int EDITION_1_TEST_ONLY_VALUE = 1;
    public static final int EDITION_2023_VALUE = 1000;
    public static final int EDITION_2024_VALUE = 1001;
    public static final int EDITION_2_TEST_ONLY_VALUE = 2;
    public static final int EDITION_99997_TEST_ONLY_VALUE = 99997;
    public static final int EDITION_99998_TEST_ONLY_VALUE = 99998;
    public static final int EDITION_99999_TEST_ONLY_VALUE = 99999;
    public static final int EDITION_LEGACY_VALUE = 900;
    public static final int EDITION_MAX_VALUE = Integer.MAX_VALUE;
    public static final int EDITION_PROTO2_VALUE = 998;
    public static final int EDITION_PROTO3_VALUE = 999;
    public static final int EDITION_UNKNOWN_VALUE = 0;
    private static final x35 internalValueMap = new q57(7);
    private final int value;

    DescriptorProtos$Edition(int i2) {
        this.value = i2;
    }

    public static DescriptorProtos$Edition forNumber(int i2) {
        if (i2 == 0) {
            return EDITION_UNKNOWN;
        }
        if (i2 == 1) {
            return EDITION_1_TEST_ONLY;
        }
        if (i2 == 2) {
            return EDITION_2_TEST_ONLY;
        }
        if (i2 == 900) {
            return EDITION_LEGACY;
        }
        if (i2 == Integer.MAX_VALUE) {
            return EDITION_MAX;
        }
        switch (i2) {
            case EDITION_PROTO2_VALUE:
                return EDITION_PROTO2;
            case 999:
                return EDITION_PROTO3;
            case 1000:
                return EDITION_2023;
            case 1001:
                return EDITION_2024;
            default:
                switch (i2) {
                    case EDITION_99997_TEST_ONLY_VALUE:
                        return EDITION_99997_TEST_ONLY;
                    case EDITION_99998_TEST_ONLY_VALUE:
                        return EDITION_99998_TEST_ONLY;
                    case EDITION_99999_TEST_ONLY_VALUE:
                        return EDITION_99999_TEST_ONLY;
                    default:
                        return null;
                }
        }
    }

    public static x35 internalGetValueMap() {
        return internalValueMap;
    }

    public static z35 internalGetVerifier() {
        return nf2.b;
    }

    @Override // defpackage.v35
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$Edition valueOf(int i2) {
        return forNumber(i2);
    }
}
