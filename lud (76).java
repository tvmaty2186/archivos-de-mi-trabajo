package com.bytedance.sdk.component.fby.zb;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud implements ThreadFactory {
    public static volatile boolean sya;
    private final AtomicInteger dj = new AtomicInteger(1);
    protected final ThreadGroup ycx;
    protected final String zb;

    public lud(String str) {
        this.ycx = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.zb = ycx(str);
    }

    public static String ycx(String str) {
        return "pag_".concat(String.valueOf(str));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (sya) {
            return null;
        }
        Thread threadYcx = ycx(this.ycx, runnable, this.zb + "_" + this.dj.getAndIncrement());
        if (threadYcx.isDaemon()) {
            threadYcx.setDaemon(false);
        }
        return threadYcx;
    }

    public Thread ycx(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }
}
