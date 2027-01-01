package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzlk implements zzmo {
    private final Object zza;
    private zzbf zzb;

    public zzlk(Object obj, zzxo zzxoVar) {
        this.zza = obj;
        this.zzb = zzxoVar.zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzmo
    public final Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzmo
    public final zzbf zzb() {
        return this.zzb;
    }

    public final void zzc(zzbf zzbfVar) {
        this.zzb = zzbfVar;
    }
}
