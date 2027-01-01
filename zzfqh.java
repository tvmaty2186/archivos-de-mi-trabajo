package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfqh implements zzhed {
    final /* synthetic */ zzfqc zza;
    final /* synthetic */ zzfqm zzb;

    public zzfqh(zzfqm zzfqmVar, zzfqc zzfqcVar) {
        this.zza = zzfqcVar;
        Objects.requireNonNull(zzfqmVar);
        this.zzb = zzfqmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        this.zzb.zza.zzg().zzc(this.zza, th);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
        this.zzb.zza.zzg().zzd(this.zza);
    }
}
