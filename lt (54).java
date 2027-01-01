package com.bytedance.sdk.component.zb.ycx.ycx.ycx;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt extends com.bytedance.sdk.component.zb.ycx.dj {
    private ExecutorService ycx;
    private List<com.bytedance.sdk.component.zb.ycx.zb> zb = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.zb.ycx.zb> sya = new CopyOnWriteArrayList();
    private AtomicInteger dj = new AtomicInteger(64);

    public lt() {
        if (this.ycx == null) {
            this.ycx = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.zb.ycx.ycx.ycx.lt.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public List<com.bytedance.sdk.component.zb.ycx.zb> dj() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public List<com.bytedance.sdk.component.zb.ycx.zb> sya() {
        return this.zb;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public int ycx() {
        return this.dj.get();
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public ExecutorService zb() {
        return this.ycx;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.dj
    public void ycx(int i2) {
        this.dj.set(i2);
    }
}
