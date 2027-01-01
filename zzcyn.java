package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcyn implements zzdfq, zzbfr, zzdje {
    private final zzflq zza;
    private final zzdeu zzb;
    private final zzdfz zzc;
    private final zzdgv zzf;
    private final AtomicBoolean zzd = new AtomicBoolean();
    private final AtomicBoolean zze = new AtomicBoolean();
    private final AtomicBoolean zzg = new AtomicBoolean();

    public zzcyn(zzflq zzflqVar, zzdeu zzdeuVar, zzdfz zzdfzVar, zzdgv zzdgvVar) {
        this.zza = zzflqVar;
        this.zzb = zzdeuVar;
        this.zzc = zzdfzVar;
        this.zzf = zzdgvVar;
    }

    private final void zzd() {
        if (this.zzd.compareAndSet(false, true)) {
            this.zzb.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdI() {
        if (this.zza.zze == 4) {
            zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final void zzdk(zzbfq zzbfqVar) {
        int i2 = this.zza.zze;
        if (i2 == 1) {
            if (zzbfqVar.zzj) {
                zzd();
            }
        } else if (i2 == 4 && zzbfqVar.zzj && this.zzg.compareAndSet(false, true)) {
            this.zzf.zza();
        }
        if (zzbfqVar.zzj && this.zze.compareAndSet(false, true)) {
            this.zzc.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final synchronized void zzg() {
        int i2 = this.zza.zze;
        if (i2 == 1 || i2 == 4 || i2 == 3) {
            return;
        }
        zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdJ() {
    }
}
