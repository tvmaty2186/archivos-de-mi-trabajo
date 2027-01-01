package j$.time;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i {
    public static /* synthetic */ void a(String str) {
        throw new c(str);
    }

    public static /* synthetic */ void b(String str, int i2) {
        throw new c(str + i2);
    }

    public static /* synthetic */ void c(String str, int i2, Object obj) {
        throw new c(str + i2 + obj);
    }

    public static /* synthetic */ void d(String str, Object obj) {
        throw new j$.time.temporal.r(str + obj);
    }

    public static /* synthetic */ void e(String str, Object obj, Object obj2) {
        throw new ClassCastException(str + obj + ((Object) ", actual: ") + obj2);
    }

    public static /* synthetic */ void f(String str, Object obj, Object obj2, Object obj3) {
        throw new c(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2, Throwable th) {
        throw new c(str + obj + ((Object) " of type ") + obj2, th);
    }

    public static /* synthetic */ void h(String str, int i2) {
        throw new IllegalArgumentException(str + i2);
    }

    public static /* synthetic */ void i(String str, Object obj) {
        throw new c(str + obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(String str, int i2) {
        throw new IllegalArgumentException(str + ((char) i2));
    }
}
