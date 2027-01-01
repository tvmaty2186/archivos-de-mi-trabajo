package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzesz implements com.google.android.gms.ads.internal.zzg {
    final /* synthetic */ zzdnl zza;

    public zzesz(zzeta zzetaVar, zzdnl zzdnlVar) {
        this.zza = zzdnlVar;
        Objects.requireNonNull(zzetaVar);
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
        this.zza.zzc().onAdClicked();
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
        zzdnl zzdnlVar = this.zza;
        zzdnlVar.zzd().zza();
        zzdnlVar.zze().zza();
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zza(View view) {
    }
}
