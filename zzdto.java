package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdto implements zzipf {
    private final zzipo zza;

    private zzdto(zzdti zzdtiVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdto zza(zzdti zzdtiVar, zzipo zzipoVar) {
        return new zzdto(zzdtiVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzgzl.zzi(new zzdmb((zzdtg) this.zza.zzb(), zzcgv.zzh));
    }
}
