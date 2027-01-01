package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdtv implements zzhed {
    final /* synthetic */ zzeaf zza;
    final /* synthetic */ zzdty zzb;

    public zzdtv(zzdty zzdtyVar, zzeaf zzeafVar) {
        this.zza = zzeafVar;
        Objects.requireNonNull(zzdtyVar);
        this.zzb = zzdtyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
        this.zzb.zzd().zzf(this.zza.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }
}
