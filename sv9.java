package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class sv9 implements Runnable {
    public final AtomicInteger a;
    public final jd0 b;
    public final d88 c;
    public final og0 d;
    public final String e;

    public sv9(jd0 jd0Var, d88 d88Var, og0 og0Var, String str) {
        jd0Var.getClass();
        d88Var.getClass();
        og0Var.getClass();
        str.getClass();
        this.a = new AtomicInteger(0);
        this.b = jd0Var;
        this.c = d88Var;
        this.d = og0Var;
        this.e = str;
        d88Var.a(og0Var, str);
    }

    public final void a() {
        if (this.a.compareAndSet(0, 2)) {
            f();
        }
    }

    public abstract void c(Object obj);

    public Map d(Object obj) {
        return null;
    }

    public abstract Object e();

    public void f() {
        d88 d88Var = this.c;
        og0 og0Var = this.d;
        String str = this.e;
        d88Var.i(og0Var, str);
        d88Var.g(og0Var, str);
        this.b.c();
    }

    public void g(Exception exc) {
        d88 d88Var = this.c;
        og0 og0Var = this.d;
        String str = this.e;
        d88Var.i(og0Var, str);
        d88Var.b(og0Var, str, exc, null);
        this.b.e(exc);
    }

    public void h(Object obj) {
        d88 d88Var = this.c;
        og0 og0Var = this.d;
        String str = this.e;
        d88Var.c(og0Var, str, d88Var.i(og0Var, str) ? d(obj) : null);
        this.b.g(1, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.a;
        if (atomicInteger.compareAndSet(0, 1)) {
            try {
                Object objE = e();
                atomicInteger.set(3);
                try {
                    h(objE);
                } finally {
                    c(objE);
                }
            } catch (Exception e) {
                atomicInteger.set(4);
                g(e);
            }
        }
    }
}
