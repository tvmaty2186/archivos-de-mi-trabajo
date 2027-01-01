package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcxj implements zzipf {
    private final zzcwx zza;
    private final zzipo zzb;

    private zzcxj(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzcwxVar;
        this.zzb = zzipoVar;
    }

    public static zzcxj zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxj(zzcwxVar, zzipoVar);
    }

    public static zzdmb zzc(zzcwx zzcwxVar, zzcyl zzcylVar) {
        return new zzdmb(zzcylVar, zzcgv.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (zzcyl) this.zzb.zzb());
    }
}
