package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzalb {
    private final zzey zza = new zzey(8);
    private int zzb;

    private final long zzb(zzagp zzagpVar) throws IOException {
        int i2;
        zzey zzeyVar = this.zza;
        int i3 = 0;
        zzagpVar.zzi(zzeyVar.zzi(), 0, 1);
        int i4 = zzeyVar.zzi()[0] & 255;
        if (i4 == 0) {
            return Long.MIN_VALUE;
        }
        int i5 = 128;
        int i6 = 0;
        while (true) {
            i2 = i6 + 1;
            if ((i4 & i5) != 0) {
                break;
            }
            i5 >>= 1;
            i6 = i2;
        }
        int i7 = i4 & (~i5);
        zzagpVar.zzi(zzeyVar.zzi(), 1, i6);
        while (i3 < i6) {
            i3++;
            i7 = (zzeyVar.zzi()[i3] & 255) + (i7 << 8);
        }
        this.zzb += i2;
        return i7;
    }

    public final boolean zza(zzagp zzagpVar) throws IOException {
        long jZzo = zzagpVar.zzo();
        long j = 1024;
        if (jZzo != -1 && jZzo <= 1024) {
            j = jZzo;
        }
        zzey zzeyVar = this.zza;
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        this.zzb = 4;
        for (long jZzz = zzeyVar.zzz(); jZzz != 440786851; jZzz = ((jZzz << 8) & (-256)) | ((long) (zzeyVar.zzi()[0] & 255))) {
            int i2 = (int) j;
            int i3 = this.zzb + 1;
            this.zzb = i3;
            if (i3 == i2) {
                return false;
            }
            zzagpVar.zzi(zzeyVar.zzi(), 0, 1);
        }
        long jZzb = zzb(zzagpVar);
        long j2 = this.zzb;
        if (jZzb != Long.MIN_VALUE) {
            long j3 = j2 + jZzb;
            if (jZzo == -1 || j3 < jZzo) {
                while (true) {
                    long j4 = this.zzb;
                    if (j4 < j3) {
                        if (zzb(zzagpVar) == Long.MIN_VALUE) {
                            return false;
                        }
                        long jZzb2 = zzb(zzagpVar);
                        if (jZzb2 < 0) {
                            return false;
                        }
                        if (jZzb2 != 0) {
                            int i4 = (int) jZzb2;
                            zzagpVar.zzk(i4);
                            this.zzb += i4;
                        }
                    } else if (j4 == j3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
