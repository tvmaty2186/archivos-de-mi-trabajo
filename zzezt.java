package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzezt implements zzipf {
    private final zzipo zza;

    private zzezt(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar2;
    }

    public static zzezt zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzezt(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgzl zzgzlVarZzh;
        zzeyl zzeylVarZzc = zzeyn.zzc();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zza.zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfn)).booleanValue()) {
            zzgzlVarZzh = zzgzl.zzi(new zzfch(zzeylVarZzc, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfo)).intValue(), scheduledExecutorService));
        } else {
            zzgzlVarZzh = zzgzl.zzh();
        }
        zzipn.zzb(zzgzlVarZzh);
        return zzgzlVarZzh;
    }
}
