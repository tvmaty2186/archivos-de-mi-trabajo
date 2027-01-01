package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcit implements Runnable {
    private final zzcif zza;
    private boolean zzb = false;

    public zzcit(zzcif zzcifVar) {
        this.zza = zzcifVar;
    }

    private final void zzc() {
        zzgdf zzgdfVar = com.google.android.gms.ads.internal.util.zzs.zza;
        zzgdfVar.removeCallbacks(this);
        zzgdfVar.postDelayed(this, 250L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb) {
            return;
        }
        this.zza.zzF();
        zzc();
    }

    public final void zza() {
        this.zzb = true;
        this.zza.zzF();
    }

    public final void zzb() {
        this.zzb = false;
        zzc();
    }
}
