package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfrp implements zzhed {
    final /* synthetic */ zzfrt zza;
    final /* synthetic */ zzfrj zzb;
    final /* synthetic */ boolean zzc;

    public zzfrp(zzfrt zzfrtVar, zzfrj zzfrjVar, boolean z) {
        this.zza = zzfrtVar;
        this.zzb = zzfrjVar;
        this.zzc = z;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrj zzfrjVar = this.zzb;
        if (zzfrjVar.zzb()) {
            zzfrt zzfrtVar = this.zza;
            zzfrjVar.zzj(th);
            zzfrjVar.zzd(false);
            zzfrtVar.zza(zzfrjVar);
            if (this.zzc) {
                zzfrtVar.zzh();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
        zzfrj zzfrjVar = this.zzb;
        zzfrjVar.zzd(true);
        zzfrt zzfrtVar = this.zza;
        zzfrtVar.zza(zzfrjVar);
        if (this.zzc) {
            zzfrtVar.zzh();
        }
    }
}
