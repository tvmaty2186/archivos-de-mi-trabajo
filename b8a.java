package defpackage;

import com.facebook.react.runtime.internal.bolts.ExecutorException;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b8a {
    public static final b8a g = new b8a((Boolean) null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b8a f323h = new b8a(Boolean.TRUE);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b8a f324i = new b8a(Boolean.FALSE);
    public static final b8a j = new b8a(0);
    public boolean b;
    public boolean c;
    public Object d;
    public Exception e;
    public final Object a = new Object();
    public final ArrayList f = new ArrayList();

    public b8a(Boolean bool) {
        j(bool);
    }

    public final b8a a(ar1 ar1Var, Executor executor) {
        boolean z;
        int i2;
        executor.getClass();
        ph6 ph6Var = new ph6(21);
        synchronized (this.a) {
            try {
                synchronized (this.a) {
                    z = this.b;
                }
                i2 = 1;
                if (!z) {
                    this.f.add(new v7a(ph6Var, ar1Var, executor, i2));
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            try {
                executor.execute(new a8a(ar1Var, this, ph6Var, i2));
            } catch (Exception e) {
                ph6Var.l(new ExecutorException(e));
            }
        }
        return (b8a) ph6Var.b;
    }

    public final b8a b(ar1 ar1Var, Executor executor) {
        boolean z;
        executor.getClass();
        ph6 ph6Var = new ph6(21);
        synchronized (this.a) {
            try {
                synchronized (this.a) {
                    z = this.b;
                }
                if (!z) {
                    this.f.add(new v7a(ph6Var, ar1Var, executor, 0));
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            ds8.a(ph6Var, ar1Var, this, executor);
        }
        return (b8a) ph6Var.b;
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.a) {
            exc = this.e;
        }
        return exc;
    }

    public final Object d() {
        Object obj;
        synchronized (this.a) {
            obj = this.d;
        }
        return obj;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public final boolean f() {
        boolean z;
        synchronized (this.a) {
            z = c() != null;
        }
        return z;
    }

    public final b8a g(ar1 ar1Var, Executor executor) {
        executor.getClass();
        return b(new w7a(ar1Var, 0), executor);
    }

    public final void h() {
        synchronized (this.a) {
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                try {
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f.clear();
            Unit unit = Unit.a;
        }
    }

    public final boolean i() {
        synchronized (this.a) {
            if (this.b) {
                return false;
            }
            this.b = true;
            this.c = true;
            this.a.notifyAll();
            h();
            return true;
        }
    }

    public final boolean j(Object obj) {
        synchronized (this.a) {
            if (this.b) {
                return false;
            }
            this.b = true;
            this.d = obj;
            this.a.notifyAll();
            h();
            return true;
        }
    }

    public b8a() {
    }

    public b8a(int i2) {
        i();
    }
}
