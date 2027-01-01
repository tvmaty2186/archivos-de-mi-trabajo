package java8.util.concurrent;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d extends WeakReference {
    public final Throwable a;
    public d b;
    public final long c;
    public final int d;

    public d(FJTask fJTask, Throwable th, d dVar, ReferenceQueue referenceQueue) {
        super(fJTask, referenceQueue);
        this.a = th;
        this.b = dVar;
        this.c = Thread.currentThread().getId();
        this.d = System.identityHashCode(fJTask);
    }
}
