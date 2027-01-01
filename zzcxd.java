package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcxd implements zzipf {
    private final zzcwx zza;
    private final zzipo zzb;

    private zzcxd(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzcwxVar;
        this.zzb = zzipoVar;
    }

    public static zzcxd zzc(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxd(zzcwxVar, zzipoVar);
    }

    public static zzcwq zzd(zzcwx zzcwxVar, Object obj) {
        return (zzcwt) obj;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcwq zzb() {
        return ((zzcwu) this.zzb).zzb();
    }
}
