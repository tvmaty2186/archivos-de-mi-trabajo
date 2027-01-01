package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaim {
    private final zzail zza;
    private final zzaia zzb;
    private final int zzc;
    private final int zzd;
    private final long zze;
    private final boolean zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long[] zzn;
    private int[] zzo;

    public zzaim(int i2, zzail zzailVar, zzaia zzaiaVar, boolean z) {
        this.zza = zzailVar;
        this.zzf = z;
        int iZzc = zzailVar.zzc();
        boolean z2 = true;
        if (iZzc != 1) {
            if (iZzc == 2) {
                iZzc = 2;
            } else {
                z2 = false;
            }
        }
        zzgvz.zza(z2);
        int i3 = (((i2 % 10) + 48) << 8) | ((i2 / 10) + 48);
        this.zzc = (iZzc == 2 ? 1667497984 : 1651965952) | i3;
        this.zze = zzailVar.zzd();
        this.zzb = zzaiaVar;
        this.zzd = iZzc == 2 ? i3 | 1650720768 : -1;
        this.zzm = -1L;
        this.zzn = new long[512];
        this.zzo = new int[512];
        this.zzg = zzailVar.zzd;
    }

    private final long zzh(int i2) {
        return (this.zze * ((long) i2)) / ((long) this.zzg);
    }

    private final zzahs zzi(int i2) {
        return new zzahs(((long) this.zzo[i2]) * zzh(1), this.zzn[i2]);
    }

    public final void zza(long j, boolean z) {
        if (this.zzm == -1) {
            this.zzm = j;
        }
        if (z || this.zzf) {
            if (this.zzl == this.zzo.length) {
                long[] jArr = this.zzn;
                this.zzn = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.zzo;
                this.zzo = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.zzn;
            int i2 = this.zzl;
            jArr2[i2] = j;
            this.zzo[i2] = this.zzk;
            this.zzl = i2 + 1;
        }
        this.zzk++;
    }

    public final void zzb() {
        int i2;
        this.zzn = Arrays.copyOf(this.zzn, this.zzl);
        this.zzo = Arrays.copyOf(this.zzo, this.zzl);
        if (!this.zzf || this.zza.zzf == 0 || (i2 = this.zzl) <= 0) {
            return;
        }
        this.zzg = i2;
    }

    public final boolean zzc(int i2) {
        return this.zzc == i2 || this.zzd == i2;
    }

    public final void zzd(int i2) {
        this.zzh = i2;
        this.zzi = i2;
    }

    public final boolean zze(zzagp zzagpVar) throws IOException {
        int i2 = this.zzi;
        zzaia zzaiaVar = this.zzb;
        int iZza = i2 - zzaiaVar.zza(zzagpVar, i2, false);
        this.zzi = iZza;
        boolean z = iZza == 0;
        if (z) {
            if (this.zzh > 0) {
                zzaiaVar.zze(zzh(this.zzj), (this.zzf || Arrays.binarySearch(this.zzo, this.zzj) >= 0) ? 1 : 0, this.zzh, 0, null);
            }
            this.zzj++;
        }
        return z;
    }

    public final void zzf(long j) {
        if (this.zzl == 0) {
            this.zzj = 0;
        } else {
            this.zzj = this.zzo[zzfq.zzo(this.zzn, j, true, true)];
        }
    }

    public final zzahp zzg(long j) {
        if (this.zzl == 0) {
            zzahs zzahsVar = new zzahs(0L, this.zzm);
            return new zzahp(zzahsVar, zzahsVar);
        }
        int iZzh = (int) (j / zzh(1));
        int iZzn = zzfq.zzn(this.zzo, iZzh, true, true);
        if (this.zzo[iZzn] == iZzh) {
            zzahs zzahsVarZzi = zzi(iZzn);
            return new zzahp(zzahsVarZzi, zzahsVarZzi);
        }
        zzahs zzahsVarZzi2 = zzi(iZzn);
        int i2 = iZzn + 1;
        return i2 < this.zzn.length ? new zzahp(zzahsVarZzi2, zzi(i2)) : new zzahp(zzahsVarZzi2, zzahsVarZzi2);
    }
}
