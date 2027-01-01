package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgsv implements zzhed {
    final /* synthetic */ zzgsu zza;

    public zzgsv(zzgsw zzgswVar, zzgsu zzgsuVar) {
        this.zza = zzgsuVar;
        Objects.requireNonNull(zzgswVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzgsu zzgsuVar = this.zza;
        zzgsuVar.zzb(th);
        zzgsuVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
        this.zza.zzc();
    }
}
