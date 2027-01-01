package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeev implements zzhed {
    final /* synthetic */ zzeez zza;

    public zzeev(zzeez zzeezVar) {
        Objects.requireNonNull(zzeezVar);
        this.zza = zzeezVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        ((zzedq) obj).zzf();
        this.zza.zzh().zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }
}
