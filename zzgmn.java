package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgmn implements zzipf {
    private final zzipo zza;

    private zzgmn(zzgmm zzgmmVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzgmn zza(zzgmm zzgmmVar, zzipo zzipoVar) {
        return new zzgmn(zzgmmVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgim zzgimVarZza = ((zzgms) this.zza.zzb()).zza().zza();
        zzipn.zzb(zzgimVarZza);
        return zzgimVarZza;
    }
}
