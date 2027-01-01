package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzddt implements zzipf {
    private final zzddm zza;

    private zzddt(zzddm zzddmVar) {
        this.zza = zzddmVar;
    }

    public static zzddt zzc(zzddm zzddmVar) {
        return new zzddt(zzddmVar);
    }

    public static zzfmj zzd(zzddm zzddmVar) {
        zzfmj zzfmjVarZzb = zzddmVar.zzb();
        zzipn.zzb(zzfmjVarZzb);
        return zzfmjVarZzb;
    }

    public final zzfmj zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
