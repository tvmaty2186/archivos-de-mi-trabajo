package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class bvb {
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(bvb.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ long f = cy5.a.objectFieldOffset(bvb.class.getDeclaredField("lastScheduledTask$volatile"));
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(bvb.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(bvb.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(bvb.class, "blockingTasksInBuffer$volatile");

    public final c8a a(c8a c8aVar, boolean z) {
        if (z) {
            return b(c8aVar);
        }
        b.getClass();
        c8a c8aVar2 = (c8a) cy5.a.getAndSetObject(this, f, c8aVar);
        if (c8aVar2 == null) {
            return null;
        }
        return b(c8aVar2);
    }

    public final c8a b(c8a c8aVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c;
        if (atomicIntegerFieldUpdater.get(this) - d.get(this) == 127) {
            return c8aVar;
        }
        if (c8aVar.b) {
            e.incrementAndGet(this);
        }
        int i2 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(i2) == null) {
                atomicReferenceArray.lazySet(i2, c8aVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int c() {
        b.getClass();
        Object objectVolatile = cy5.a.getObjectVolatile(this, f);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c;
        return objectVolatile != null ? (atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this)) + 1 : atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this);
    }

    public final void d(ea4 ea4Var) {
        b.getClass();
        c8a c8aVar = (c8a) cy5.a.getAndSetObject(this, f, (Object) null);
        if (c8aVar != null) {
            ea4Var.a(c8aVar);
        }
        while (true) {
            c8a c8aVarF = f();
            if (c8aVarF == null) {
                return;
            } else {
                ea4Var.a(c8aVarF);
            }
        }
    }

    public final c8a e() {
        b.getClass();
        c8a c8aVar = (c8a) cy5.a.getAndSetObject(this, f, (Object) null);
        return c8aVar == null ? f() : c8aVar;
    }

    public final c8a f() {
        c8a c8aVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 - c.get(this) == 0) {
                return null;
            }
            int i3 = i2 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 + 1) && (c8aVar = (c8a) this.a.getAndSet(i3, null)) != null) {
                if (c8aVar.b) {
                    e.decrementAndGet(this);
                }
                return c8aVar;
            }
        }
    }

    public final c8a g() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c8a c8aVar;
        do {
            atomicReferenceFieldUpdater = b;
            atomicReferenceFieldUpdater.getClass();
            c8aVar = (c8a) cy5.a.getObjectVolatile(this, f);
            if (c8aVar == null || !c8aVar.b) {
                int i2 = d.get(this);
                int i3 = c.get(this);
                while (i2 != i3 && e.get(this) != 0) {
                    i3--;
                    c8a c8aVarH = h(i3, true);
                    if (c8aVarH != null) {
                        return c8aVarH;
                    }
                }
                return null;
            }
        } while (!qub.C(atomicReferenceFieldUpdater, this, c8aVar));
        return c8aVar;
    }

    public final c8a h(int i2, boolean z) {
        int i3 = i2 & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        c8a c8aVar = (c8a) atomicReferenceArray.get(i3);
        if (c8aVar == null || c8aVar.b != z || !qub.B(atomicReferenceArray, i3, c8aVar)) {
            return null;
        }
        if (z) {
            e.decrementAndGet(this);
        }
        return c8aVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, c8a] */
    public final long i(int i2, Ref$ObjectRef ref$ObjectRef) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? r1;
        do {
            atomicReferenceFieldUpdater = b;
            atomicReferenceFieldUpdater.getClass();
            r1 = (c8a) cy5.a.getObjectVolatile(this, f);
            if (r1 == 0) {
                return -2L;
            }
            if (((r1.b ? 1 : 2) & i2) == 0) {
                return -2L;
            }
            j8a.f.getClass();
            long jNanoTime = System.nanoTime() - r1.a;
            long j = j8a.b;
            if (jNanoTime < j) {
                return j - jNanoTime;
            }
        } while (!qub.C(atomicReferenceFieldUpdater, this, r1));
        ref$ObjectRef.element = r1;
        return -1L;
    }
}
