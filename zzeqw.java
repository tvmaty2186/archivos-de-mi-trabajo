package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqw implements zzipf {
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
    private final zzipo zzl;

    private zzeqw(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10, zzipo zzipoVar11, zzipo zzipoVar12, zzipo zzipoVar13) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
        this.zzf = zzipoVar6;
        this.zzg = zzipoVar7;
        this.zzh = zzipoVar9;
        this.zzi = zzipoVar10;
        this.zzj = zzipoVar11;
        this.zzk = zzipoVar12;
        this.zzl = zzipoVar13;
    }

    public static zzeqw zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10, zzipo zzipoVar11, zzipo zzipoVar12, zzipo zzipoVar13) {
        return new zzeqw(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9, zzipoVar10, zzipoVar11, zzipoVar12, zzipoVar13);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeqv zzb() {
        return new zzeqv(((zzcox) this.zza).zza(), (zzfqv) this.zzb.zzb(), (zzeqo) this.zzc.zzb(), (zzdee) this.zzd.zzb(), (zzftt) this.zze.zzb(), (zzftx) this.zzf.zzb(), (zzczb) this.zzg.zzb(), zzfpl.zzc(), (ScheduledExecutorService) this.zzh.zzb(), (zzeni) this.zzi.zzb(), (zzfrt) this.zzj.zzb(), ((zzeqa) this.zzk).zzb(), (zzear) this.zzl.zzb());
    }
}
