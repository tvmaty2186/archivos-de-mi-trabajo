package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class jd0 {
    public boolean a = false;

    public static boolean a(int i2) {
        return (i2 & 1) == 1;
    }

    public static boolean b(int i2) {
        return !a(i2);
    }

    public static boolean l(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public final synchronized void c() {
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            d();
        } catch (Exception e) {
            k(e);
        }
    }

    public abstract void d();

    public final synchronized void e(Throwable th) {
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            f(th);
        } catch (Exception e) {
            k(e);
        }
    }

    public abstract void f(Throwable th);

    public final synchronized void g(int i2, Object obj) {
        try {
            if (this.a) {
                return;
            }
            this.a = a(i2);
            try {
                h(i2, obj);
            } catch (Exception e) {
                k(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract void h(int i2, Object obj);

    public final synchronized void i(float f) {
        if (this.a) {
            return;
        }
        try {
            j(f);
        } catch (Exception e) {
            k(e);
        }
    }

    public abstract void j(float f);

    public final void k(Exception exc) {
        Class<?> cls = getClass();
        xi3.a.getClass();
        if (nl4.z(6)) {
            nl4.D(cls.getSimpleName(), 6, "unhandled exception", exc);
        }
    }
}
