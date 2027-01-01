package defpackage;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fo0 extends l0 {
    public final Thread f;
    public final pc3 g;

    public fo0(CoroutineContext coroutineContext, Thread thread, pc3 pc3Var) {
        super(coroutineContext, true);
        this.f = thread;
        this.g = pc3Var;
    }

    @Override // kotlinx.coroutines.d
    public final void y(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f;
        if (Intrinsics.b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
