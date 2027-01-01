package com.google.ads.interactivemedia.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzau implements Runnable {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzav zzb;

    public zzau(zzav zzavVar, Runnable runnable) {
        this.zzb = zzavVar;
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NonceManager nonceManager = ((zzar) this.zza).zza;
        nonceManager.zzg.zza(7, nonceManager.zzk);
        zzav zzavVar = this.zzb;
        zzavVar.zza.postDelayed(this, zzavVar.zzb.zzd());
    }
}
