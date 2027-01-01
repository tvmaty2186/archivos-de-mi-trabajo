package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzjp implements zzmj {
    private final zznt zza;
    private final zzjo zzb;

    @Nullable
    private zzni zzc;

    @Nullable
    private zzmj zzd;
    private boolean zze = true;
    private boolean zzf;

    public zzjp(zzjo zzjoVar, zzdp zzdpVar) {
        this.zzb = zzjoVar;
        this.zza = new zznt(zzdpVar);
    }

    public final void zza() {
        this.zzf = true;
        this.zza.zza();
    }

    public final void zzb() {
        this.zzf = false;
        this.zza.zzb();
    }

    public final void zzc(long j) {
        this.zza.zzc(j);
    }

    public final void zzd(zzni zzniVar) throws zzjr {
        zzmj zzmjVar;
        zzmj zzmjVarZzd = zzniVar.zzd();
        if (zzmjVarZzd == null || zzmjVarZzd == (zzmjVar = this.zzd)) {
            return;
        }
        if (zzmjVar != null) {
            throw zzjr.zzc(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.zzd = zzmjVarZzd;
        this.zzc = zzniVar;
        zzmjVarZzd.zzi(this.zza.zzj());
    }

    public final void zze(zzni zzniVar) {
        if (zzniVar == this.zzc) {
            this.zzd = null;
            this.zzc = null;
            this.zze = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    public final long zzf(boolean z) {
        zznt zzntVar;
        zzav zzavVarZzj;
        zzni zzniVar = this.zzc;
        if (zzniVar == null || zzniVar.zzac() || ((z && this.zzc.zze() != 2) || (!this.zzc.zzab() && (z || this.zzc.zzcX())))) {
            this.zze = true;
            if (this.zzf) {
                this.zza.zza();
            }
        } else {
            zzmj zzmjVar = this.zzd;
            zzmjVar.getClass();
            long jZzg = zzmjVar.zzg();
            if (this.zze) {
                zznt zzntVar2 = this.zza;
                if (jZzg < zzntVar2.zzg()) {
                    zzntVar2.zzb();
                } else {
                    this.zze = false;
                    if (this.zzf) {
                        zzntVar2.zza();
                    }
                    zzntVar = this.zza;
                    zzntVar.zzc(jZzg);
                    zzavVarZzj = zzmjVar.zzj();
                    if (!zzavVarZzj.equals(zzntVar.zzj())) {
                        zzntVar.zzi(zzavVarZzj);
                        this.zzb.zzc(zzavVarZzj);
                    }
                }
            } else {
                zzntVar = this.zza;
                zzntVar.zzc(jZzg);
                zzavVarZzj = zzmjVar.zzj();
                if (!zzavVarZzj.equals(zzntVar.zzj())) {
                    zzntVar.zzi(zzavVarZzj);
                    this.zzb.zzc(zzavVarZzj);
                }
            }
        }
        return zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final long zzg() {
        if (this.zze) {
            return this.zza.zzg();
        }
        zzmj zzmjVar = this.zzd;
        zzmjVar.getClass();
        return zzmjVar.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final boolean zzh() {
        if (this.zze) {
            return false;
        }
        zzmj zzmjVar = this.zzd;
        zzmjVar.getClass();
        return zzmjVar.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzi(zzav zzavVar) {
        zzmj zzmjVar = this.zzd;
        if (zzmjVar != null) {
            zzmjVar.zzi(zzavVar);
            zzavVar = this.zzd.zzj();
        }
        this.zza.zzi(zzavVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final zzav zzj() {
        zzmj zzmjVar = this.zzd;
        return zzmjVar != null ? zzmjVar.zzj() : this.zza.zzj();
    }
}
