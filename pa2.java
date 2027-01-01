package defpackage;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class pa2 extends zd3 {
    public static final pa2 c;
    public vs1 b;

    static {
        int i2 = j8a.c;
        int i3 = j8a.d;
        long j = j8a.e;
        String str = j8a.a;
        pa2 pa2Var = new pa2();
        pa2Var.b = new vs1(i2, i3, str, j);
        c = pa2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        vs1.i(this.b, runnable, 6);
    }

    @Override // defpackage.ns1
    public final ns1 h0(int i2) {
        abc.r(1);
        return 1 >= j8a.c ? this : super.h0(1);
    }

    @Override // defpackage.ns1
    public final void n(CoroutineContext coroutineContext, Runnable runnable) {
        vs1.i(this.b, runnable, 2);
    }

    @Override // defpackage.zd3
    public final Executor n0() {
        return this.b;
    }

    @Override // defpackage.ns1
    public final String toString() {
        return "Dispatchers.Default";
    }
}
