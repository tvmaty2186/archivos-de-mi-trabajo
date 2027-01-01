package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class az5 {
    public static boolean a = false;
    public static volatile s62 b = new s62(7);
    public static volatile s57 c = new s57(9);
    public static volatile hz5 d = c;

    public static void a(kq5 kq5Var) {
        d.b(kq5Var);
    }

    public static void b(Object obj, kq5 kq5Var) {
        d.s(obj, kq5Var);
    }

    public static void c(Object obj, String str) {
        d.d(obj, str);
    }

    public static void d(String str) {
        d.q(str);
    }

    public static void e(kq5 kq5Var) {
        d.e(kq5Var);
    }

    public static void f(Object obj, kq5 kq5Var) {
        d.t(obj, kq5Var);
    }

    public static void g(boolean z) {
        a = z;
        d = z ? b : c;
        iw6.f3331h.b = z;
    }

    public static void h(String str) {
        d.o(str);
    }

    public static void i(Throwable th) {
        d.c(th);
    }
}
