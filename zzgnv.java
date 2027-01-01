package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgnv extends zzfzx {
    private final zzgic zzb;

    public zzgnv(Context context, Executor executor, zzgic zzgicVar) {
        super(context, executor, new TaskCompletionSource().getTask(), false);
        this.zzb = zzgicVar;
    }

    private static Task zzh() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(Boolean.TRUE);
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.internal.ads.zzfzx
    public final Task zzb(int i2, long j) {
        this.zzb.zzb(i2, j, null, null);
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzfzx
    public final Task zzc(int i2, long j, Exception exc) {
        this.zzb.zzb(i2, j, exc, null);
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzfzx
    public final Task zze(int i2, String str) {
        this.zzb.zzb(i2, -1L, null, str);
        return zzh();
    }
}
