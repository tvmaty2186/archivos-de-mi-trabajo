package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzesp implements com.google.android.gms.ads.internal.zzg {
    final /* synthetic */ zzcha zza;
    final /* synthetic */ zzfmb zzb;
    final /* synthetic */ zzflq zzc;
    final /* synthetic */ zzesw zzd;
    final /* synthetic */ zzesr zze;

    public zzesp(zzesr zzesrVar, zzcha zzchaVar, zzfmb zzfmbVar, zzflq zzflqVar, zzesw zzeswVar) {
        this.zza = zzchaVar;
        this.zzb = zzfmbVar;
        this.zzc = zzflqVar;
        this.zzd = zzeswVar;
        Objects.requireNonNull(zzesrVar);
        this.zze = zzesrVar;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zza(View view) {
        zzesw zzeswVar = this.zzd;
        this.zza.zzc(this.zze.zzd().zza(this.zzb, this.zzc, view, zzeswVar));
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
    }
}
