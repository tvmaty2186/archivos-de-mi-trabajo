package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdof implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzdof(zzdno zzdnoVar, zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzdof zzc(zzdno zzdnoVar, zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdof(zzdnoVar, zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcfa zzb() {
        return new zzcfa(((zzcox) this.zza).zza(), ((zzddt) this.zzb).zza().zzg);
    }
}
