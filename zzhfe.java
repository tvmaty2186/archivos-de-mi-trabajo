package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhfe implements Runnable {
    zzhfg zza;

    public zzhfe(zzhfg zzhfgVar) {
        this.zza = zzhfgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zu5 zu5VarZzf;
        zzhfg zzhfgVar = this.zza;
        if (zzhfgVar == null || (zu5VarZzf = zzhfgVar.zzf()) == null) {
            return;
        }
        this.zza = null;
        if (zu5VarZzf.isDone()) {
            zzhfgVar.zzk(zu5VarZzf);
            return;
        }
        try {
            ScheduledFuture scheduledFutureZzx = zzhfgVar.zzx();
            zzhfgVar.zzy(null);
            String string = "Timed out";
            if (scheduledFutureZzx != null) {
                try {
                    long jAbs = Math.abs(scheduledFutureZzx.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        StringBuilder sb = new StringBuilder(String.valueOf(jAbs).length() + 55);
                        sb.append("Timed out (timeout delayed by ");
                        sb.append(jAbs);
                        sb.append(" ms after scheduled time)");
                        string = sb.toString();
                    }
                } catch (Throwable th) {
                    zzhfgVar.zzb(new zzhff(string, null));
                    throw th;
                }
            }
            String string2 = zu5VarZzf.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 2 + string2.length());
            sb2.append(string);
            sb2.append(": ");
            sb2.append(string2);
            zzhfgVar.zzb(new zzhff(sb2.toString(), null));
            zu5VarZzf.cancel(true);
        } catch (Throwable th2) {
            zu5VarZzf.cancel(true);
            throw th2;
        }
    }
}
