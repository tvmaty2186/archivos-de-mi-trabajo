package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfrq implements zzhed {
    final /* synthetic */ zzfrt zza;
    final /* synthetic */ zzfrj zzb;

    public zzfrq(zzfrt zzfrtVar, zzfrj zzfrjVar) {
        this.zza = zzfrtVar;
        this.zzb = zzfrjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrj zzfrjVar = this.zzb;
        zzfrjVar.zzj(th);
        zzfrjVar.zzd(false);
        this.zza.zza(zzfrjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
    }
}
