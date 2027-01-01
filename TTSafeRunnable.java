package com.tiktok.util;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class TTSafeRunnable implements Runnable {
    public abstract void doSafeRun();

    @Override // java.lang.Runnable
    public void run() {
        try {
            doSafeRun();
        } catch (Throwable unused) {
        }
    }
}
