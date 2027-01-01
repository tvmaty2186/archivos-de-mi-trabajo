package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zztg extends zztz {
    private final Executor zza;
    final /* synthetic */ zzth zzb;

    public zztg(zzth zzthVar, Executor executor) {
        Objects.requireNonNull(zzthVar);
        this.zzb = zzthVar;
        executor.getClass();
        this.zza = executor;
    }

    public abstract void zzb(Object obj);

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final boolean zzd() {
        return this.zzb.isDone();
    }

    public final void zze() {
        try {
            this.zza.execute(this);
        } catch (RejectedExecutionException e) {
            this.zzb.zzb(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final void zzf(Object obj) {
        this.zzb.zzz((zztg) null);
        zzb(obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztz
    public final void zzg(Throwable th) {
        zzth zzthVar = this.zzb;
        zzthVar.zzz((zztg) null);
        if (th instanceof ExecutionException) {
            zzthVar.zzb(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            zzthVar.cancel(false);
        } else {
            zzthVar.zzb(th);
        }
    }
}
