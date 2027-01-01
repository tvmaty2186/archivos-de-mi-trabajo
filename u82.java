package defpackage;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class u82 extends zd3 implements Executor {
    public static final u82 b = new u82();
    public static final ns1 c;

    static {
        ata ataVar = ata.b;
        int i2 = v5a.a;
        if (64 >= i2) {
            i2 = 64;
        }
        c = ataVar.h0(xz8.P(i2, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        c.d(coroutineContext, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // defpackage.ns1
    public final ns1 h0(int i2) {
        return ata.b.h0(1);
    }

    @Override // defpackage.ns1
    public final void n(CoroutineContext coroutineContext, Runnable runnable) {
        c.n(coroutineContext, runnable);
    }

    @Override // defpackage.ns1
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.zd3
    public final Executor n0() {
        return this;
    }
}
