package com.google.android.gms.internal.ads;

import defpackage.ij6;
import defpackage.qub;
import defpackage.zu5;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhfg extends zzhdx {
    private zu5 zza;
    private ScheduledFuture zzb;

    private zzhfg(zu5 zu5Var) {
        zu5Var.getClass();
        this.zza = zu5Var;
    }

    public static zu5 zze(zu5 zu5Var, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzhfg zzhfgVar = new zzhfg(zu5Var);
        zzhfe zzhfeVar = new zzhfe(zzhfgVar);
        zzhfgVar.zzb = scheduledExecutorService.schedule(zzhfeVar, j, timeUnit);
        zu5Var.addListener(zzhfeVar, zzhdv.INSTANCE);
        return zzhfgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final void zzc() {
        zzm(this.zza);
        ScheduledFuture scheduledFuture = this.zzb;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final String zzd() {
        zu5 zu5Var = this.zza;
        ScheduledFuture scheduledFuture = this.zzb;
        if (zu5Var == null) {
            return null;
        }
        String string = zu5Var.toString();
        String strQ = ij6.q(new StringBuilder(string.length() + 14), "inputFuture=[", string, "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                int length = strQ.length();
                StringBuilder sb = new StringBuilder(String.valueOf(delay).length() + length + 19 + 4);
                qub.y(sb, strQ, ", remaining delay=[", delay);
                sb.append(" ms]");
                return sb.toString();
            }
        }
        return strQ;
    }

    public final /* synthetic */ zu5 zzf() {
        return this.zza;
    }

    public final /* synthetic */ ScheduledFuture zzx() {
        return this.zzb;
    }

    public final /* synthetic */ void zzy(ScheduledFuture scheduledFuture) {
        this.zzb = null;
    }
}
