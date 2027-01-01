package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzesl implements com.google.android.gms.ads.internal.zzg {
    final AtomicBoolean zza = new AtomicBoolean(false);
    private final zzdea zzb;
    private final zzdeu zzc;
    private final zzdml zzd;
    private final zzdmd zze;
    private final zzcvl zzf;

    public zzesl(zzdea zzdeaVar, zzdeu zzdeuVar, zzdml zzdmlVar, zzdmd zzdmdVar, zzcvl zzcvlVar) {
        this.zzb = zzdeaVar;
        this.zzc = zzdeuVar;
        this.zzd = zzdmlVar;
        this.zze = zzdmdVar;
        this.zzf = zzcvlVar;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final synchronized void zza(View view) {
        if (this.zza.compareAndSet(false, true)) {
            this.zzf.zzds();
            this.zze.zza(view);
        }
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
        if (this.zza.get()) {
            this.zzb.onAdClicked();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
        if (this.zza.get()) {
            this.zzc.zza();
            this.zzd.zza();
        }
    }
}
