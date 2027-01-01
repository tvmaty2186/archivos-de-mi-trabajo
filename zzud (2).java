package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzud implements zztt {
    public zzud(zzuc zzucVar) {
    }

    public static final int zza(int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        if (i4 == 0) {
            return zzhcr.zza(((((long) i6) * 500000) * ((long) i5)) / 1000000);
        }
        if (i4 == 1) {
            return zzhcr.zza((((long) zzb(i3)) * 50000000) / 1000000);
        }
        if (i3 == 5) {
            i8 = 500000;
        } else if (i3 == 8) {
            i8 = 1000000;
            i3 = 8;
        } else {
            i8 = 250000;
        }
        return zzhcr.zza((((long) i8) * ((long) (i7 != -1 ? zzhcj.zzb(i7, 8, RoundingMode.CEILING) : zzb(i3)))) / 1000000);
    }

    private static int zzb(int i2) {
        int iZzf = zzags.zzf(i2);
        zzgvz.zzh(iZzf != -2147483647);
        return iZzf;
    }
}
