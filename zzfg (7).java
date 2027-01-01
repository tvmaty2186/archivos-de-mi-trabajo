package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.zu5;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfg {
    private final TaskCompletionSource zza = new TaskCompletionSource();

    public zzfg(Context context, ExecutorService executorService, zzet zzetVar, TestingConfiguration testingConfiguration) {
    }

    public final void zza(Integer num) {
        this.zza.setResult(zzpl.zzf());
    }

    public final zu5 zzb() {
        return zzoz.zza(this.zza.getTask(), null);
    }
}
