package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzanv {
    private zzaia zzb;
    private zzagr zzc;
    private zzanr zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private final zzanp zza = new zzanp();
    private zzant zzj = new zzant();

    public void zza(boolean z) {
        int i2;
        if (z) {
            this.zzj = new zzant();
            this.zzf = 0L;
            i2 = 0;
        } else {
            i2 = 1;
        }
        this.zzh = i2;
        this.zze = -1L;
        this.zzg = 0L;
    }

    public abstract long zzb(zzey zzeyVar);

    public abstract boolean zzc(zzey zzeyVar, long j, zzant zzantVar) throws IOException;

    public final void zze(zzagr zzagrVar, zzaia zzaiaVar) {
        this.zzc = zzagrVar;
        this.zzb = zzaiaVar;
        zza(true);
    }

    public final void zzf(long j, long j2) {
        this.zza.zza();
        if (j == 0) {
            zza(!this.zzl);
            return;
        }
        if (this.zzh != 0) {
            long jZzi = zzi(j2);
            this.zze = jZzi;
            zzanr zzanrVar = this.zzd;
            String str = zzfq.zza;
            zzanrVar.zzb(jZzi);
            this.zzh = 2;
        }
    }

    public final int zzg(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        this.zzb.getClass();
        String str = zzfq.zza;
        int i2 = this.zzh;
        if (i2 != 0) {
            if (i2 == 1) {
                zzagpVar.zzf((int) this.zzf);
                this.zzh = 2;
                return 0;
            }
            if (i2 != 2) {
                return -1;
            }
            long jZza = this.zzd.zza(zzagpVar);
            if (jZza >= 0) {
                zzahoVar.zza = jZza;
                return 1;
            }
            if (jZza < -1) {
                zzj(-(jZza + 2));
            }
            if (!this.zzl) {
                zzahr zzahrVarZzc = this.zzd.zzc();
                zzahrVarZzc.getClass();
                this.zzc.zzx(zzahrVarZzc);
                this.zzb.zzU(zzahrVarZzc.zza());
                this.zzl = true;
            }
            if (this.zzk <= 0 && !this.zza.zzb(zzagpVar)) {
                this.zzh = 3;
                return -1;
            }
            this.zzk = 0L;
            zzey zzeyVarZzd = this.zza.zzd();
            long jZzb = zzb(zzeyVarZzd);
            if (jZzb >= 0) {
                long j = this.zzg;
                if (j + jZzb >= this.zze) {
                    long jZzh = zzh(j);
                    this.zzb.zzc(zzeyVarZzd, zzeyVarZzd.zze());
                    this.zzb.zze(jZzh, 1, zzeyVarZzd.zze(), 0, null);
                    this.zze = -1L;
                }
            }
            this.zzg += jZzb;
            return 0;
        }
        while (true) {
            zzanp zzanpVar = this.zza;
            if (!zzanpVar.zzb(zzagpVar)) {
                this.zzh = 3;
                return -1;
            }
            long jZzn = zzagpVar.zzn();
            long j2 = this.zzf;
            this.zzk = jZzn - j2;
            if (!zzc(zzanpVar.zzd(), j2, this.zzj)) {
                zzv zzvVar = this.zzj.zza;
                this.zzi = zzvVar.zzK;
                if (!this.zzm) {
                    this.zzb.zzD(zzvVar);
                    this.zzm = true;
                }
                zzanr zzanrVar = this.zzj.zzb;
                if (zzanrVar != null) {
                    this.zzd = zzanrVar;
                } else if (zzagpVar.zzo() == -1) {
                    this.zzd = new zzanu(null);
                } else {
                    zzanq zzanqVarZzc = zzanpVar.zzc();
                    this.zzd = new zzank(this, this.zzf, zzagpVar.zzo(), zzanqVarZzc.zzd + zzanqVarZzc.zze, zzanqVarZzc.zzb, (zzanqVarZzc.zza & 4) != 0);
                }
                this.zzh = 2;
                zzanpVar.zze();
                return 0;
            }
            this.zzf = zzagpVar.zzn();
        }
    }

    public final long zzh(long j) {
        return (j * 1000000) / ((long) this.zzi);
    }

    public final long zzi(long j) {
        return (((long) this.zzi) * j) / 1000000;
    }

    public void zzj(long j) {
        this.zzg = j;
    }
}
