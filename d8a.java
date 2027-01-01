package defpackage;

import bolts.ExecutorException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d8a {
    public static final ExecutorService g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final qo0 f2599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d8a f2600i;
    public static final d8a j;
    public boolean b;
    public boolean c;
    public Object d;
    public Exception e;
    public final Object a = new Object();
    public ArrayList f = new ArrayList();

    static {
        ro0 ro0Var = ro0.d;
        g = ro0Var.a;
        f2599h = ro0Var.c;
        pcc pccVar = ql.b.a;
        new d8a((Boolean) null);
        f2600i = new d8a(Boolean.TRUE);
        j = new d8a(Boolean.FALSE);
        new d8a(0);
    }

    public d8a(Boolean bool) {
        g(bool);
    }

    public static d8a a(Callable callable, Executor executor) {
        iy4 iy4Var = new iy4(25);
        try {
            executor.execute(new y7a(0, iy4Var, callable));
        } catch (Exception e) {
            iy4Var.h0(new ExecutorException(e));
        }
        return (d8a) iy4Var.a;
    }

    public static d8a b(Exception exc) {
        d8a d8aVar = new d8a();
        synchronized (d8aVar.a) {
            try {
                if (d8aVar.b) {
                    j2b.h("Cannot set the error on a completed task.");
                    return null;
                }
                d8aVar.b = true;
                d8aVar.e = exc;
                d8aVar.a.notifyAll();
                d8aVar.e();
                return d8aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.a) {
            exc = this.e;
        }
        return exc;
    }

    public final boolean d() {
        boolean z;
        synchronized (this.a) {
            z = c() != null;
        }
        return z;
    }

    public final void e() {
        synchronized (this.a) {
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                try {
                    ((br1) obj).a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f = null;
        }
    }

    public final boolean f() {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.c = true;
                this.a.notifyAll();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(Object obj) {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.d = obj;
                this.a.notifyAll();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public d8a() {
    }

    public d8a(int i2) {
        f();
    }
}
