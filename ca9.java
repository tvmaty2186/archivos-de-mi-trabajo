package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ca9 extends nm1 implements g67 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(ca9.class, "cleanedAndPointers$volatile");
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long e;

    public ca9(long j, ca9 ca9Var, int i2) {
        super(ca9Var);
        this.e = j;
        this.cleanedAndPointers$volatile = i2 << 16;
    }

    @Override // defpackage.nm1
    public final boolean g() {
        return f.get(this) == j() && d() != null;
    }

    public final boolean i() {
        return f.addAndGet(this, -65536) == j() && d() != null;
    }

    public abstract int j();

    public abstract void k(int i2, CoroutineContext coroutineContext);

    public final void l() {
        if (f.incrementAndGet(this) == j()) {
            h();
        }
    }

    public final boolean m() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f;
            i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 == j() && d() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 65536 + i2));
        return true;
    }
}
