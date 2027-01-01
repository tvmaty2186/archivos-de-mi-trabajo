package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfew implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;

    private zzfew(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7) {
        this.zza = zzipoVar2;
        this.zzb = zzipoVar3;
        this.zzc = zzipoVar5;
        this.zzd = zzipoVar6;
        this.zze = zzipoVar7;
    }

    public static zzfew zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7) {
        return new zzfew(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfeu zzb() {
        return new zzfeu(zzcsr.zza(), ((zzcox) this.zza).zza(), (ScheduledExecutorService) this.zzb.zzb(), zzfpl.zzc(), ((zzfgc) this.zzc).zzb().intValue(), ((zzfgd) this.zzd).zzb().booleanValue(), ((zzfge) this.zze).zzb().booleanValue());
    }
}
