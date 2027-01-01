package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcxe implements zzipf {
    private final zzipo zza;

    private zzcxe(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcxe zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxe(zzcwxVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdmb(((zzcxt) this.zza).zzb(), zzcgv.zza);
    }
}
