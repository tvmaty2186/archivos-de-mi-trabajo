package com.mbridge.msdk.tracker.network;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class u {
    private volatile ThreadPoolExecutor a;
    private final int e;
    private final com.mbridge.msdk.tracker.network.b f;
    private final m g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f1551h;
    private final AtomicInteger b = new AtomicInteger();
    private final Set<t<?>> c = new HashSet();
    private final PriorityBlockingQueue<t<?>> d = new PriorityBlockingQueue<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<c> f1552i = new ArrayList();
    private boolean j = false;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "NetworkDispatcher");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                new n(u.this.d, u.this.g, u.this.f, u.this.f1551h).run();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface c {
        void a(t<?> tVar, int i2);
    }

    public u(m mVar, w wVar, int i2, com.mbridge.msdk.tracker.network.b bVar) {
        this.e = i2;
        this.f = bVar;
        this.g = mVar;
        this.f1551h = wVar;
    }

    private void b(int i2) {
        this.a = new ThreadPoolExecutor(i2, i2, 100L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }

    public <T> t<T> a(t<T> tVar) {
        tVar.a(this);
        synchronized (this.c) {
            this.c.add(tVar);
        }
        tVar.b(a());
        tVar.a("add-to-queue");
        a(tVar, 0);
        b(tVar);
        if (this.a == null) {
            a(this.e);
        }
        if (!this.a.isShutdown()) {
            this.a.execute(new b());
        }
        return tVar;
    }

    public <T> void c(t<T> tVar) {
        synchronized (this.c) {
            this.c.remove(tVar);
        }
        a(tVar, 5);
    }

    public <T> void d(t<T> tVar) {
        this.d.add(tVar);
    }

    public void b() {
        if (!this.j || this.a == null) {
            a(this.e);
            this.j = true;
        }
    }

    public <T> void b(t<T> tVar) {
        d(tVar);
    }

    private void a(int i2) {
        if (this.a != null) {
            return;
        }
        try {
            b(i2);
        } catch (Throwable unused) {
            try {
                b(5);
            } catch (Exception unused2) {
                this.a = null;
            }
        }
    }

    public int a() {
        return this.b.incrementAndGet();
    }

    public void a(t<?> tVar, int i2) {
        synchronized (this.f1552i) {
            try {
                Iterator<c> it = this.f1552i.iterator();
                while (it.hasNext()) {
                    it.next().a(tVar, i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
