package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcxf implements zzipf {
    private final zzipo zza;

    private zzcxf(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcxf zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxf(zzcwxVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgzl zzgzlVarZzi = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzox)).booleanValue() ? zzgzl.zzi(new zzdmb(((zzcyj) this.zza).zzb(), zzcgv.zza)) : zzgzl.zzh();
        zzipn.zzb(zzgzlVarZzi);
        return zzgzlVarZzi;
    }
}
