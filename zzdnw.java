package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdnw implements zzipf {
    private final zzipo zza;

    private zzdnw(zzdno zzdnoVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdnw zza(zzdno zzdnoVar, zzipo zzipoVar) {
        return new zzdnw(zzdnoVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdmb((zzdnh) this.zza.zzb(), zzcgv.zzf);
    }
}
