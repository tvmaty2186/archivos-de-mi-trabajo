package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdpl implements zzipf {
    private final zzdpi zza;

    private zzdpl(zzdpi zzdpiVar) {
        this.zza = zzdpiVar;
    }

    public static zzdpl zzc(zzdpi zzdpiVar) {
        return new zzdpl(zzdpiVar);
    }

    public static zzdro zzd(zzdpi zzdpiVar) {
        zzdro zzdroVarZza = zzdpiVar.zza();
        zzipn.zzb(zzdroVarZza);
        return zzdroVarZza;
    }

    public final zzdro zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
