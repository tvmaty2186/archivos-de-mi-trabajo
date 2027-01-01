package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzehe implements zzipf {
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

    private zzehe(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10, zzipo zzipoVar11, zzipo zzipoVar12, zzipo zzipoVar13) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar6;
        this.zzf = zzipoVar7;
        this.zzg = zzipoVar8;
        this.zzh = zzipoVar11;
        this.zzi = zzipoVar12;
        this.zzj = zzipoVar13;
    }

    public static zzehe zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10, zzipo zzipoVar11, zzipo zzipoVar12, zzipo zzipoVar13) {
        return new zzehe(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9, zzipoVar10, zzipoVar11, zzipoVar12, zzipoVar13);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzehd zzb() {
        return new zzehd((zzcoo) this.zza.zzb(), ((zzcox) this.zzb).zza(), ((zzcpn) this.zzc).zza(), ((zzddt) this.zzd).zza(), zzfpl.zzc(), (String) this.zze.zzb(), (zzfrt) this.zzf.zzb(), (zzear) this.zzg.zzb(), zzcpx.zza(), zzcpu.zza(), (ScheduledExecutorService) this.zzh.zzb(), (zzftx) this.zzi.zzb(), ((zzdhh) this.zzj).zzb());
    }
}
