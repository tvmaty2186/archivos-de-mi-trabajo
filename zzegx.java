package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzegx implements zzhed {
    final /* synthetic */ zzehd zza;

    public zzegx(zzehd zzehdVar) {
        Objects.requireNonNull(zzehdVar);
        this.zza = zzehdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfmb zzfmbVar = (zzfmb) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzda)).booleanValue()) {
            this.zza.zzf().zzdR(zzfmbVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }
}
