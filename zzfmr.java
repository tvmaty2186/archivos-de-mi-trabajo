package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfmr implements zzhed {
    final /* synthetic */ zzcly zza;
    final /* synthetic */ zzcuo zzb;
    final /* synthetic */ zzftx zzc;
    final /* synthetic */ zzelr zzd;

    public zzfmr(zzcly zzclyVar, zzcuo zzcuoVar, zzftx zzftxVar, zzelr zzelrVar) {
        this.zza = zzclyVar;
        this.zzb = zzcuoVar;
        this.zzc = zzftxVar;
        this.zzd = zzelrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcuo zzcuoVar;
        String str = (String) obj;
        zzcly zzclyVar = this.zza;
        zzflq zzflqVarZzC = zzclyVar.zzC();
        if (zzflqVarZzC != null && !zzflqVarZzC.zzai) {
            com.google.android.gms.ads.internal.util.client.zzv zzvVar = zzflqVarZzC.zzax;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlO)).booleanValue() && (zzcuoVar = this.zzb) != null && zzcuo.zzc(str)) {
                zzcuoVar.zza(str, this.zzc, com.google.android.gms.ads.internal.client.zzay.zzh(), zzvVar);
                return;
            } else {
                this.zzc.zzb(str, zzvVar, null, null);
                return;
            }
        }
        zzflt zzfltVarZzaC = zzclyVar.zzaC();
        if (zzfltVarZzaC == null) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingClickGmsgHandler");
            return;
        }
        long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
        boolean zZzt = com.google.android.gms.ads.internal.zzt.zzh().zzt(zzclyVar.getContext());
        boolean z = false;
        boolean z2 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhw)).booleanValue() && zzflqVarZzC != null && zzflqVarZzC.zzS;
        if (zzflqVarZzC != null && zzflqVarZzC.zzad != null) {
            z = true;
        }
        this.zzd.zze(new zzelt(jCurrentTimeMillis, zzfltVarZzaC.zzb, str, (zZzt || z2 || z) ? 2 : 1));
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }
}
