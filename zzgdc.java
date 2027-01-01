package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgdc implements zzgdb {
    public /* synthetic */ zzgdc(byte[] bArr) {
    }

    @Override // com.google.android.gms.internal.ads.zzgdb
    public final ExecutorService zza(int i2) {
        return Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new zzgdd(null)));
    }

    @Override // com.google.android.gms.internal.ads.zzgdb
    public final ExecutorService zzb(int i2, ThreadFactory threadFactory, int i3) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(threadPoolExecutor);
    }

    @Override // com.google.android.gms.internal.ads.zzgdb
    public final ExecutorService zzc(int i2) {
        return zzb(1, new zzgdd(null), 2);
    }

    @Override // com.google.android.gms.internal.ads.zzgdb
    public final ExecutorService zzd(ThreadFactory threadFactory, int i2) {
        return zzb(1, threadFactory, 1);
    }

    private zzgdc() {
        throw null;
    }
}
