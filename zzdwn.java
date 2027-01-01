package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdwn {
    private final zzdea zza;
    private final zzdfj zzb;
    private final zzdfw zzc;
    private final zzdgn zzd;
    private final zzdjg zze;
    private final zzdmh zzf;
    private final zzeaw zzg;
    private final zzftx zzh;
    private final zzelr zzi;
    private final zzcuo zzj;

    public zzdwn(zzdea zzdeaVar, zzdfj zzdfjVar, zzdfw zzdfwVar, zzdgn zzdgnVar, zzdjg zzdjgVar, zzdmh zzdmhVar, zzeaw zzeawVar, zzftx zzftxVar, zzelr zzelrVar, zzcuo zzcuoVar) {
        this.zza = zzdeaVar;
        this.zzb = zzdfjVar;
        this.zzc = zzdfwVar;
        this.zzd = zzdgnVar;
        this.zze = zzdjgVar;
        this.zzf = zzdmhVar;
        this.zzg = zzeawVar;
        this.zzh = zzftxVar;
        this.zzi = zzelrVar;
        this.zzj = zzcuoVar;
    }

    public final void zza(zzdwo zzdwoVar, zzcly zzclyVar) {
        zzdwl zzdwlVarZzb = zzdwoVar.zzb();
        final zzdfj zzdfjVar = this.zzb;
        Objects.requireNonNull(zzdfjVar);
        zzdwlVarZzb.zzn(this.zza, this.zzc, this.zzd, this.zze, new com.google.android.gms.ads.internal.overlay.zzad() { // from class: com.google.android.gms.internal.ads.zzdwm
            @Override // com.google.android.gms.ads.internal.overlay.zzad
            public final /* synthetic */ void zzl() {
                zzdfjVar.zzb();
            }
        }, this.zzf);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlU)).booleanValue() || zzclyVar == null || zzclyVar.zzP() == null) {
            return;
        }
        zzcnx zzcnxVarZzP = zzclyVar.zzP();
        zzcuo zzcuoVar = this.zzj;
        zzelr zzelrVar = this.zzi;
        zzcnxVarZzP.zzd(zzcuoVar, zzelrVar, this.zzh);
        zzcnxVarZzP.zze(zzcuoVar, zzelrVar, this.zzg);
    }
}
