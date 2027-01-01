package com.google.ads.interactivemedia.v3.internal;

import defpackage.ij6;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzun extends zztj implements RunnableFuture {
    private volatile zztz zza;

    public zzun(Callable callable) {
        this.zza = new zzum(this, callable);
    }

    public static zzun zze(Runnable runnable, Object obj) {
        return new zzun(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zztz zztzVar = this.zza;
        if (zztzVar != null) {
            zztzVar.run();
        }
        this.zza = null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final void zzc() {
        zztz zztzVar;
        if (zzj() && (zztzVar = this.zza) != null) {
            zztzVar.zzh();
        }
        this.zza = null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final String zzd() {
        zztz zztzVar = this.zza;
        if (zztzVar == null) {
            return super.zzd();
        }
        String string = zztzVar.toString();
        return ij6.q(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }
}
