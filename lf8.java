package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lf8 {
    public static volatile String b;
    public static final lf8 a = new lf8();
    public static final AtomicInteger c = new AtomicInteger(0);

    public static void a() {
        c.incrementAndGet();
        b = null;
        mf8.a.b();
    }
}
