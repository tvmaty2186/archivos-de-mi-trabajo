package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdvy implements zzhed {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbqs zzb;

    public zzdvy(zzdwi zzdwiVar, String str, zzbqs zzbqsVar) {
        this.zza = str;
        this.zzb = zzbqsVar;
        Objects.requireNonNull(zzdwiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        ((zzcly) obj).zzab(this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }
}
