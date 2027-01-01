package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zztq implements Runnable {
    final Future zza;
    final zztp zzb;

    public zztq(Future future, zztp zztpVar) {
        this.zza = future;
        this.zzb = zztpVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thZza;
        Future future = this.zza;
        if ((future instanceof zzuo) && (thZza = zzup.zza((zzuo) future)) != null) {
            this.zzb.zza(thZza);
            return;
        }
        try {
            this.zzb.zzb(zzts.zzj(future));
        } catch (ExecutionException e) {
            this.zzb.zza(e.getCause());
        } catch (Throwable th) {
            this.zzb.zza(th);
        }
    }

    public final String toString() {
        zzpj zzpjVarZza = zzpk.zza(this);
        zzpjVarZza.zzb(this.zzb);
        return zzpjVarZza.toString();
    }
}
