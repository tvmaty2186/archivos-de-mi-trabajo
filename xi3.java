package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class xi3 {
    public static final nl4 a = nl4.b;

    public static void a(Object obj, String str, String str2) {
        a.getClass();
        if (nl4.z(3)) {
            nl4.C(3, str, String.format(null, str2, obj));
        }
    }

    public static void b(Object obj, String str, String str2, Object obj2) {
        a.getClass();
        if (nl4.z(3)) {
            nl4.C(3, str, String.format(null, str2, obj, obj2));
        }
    }

    public static void c(String str, String str2) {
        a.getClass();
        if (nl4.z(3)) {
            nl4.C(3, str, str2);
        }
    }

    public static void d(Class cls, String str) {
        a.getClass();
        if (nl4.z(6)) {
            nl4.C(6, cls.getSimpleName(), str);
        }
    }

    public static void e(Class cls, String str, Throwable th) {
        a.getClass();
        if (nl4.z(6)) {
            nl4.D(cls.getSimpleName(), 6, str, th);
        }
    }

    public static void f(String str, String str2) {
        a.getClass();
        if (nl4.z(6)) {
            nl4.C(6, str, str2);
        }
    }

    public static void g(String str, String str2, Throwable th) {
        a.getClass();
        if (nl4.z(6)) {
            nl4.D(str, 6, str2, th);
        }
    }

    public static void h(String str, String str2, Object... objArr) {
        a.getClass();
        if (nl4.z(6)) {
            nl4.C(6, str, String.format(null, str2, objArr));
        }
    }

    public static void i(Class cls, String str, Integer num, Object obj) {
        a.getClass();
        if (nl4.z(2)) {
            nl4.C(2, cls.getSimpleName(), String.format(null, str, num, obj));
        }
    }

    public static void j(Class cls, String str, Integer num, Object obj, Object obj2) {
        boolean z = nl4.z(2);
        nl4 nl4Var = a;
        nl4Var.getClass();
        if (z) {
            String str2 = String.format(null, str, num, obj, obj2);
            nl4Var.getClass();
            if (z) {
                nl4.C(2, cls.getSimpleName(), str2);
            }
        }
    }

    public static void k(Object obj, Class cls, String str) {
        a.getClass();
        if (nl4.z(2)) {
            nl4.C(2, cls.getSimpleName(), String.format(null, str, obj));
        }
    }

    public static void l(Class cls, String str, Object... objArr) {
        a.getClass();
        if (nl4.z(5)) {
            nl4.C(5, cls.getSimpleName(), String.format(null, str, objArr));
        }
    }

    public static void m(Exception exc, String str, String str2) {
        a.getClass();
        if (nl4.z(5)) {
            nl4.D(str, 5, str2, exc);
        }
    }

    public static void n(Exception exc, String str, Object... objArr) {
        boolean z = nl4.z(5);
        a.getClass();
        if (z) {
            String str2 = String.format(null, str, objArr);
            if (z) {
                nl4.D(it0.class.getSimpleName(), 5, str2, exc);
            }
        }
    }

    public static void o(String str, String str2) {
        a.getClass();
        if (nl4.z(5)) {
            nl4.C(5, str, str2);
        }
    }

    public static void p(String str, String str2, Object... objArr) {
        a.getClass();
        if (nl4.z(5)) {
            nl4.C(5, str, String.format(null, str2, objArr));
        }
    }

    public static void q(String str, String str2, Object... objArr) {
        a.getClass();
        if (nl4.z(6)) {
            nl4.C(6, str, String.format(null, str2, objArr));
        }
    }
}
