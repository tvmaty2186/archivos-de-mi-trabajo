package com.facebook.datasource;

import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements e {
    public Map a;
    public Object d = null;
    public Throwable e = null;
    public float f = 0.0f;
    public boolean c = false;
    public AbstractDataSource$DataSourceStatus b = AbstractDataSource$DataSourceStatus.IN_PROGRESS;
    public final ConcurrentLinkedQueue g = new ConcurrentLinkedQueue();

    @Override // com.facebook.datasource.e
    public synchronized boolean a() {
        return this.d != null;
    }

    public final synchronized Throwable c() {
        return this.e;
    }

    @Override // com.facebook.datasource.e
    public boolean close() {
        synchronized (this) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                Object obj = this.d;
                this.d = null;
                if (obj != null) {
                    b(obj);
                }
                if (!f()) {
                    g();
                }
                synchronized (this) {
                    this.g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized float d() {
        return this.f;
    }

    public final synchronized boolean e() {
        return this.c;
    }

    public final synchronized boolean f() {
        return this.b != AbstractDataSource$DataSourceStatus.IN_PROGRESS;
    }

    public final void g() {
        boolean z;
        synchronized (this) {
            z = this.b == AbstractDataSource$DataSourceStatus.FAILURE;
        }
        boolean zL = l();
        for (Pair pair : this.g) {
            ((Executor) pair.second).execute(new a(this, z, (g) pair.first, zL));
        }
    }

    @Override // com.facebook.datasource.e
    public synchronized Object getResult() {
        return this.d;
    }

    public final boolean h(Throwable th, Map map) {
        boolean z;
        synchronized (this) {
            if (this.c || this.b != AbstractDataSource$DataSourceStatus.IN_PROGRESS) {
                z = false;
            } else {
                this.b = AbstractDataSource$DataSourceStatus.FAILURE;
                this.e = th;
                this.a = map;
                z = true;
            }
        }
        if (z) {
            g();
        }
        return z;
    }

    public final boolean i(float f) {
        boolean z;
        synchronized (this) {
            z = false;
            if (!this.c && this.b == AbstractDataSource$DataSourceStatus.IN_PROGRESS && f >= this.f) {
                this.f = f;
                z = true;
            }
        }
        if (z) {
            for (Pair pair : this.g) {
                ((Executor) pair.second).execute(new b(this, (g) pair.first));
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x002c A[PHI: r3 r4
      0x002c: PHI (r3v7 java.lang.Object) = (r3v0 java.lang.Object), (r3v10 java.lang.Object) binds: [B:28:0x0036, B:22:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r4v4 boolean) = (r4v2 boolean), (r4v6 boolean) binds: [B:28:0x0036, B:22:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x001b -> B:33:0x003f). Please report as a decompilation issue!!! */
    public final boolean j(Object obj, boolean z, Map map) {
        boolean z2;
        this.a = map;
        Object obj2 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (this.c || this.b != AbstractDataSource$DataSourceStatus.IN_PROGRESS) {
                            z2 = false;
                            if (obj != null) {
                                b(obj);
                            }
                        } else {
                            if (z) {
                                this.b = AbstractDataSource$DataSourceStatus.SUCCESS;
                                this.f = 1.0f;
                            }
                            Object obj3 = this.d;
                            if (obj3 != obj) {
                                try {
                                    this.d = obj;
                                    obj = obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    obj2 = obj3;
                                    throw th;
                                }
                            } else {
                                obj = null;
                            }
                            z2 = true;
                            if (obj != null) {
                                b(obj);
                            }
                        }
                        if (z2) {
                            g();
                        }
                        return z2;
                    } catch (Throwable th2) {
                        obj2 = obj;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (obj2 != null) {
                b(obj2);
            }
            throw th4;
        }
    }

    public final void k(g gVar, Executor executor) {
        boolean z;
        executor.getClass();
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                if (this.b == AbstractDataSource$DataSourceStatus.IN_PROGRESS) {
                    this.g.add(Pair.create(gVar, executor));
                }
                boolean z2 = a() || f() || l();
                if (z2) {
                    synchronized (this) {
                        z = this.b == AbstractDataSource$DataSourceStatus.FAILURE;
                    }
                    executor.execute(new a(this, z, gVar, l()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean l() {
        return e() && !f();
    }

    public void b(Object obj) {
    }
}
