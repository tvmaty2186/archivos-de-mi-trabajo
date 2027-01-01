package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdwd {
    private final zzdea zza;
    private final zzdfj zzb;
    private final zzdfw zzc;
    private final zzdgn zzd;
    private final zzdjg zze;
    private final zzflq zzf;
    private final zzflt zzg;
    private final zzcuo zzh;

    public zzdwd(zzdea zzdeaVar, zzdfj zzdfjVar, zzdfw zzdfwVar, zzdgn zzdgnVar, zzdjg zzdjgVar, zzflq zzflqVar, zzflt zzfltVar, zzcuo zzcuoVar) {
        this.zza = zzdeaVar;
        this.zzb = zzdfjVar;
        this.zzc = zzdfwVar;
        this.zzd = zzdgnVar;
        this.zze = zzdjgVar;
        this.zzf = zzflqVar;
        this.zzg = zzfltVar;
        this.zzh = zzcuoVar;
    }

    public final void zza(zzdwi zzdwiVar) {
        final zzdfj zzdfjVar = this.zzb;
        zzdvw zzdvwVarZzk = zzdwiVar.zzk();
        Objects.requireNonNull(zzdfjVar);
        zzdvwVarZzk.zzm(this.zza, this.zzc, this.zzd, this.zze, new com.google.android.gms.ads.internal.overlay.zzad() { // from class: com.google.android.gms.internal.ads.zzdwc
            @Override // com.google.android.gms.ads.internal.overlay.zzad
            public final /* synthetic */ void zzl() {
                zzdfjVar.zzb();
            }
        });
        zzdwiVar.zzg(this.zzf, this.zzg, this.zzh);
    }
}
