package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdwk implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;
    private final zzipo zzg;
    private final zzipo zzh;
    private final zzipo zzi;
    private final zzipo zzj;
    private final zzipo zzk;

    private zzdwk(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10, zzipo zzipoVar11, zzipo zzipoVar12) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
        this.zzf = zzipoVar7;
        this.zzg = zzipoVar8;
        this.zzh = zzipoVar9;
        this.zzi = zzipoVar10;
        this.zzj = zzipoVar11;
        this.zzk = zzipoVar12;
    }

    public static zzdwk zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10, zzipo zzipoVar11, zzipo zzipoVar12) {
        return new zzdwk(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9, zzipoVar10, zzipoVar11, zzipoVar12);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdwg(((zzcox) this.zza).zza(), (Executor) this.zzb.zzb(), (zzbbo) this.zzc.zzb(), ((zzcpn) this.zzd).zza(), ((zzcrl) this.zze).zza(), zzcse.zza(), (zzelr) this.zzf.zzb(), (zzftx) this.zzg.zzb(), (zzeaw) this.zzh.zzb(), (zzemc) this.zzi.zzb(), (zzfmn) this.zzj.zzb(), (zzdct) this.zzk.zzb());
    }
}
