package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfch implements zzfdv {
    private final zzfdv zza;
    private final long zzb;
    private final ScheduledExecutorService zzc;

    public zzfch(zzfdv zzfdvVar, long j, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzfdvVar;
        this.zzb = j;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zu5 zu5VarZza = this.zza.zza();
        TimeUnit timeUnit = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdm)).booleanValue() ? TimeUnit.MICROSECONDS : TimeUnit.MILLISECONDS;
        long j = this.zzb;
        if (j > 0) {
            zu5VarZza = zzheh.zzi(zu5VarZza, j, timeUnit, this.zzc);
        }
        return zzheh.zzh(zu5VarZza, Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfcg
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc((Throwable) obj);
            }
        }, zzcgv.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return this.zza.zzb();
    }

    public final /* synthetic */ zu5 zzc(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdk)).booleanValue()) {
            zzfdv zzfdvVar = this.zza;
            zzcgh zzcghVarZzh = com.google.android.gms.ads.internal.zzt.zzh();
            int iZzb = zzfdvVar.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(iZzb).length() + 22);
            sb.append("OptionalSignalTimeout:");
            sb.append(iZzb);
            zzcghVarZzh.zzh(th, sb.toString());
        }
        return zzheh.zza(null);
    }
}
