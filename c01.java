package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c01 extends sj1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(c01.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public c01(zz0 zz0Var, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + zz0Var + " was cancelled normally");
        }
        super(z, th);
    }

    public final boolean c() {
        return c.compareAndSet(this, 0, 1);
    }
}
