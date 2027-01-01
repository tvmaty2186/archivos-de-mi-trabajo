package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ui3 {
    public static final qn0 a = new qn0();
    public static final Unsafe b;
    public static final long c;

    static {
        Unsafe unsafe = lva.a;
        b = unsafe;
        try {
            c = unsafe.objectFieldOffset(qn0.class.getDeclaredField("a"));
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        b.putIntVolatile(a, c, 0);
    }

    public static void b() {
        b.putOrderedInt(a, c, 0);
    }
}
