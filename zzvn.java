package com.google.android.gms.internal.pal;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public enum zzvn implements zzadb {
    UNKNOWN_KEYMATERIAL(0),
    SYMMETRIC(1),
    ASYMMETRIC_PRIVATE(2),
    ASYMMETRIC_PUBLIC(3),
    REMOTE(4),
    UNRECOGNIZED(-1);

    private static final zzadc zzg = new zzadc() { // from class: com.google.android.gms.internal.pal.zzvm
    };
    private final int zzi;

    zzvn(int i2) {
        this.zzi = i2;
    }

    public static zzvn zzb(int i2) {
        if (i2 == 0) {
            return UNKNOWN_KEYMATERIAL;
        }
        if (i2 == 1) {
            return SYMMETRIC;
        }
        if (i2 == 2) {
            return ASYMMETRIC_PRIVATE;
        }
        if (i2 == 3) {
            return ASYMMETRIC_PUBLIC;
        }
        if (i2 != 4) {
            return null;
        }
        return REMOTE;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzi;
        }
        zg0.p("Can't get the number of an unknown enum value.");
        return 0;
    }
}
