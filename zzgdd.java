package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgdd implements ThreadFactory {
    private final ThreadFactory zza = Executors.defaultThreadFactory();

    private zzgdd() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.zza.newThread(runnable);
        if (threadNewThread != null) {
            threadNewThread.setName("punch".concat(String.valueOf(threadNewThread.getName())));
            return threadNewThread;
        }
        j2b.o("Default ThreadFactory returned null thread");
        return null;
    }

    public /* synthetic */ zzgdd(byte[] bArr) {
    }
}
