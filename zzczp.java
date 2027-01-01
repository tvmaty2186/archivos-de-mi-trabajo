package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzczp implements zzipf {
    private final zzczo zza;

    private zzczp(zzczo zzczoVar) {
        this.zza = zzczoVar;
    }

    public static zzczp zzc(zzczo zzczoVar) {
        return new zzczp(zzczoVar);
    }

    public static zzflq zzd(zzczo zzczoVar) {
        zzflq zzflqVarZzb = zzczoVar.zzb();
        zzipn.zzb(zzflqVarZzb);
        return zzflqVarZzb;
    }

    public final zzflq zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
