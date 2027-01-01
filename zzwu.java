package com.google.android.gms.internal.pal;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzwu {
    private static final zzadc zza = new zzwt();

    public static int zza(int i2) {
        if (i2 != 1) {
            return i2 - 2;
        }
        zg0.p("Can't get the number of an unknown enum value.");
        return 0;
    }

    public static int zzb(int i2) {
        if (i2 == 0) {
            return 2;
        }
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 2) {
            return 4;
        }
        if (i2 != 3) {
            return i2 != 4 ? 0 : 6;
        }
        return 5;
    }
}
