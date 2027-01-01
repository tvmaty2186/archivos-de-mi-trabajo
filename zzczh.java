package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzczh implements zzhed {
    final /* synthetic */ zzhed zza;
    final /* synthetic */ zzczn zzb;

    public zzczh(zzczn zzcznVar, zzhed zzhedVar) {
        this.zza = zzhedVar;
        Objects.requireNonNull(zzcznVar);
        this.zzb = zzcznVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        this.zza.zza(th);
        this.zzb.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzb.zze(((zzczg) obj).zza, this.zza);
    }
}
