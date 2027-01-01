package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzczn {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final zu5 zzc;
    private volatile boolean zzd = true;

    public zzczn(Executor executor, ScheduledExecutorService scheduledExecutorService, zu5 zu5Var) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = zu5Var;
    }

    public final void zza(zzhed zzhedVar) {
        zzheh.zzs(this.zzc, new zzczh(this, zzhedVar), this.zza);
    }

    public final boolean zzb() {
        return this.zzd;
    }

    public final /* synthetic */ zu5 zzc(zzhed zzhedVar, zu5 zu5Var, zzcyy zzcyyVar) {
        if (zzcyyVar != null) {
            zzhedVar.zzb(zzcyyVar);
        }
        return zzheh.zzi(zu5Var, ((Long) zzbmg.zza.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
    }

    public final /* synthetic */ void zzd() {
        this.zzd = false;
    }

    public final /* synthetic */ void zze(List list, final zzhed zzhedVar) {
        if (list == null || list.isEmpty()) {
            this.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzczm
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzhedVar.zza(new zzefo(3));
                }
            });
            return;
        }
        zu5 zu5VarZza = zzheh.zza(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final zu5 zu5Var = (zu5) it.next();
            zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzczj
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ zu5 zza(Object obj) {
                    zzhedVar.zza((Throwable) obj);
                    return zzheh.zza(null);
                }
            };
            Executor executor = this.zza;
            zu5VarZza = zzheh.zzj(zzheh.zzh(zu5VarZza, Throwable.class, zzhdoVar, executor), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzczk
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ zu5 zza(Object obj) {
                    return this.zza.zzc(zzhedVar, zu5Var, (zzcyy) obj);
                }
            }, executor);
        }
        zzheh.zzs(zu5VarZza, new zzczi(this, zzhedVar), this.zza);
    }

    public final /* synthetic */ void zzf() {
        zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzczl
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzd();
            }
        });
    }
}
