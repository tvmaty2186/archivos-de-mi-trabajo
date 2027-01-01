package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfjk implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;

    private zzfjk(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
    }

    public static zzfjk zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        return new zzfjk(zzipoVar, zzipoVar2, zzipoVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfjh zzb() {
        Context context = (Context) this.zza.zzb();
        zzfnu zzfnuVar = (zzfnu) this.zzb.zzb();
        zzfom zzfomVar = (zzfom) this.zzc.zzb();
        zzcgc zzcgcVarZzi = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhz)).booleanValue() ? com.google.android.gms.ads.internal.zzt.zzh().zzp().zzi() : com.google.android.gms.ads.internal.zzt.zzh().zzp().zzj();
        boolean z = false;
        if (zzcgcVarZzi != null && zzcgcVarZzi.zzi()) {
            z = true;
        }
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhB)).intValue() > 0) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhy)).booleanValue() || z) {
                zzfol zzfolVarZza = zzfomVar.zza(zzfoc.Rewarded, context, zzfnuVar, new zzfik(new zzfij()));
                zzfiy zzfiyVar = new zzfiy(new zzfix());
                zzfny zzfnyVar = zzfolVarZza.zza;
                zzher zzherVar = zzcgv.zza;
                return new zzfio(zzfiyVar, new zzfiu(zzfnyVar, zzherVar), zzfolVarZza.zzb, zzfnyVar.zze().zzf, zzherVar);
            }
        }
        return new zzfix();
    }
}
