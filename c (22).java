package io.adjoe.executor;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements Cancellable {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ AsyncCall b;
    public final /* synthetic */ Runnable c;

    public c(AtomicBoolean atomicBoolean, AsyncCall asyncCall, Runnable runnable) {
        this.a = atomicBoolean;
        this.b = asyncCall;
        this.c = runnable;
    }

    @Override // io.adjoe.executor.Cancellable
    public final void cancel() {
        if (this.a.compareAndSet(false, true)) {
            this.b.a.cpu.remove(this.c);
        }
    }
}
