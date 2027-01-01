package com.bytedance.sdk.component.fby.zb;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul extends ThreadPoolExecutor implements AutoCloseable {
    private int dj;
    private boolean lud;
    private int sya;
    private final String ycx;
    private int zb;

    private ul(ycx ycxVar) {
        super(ycxVar.zb, Integer.MAX_VALUE, ycxVar.lud, ycxVar.ul, (BlockingQueue<Runnable>) ycxVar.jw, ycxVar.jc);
        this.lud = false;
        String unused = ycxVar.ycx;
        int unused2 = ycxVar.zb;
        int unused3 = ycxVar.sya;
        long unused4 = ycxVar.lud;
        int unused5 = ycxVar.dj;
        boolean unused6 = ycxVar.fby;
        BlockingQueue unused7 = ycxVar.jw;
        this.ycx = ycxVar.ycx;
        this.zb = ycxVar.zb;
        this.sya = ycxVar.sya;
        this.dj = ycxVar.dj;
        allowCoreThreadTimeOut(ycxVar.lt);
        this.lud = ycxVar.fby;
    }

    private void dj() {
        try {
            if (this.zb != 0 && getCorePoolSize() > this.zb && getQueue().size() == 0) {
                setCorePoolSize(this.zb);
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "SespgAC5XcijRcVYuBmyLVrq", 142);
            e.getMessage();
        }
    }

    private void sya() {
        try {
            if (this.zb != 0 && getCorePoolSize() < this.sya) {
                int size = getQueue().size();
                if (getActiveCount() < this.zb || size < this.dj) {
                    return;
                }
                setCorePoolSize(this.sya);
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "UuAuhwa9esK0RfpclCWoOl7vKQ==", Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
            e.getMessage();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        boolean z = runnable instanceof sya;
        if (z) {
            ((sya) runnable).setAfterTimestamp(SystemClock.elapsedRealtime());
        }
        super.afterExecute(runnable, th);
        if (z) {
            sya syaVar = (sya) runnable;
            syaVar.getName();
            syaVar.getPriority();
            syaVar.getSubmitTimestamp();
            syaVar.getBeforeTimestamp();
            syaVar.getAfterTimestamp();
        }
        dj();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof sya) {
            ((sya) runnable).setBeforeTimestamp(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bytedance.sdk.component.fby.zb.ycx ycxVarYcx;
        if (!(runnable instanceof sya)) {
            runnable = new sya("unknown", runnable) { // from class: com.bytedance.sdk.component.fby.zb.ul.2
                @Override // java.lang.Runnable
                public void run() {
                    Runnable target = getTarget();
                    if (target != null) {
                        target.run();
                    }
                }
            };
        }
        if (!"cache".equals(this.ycx)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(lud.ycx(this.ycx)) && (ycxVarYcx = dj.ycx()) != null) {
                ycxVarYcx.ycx(this, (sya) runnable);
            }
        }
        ((sya) runnable).setSubmitTimestamp(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable);
            sya();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "XvYolhaobA==", 203);
            ycx(runnable, th);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.ycx)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return "aidl".equals(this.ycx) ? Collections.EMPTY_LIST : super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        int priority;
        String name;
        runnable.getClass();
        final RunnableFuture runnableFutureNewTaskFor = newTaskFor(runnable, null);
        if (runnable instanceof sya) {
            sya syaVar = (sya) runnable;
            priority = syaVar.getPriority();
            name = syaVar.getName();
        } else {
            priority = 6;
            name = "";
        }
        if (priority == 0 || TextUtils.isEmpty(name)) {
            new RuntimeException();
        }
        execute(new sya(name, priority) { // from class: com.bytedance.sdk.component.fby.zb.ul.1
            @Override // java.lang.Runnable
            public void run() {
                runnableFutureNewTaskFor.run();
            }
        });
        return runnableFutureNewTaskFor;
    }

    public void ycx(ycx ycxVar) {
        try {
            if (ycxVar.zb >= 0 && this.zb != ycxVar.zb) {
                int i2 = ycxVar.zb;
                this.zb = i2;
                setCorePoolSize(i2);
            }
            this.sya = ycxVar.sya;
            this.dj = ycxVar.dj;
            allowCoreThreadTimeOut(ycxVar.lt);
            this.lud = ycxVar.fby;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "Tv4plBe5SsiOTN5a", 72);
            th.getMessage();
        }
        String unused = ycxVar.ycx;
        int unused2 = ycxVar.zb;
        int unused3 = ycxVar.sya;
        long unused4 = ycxVar.lud;
        int unused5 = ycxVar.dj;
        boolean unused6 = ycxVar.fby;
        BlockingQueue unused7 = ycxVar.jw;
    }

    public boolean zb() {
        return this.lud;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private String ycx = "cache";
        private int zb = 4;
        private int sya = 100;
        private int dj = 0;
        private long lud = 30000;
        private boolean lt = false;
        private TimeUnit ul = TimeUnit.MILLISECONDS;
        private boolean fby = false;
        private BlockingQueue<Runnable> jw = new PriorityBlockingQueue();
        private ThreadFactory jc = null;

        public ul ycx() {
            if (this.jc == null) {
                this.jc = new lud(this.ycx);
            }
            if (this.zb < 0) {
                this.zb = 8;
            }
            if (this.zb == 0) {
                this.jw = new SynchronousQueue();
            }
            if (this.jw == null) {
                this.jw = new LinkedBlockingQueue();
            }
            if (this.sya > 100) {
                this.sya = 100;
            }
            int i2 = this.sya;
            int i3 = this.zb;
            if (i2 < i3) {
                this.sya = i3;
            }
            return new ul(this);
        }

        public ycx dj(int i2) {
            return this;
        }

        public ycx lud(int i2) {
            return this;
        }

        public ycx sya(int i2) {
            this.dj = i2;
            return this;
        }

        public ycx zb(int i2) {
            this.sya = i2;
            return this;
        }

        public ycx zb(boolean z) {
            this.fby = z;
            return this;
        }

        public ycx ycx(String str) {
            this.ycx = str;
            return this;
        }

        public ycx ycx(int i2) {
            this.zb = i2;
            return this;
        }

        public ycx ycx(long j) {
            this.lud = j;
            return this;
        }

        public ycx ycx(boolean z) {
            this.lt = z;
            return this;
        }

        public ycx ycx(BlockingQueue<Runnable> blockingQueue) {
            this.jw = blockingQueue;
            return this;
        }
    }

    private void ycx(Runnable runnable, Throwable th) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Handler handlerZb = dj.zb();
                if (handlerZb != null) {
                    handlerZb.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOFArs=", "a+8qoQuubMaEethSgDS4LVj7OZoR", "VOAIjQa/fNOFbNZUgBSk", 225);
        }
    }

    public int ycx() {
        return this.sya;
    }
}
