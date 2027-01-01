package com.mbridge.msdk.thrid.okhttp;

import defpackage.dv9;
import defpackage.l2c;
import defpackage.zg0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ boolean f1527h = true;
    private Runnable c;
    private ExecutorService d;
    private int a = 64;
    private int b = 5;
    private final Deque<x.b> e = new ArrayDeque();
    private final Deque<x.b> f = new ArrayDeque();
    private final Deque<x> g = new ArrayDeque();

    public m(ExecutorService executorService) {
        this.d = executorService;
    }

    private boolean b() {
        boolean z;
        if (!f1527h && Thread.holdsLock(this)) {
            l2c.o();
            return false;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<x.b> it = this.e.iterator();
                while (it.hasNext()) {
                    x.b next = it.next();
                    if (this.f.size() >= this.a) {
                        break;
                    }
                    if (c(next) < this.b) {
                        it.remove();
                        arrayList.add(next);
                        this.f.add(next);
                    }
                }
                z = c() > 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((x.b) arrayList.get(i2)).a(a());
        }
        return z;
    }

    private int c(x.b bVar) {
        int i2 = 0;
        for (x.b bVar2 : this.f) {
            if (!bVar2.c().f && bVar2.d().equals(bVar.d())) {
                i2++;
            }
        }
        return i2;
    }

    public synchronized ExecutorService a() {
        try {
            if (this.d == null) {
                this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp Dispatcher", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }

    public m() {
    }

    public void a(int i2) {
        if (i2 >= 1) {
            synchronized (this) {
                this.a = i2;
            }
            b();
            return;
        }
        zg0.p(dv9.h("max < 1: ", i2));
    }

    public synchronized int c() {
        return this.f.size() + this.g.size();
    }

    public void a(x.b bVar) {
        synchronized (this) {
            this.e.add(bVar);
        }
        b();
    }

    public synchronized void a(x xVar) {
        this.g.add(xVar);
    }

    private <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (b() || runnable == null) {
            return;
        }
        runnable.run();
    }

    public void b(int i2) {
        if (i2 >= 1) {
            synchronized (this) {
                this.b = i2;
            }
            b();
            return;
        }
        zg0.p(dv9.h("max < 1: ", i2));
    }

    public void b(x.b bVar) {
        a(this.f, bVar);
    }

    public void b(x xVar) {
        a(this.g, xVar);
    }
}
