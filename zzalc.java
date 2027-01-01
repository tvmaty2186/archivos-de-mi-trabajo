package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzalc {
    private static final long[] zza = {128, 64, 32, 16, 8, 4, 2, 1};
    private final byte[] zzb = new byte[8];
    private int zzc;
    private int zzd;

    public static int zzd(int i2) {
        int i3 = 0;
        while (i3 < 8) {
            int i4 = i3 + 1;
            if ((zza[i3] & ((long) i2)) != 0) {
                return i4;
            }
            i3 = i4;
        }
        return -1;
    }

    public static long zze(byte[] bArr, int i2, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~zza[i2 - 1];
        }
        for (int i3 = 1; i3 < i2; i3++) {
            j = (j << 8) | (((long) bArr[i3]) & 255);
        }
        return j;
    }

    public final void zza() {
        this.zzc = 0;
        this.zzd = 0;
    }

    public final long zzb(zzagp zzagpVar, boolean z, boolean z2, int i2) throws IOException {
        if (this.zzc == 0) {
            byte[] bArr = this.zzb;
            if (!zzagpVar.zzb(bArr, 0, 1, z)) {
                return -1L;
            }
            int iZzd = zzd(bArr[0] & 255);
            this.zzd = iZzd;
            if (iZzd == -1) {
                j2b.h("No valid varint length mask found");
                return 0L;
            }
            this.zzc = 1;
        }
        int i3 = this.zzd;
        if (i3 > i2) {
            this.zzc = 0;
            return -2L;
        }
        if (i3 != 1) {
            zzagpVar.zzc(this.zzb, 1, i3 - 1);
        }
        this.zzc = 0;
        return zze(this.zzb, this.zzd, z2);
    }

    public final int zzc() {
        return this.zzd;
    }
}
