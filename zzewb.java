package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzewb implements zzfdv {
    private final zu5 zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzewb(zu5 zu5Var, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zu5Var;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zu5 zu5Var = this.zza;
        zzewa zzewaVar = zzewa.zza;
        Executor executor = this.zzb;
        zu5 zu5VarZzj = zzheh.zzj(zu5Var, zzewaVar, executor);
        zzbji zzbjiVar = zzbjr.zzor;
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue() > 0) {
            zu5VarZzj = zzheh.zzi(zu5VarZzj, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzheh.zzh(zu5VarZzj, Throwable.class, zzevz.zza, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 6;
    }
}
