package io.ktor.util.internal;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.cy5;
import defpackage.j2b;
import defpackage.wq8;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode;", "", "<init>", "()V", "CondAddOp", "AddLastDesc", "RemoveFirstDesc", "AbstractAtomicDesc", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LockFreeLinkedListNode {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ AtomicReferenceFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;

    @NotNull
    volatile /* synthetic */ Object _next = this;

    @NotNull
    volatile /* synthetic */ Object _prev = this;

    @NotNull
    private volatile /* synthetic */ Object removedRef = null;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lio/ktor/util/internal/AtomicDesc;", "<init>", "()V", "PrepareOp", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class AbstractAtomicDesc extends AtomicDesc {

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc$PrepareOp;", "Lio/ktor/util/internal/OpDescriptor;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PrepareOp extends OpDescriptor {
            @Override // io.ktor.util.internal.OpDescriptor
            public final Object a(LockFreeLinkedListNode lockFreeLinkedListNode) {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0003*\u00060\u0001j\u0002`\u00022\u00020\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$AddLastDesc;", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "Lio/ktor/util/internal/Node;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class AddLastDesc<T extends LockFreeLinkedListNode> extends AbstractAtomicDesc {

        @NotNull
        private volatile /* synthetic */ Object _affectedNode;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$RemoveFirstDesc;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class RemoveFirstDesc<T> extends AbstractAtomicDesc {

        @NotNull
        private volatile /* synthetic */ Object _affectedNode;

        @NotNull
        private volatile /* synthetic */ Object _originalNext;
    }

    static {
        Unsafe unsafe = cy5.a;
        d = unsafe.objectFieldOffset(LockFreeLinkedListNode.class.getDeclaredField("_next"));
        b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
        e = unsafe.objectFieldOffset(LockFreeLinkedListNode.class.getDeclaredField("_prev"));
        c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "removedRef");
    }

    public final void b(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        LockFreeLinkedListNode lockFreeLinkedListNode3;
        LockFreeLinkedListNode lockFreeLinkedListNode4;
        LockFreeLinkedListNode lockFreeLinkedListNodeA = lockFreeLinkedListNode;
        LockFreeLinkedListNode lockFreeLinkedListNode5 = null;
        while (true) {
            Object obj = lockFreeLinkedListNodeA._next;
            if (obj == null) {
                return;
            }
            if (obj instanceof OpDescriptor) {
                ((OpDescriptor) obj).a(lockFreeLinkedListNodeA);
                lockFreeLinkedListNode2 = lockFreeLinkedListNode5;
                lockFreeLinkedListNode3 = this;
            } else if (!(obj instanceof Removed)) {
                lockFreeLinkedListNode2 = lockFreeLinkedListNode5;
                LockFreeLinkedListNode lockFreeLinkedListNode6 = lockFreeLinkedListNodeA;
                Object obj2 = this._prev;
                if (obj2 instanceof Removed) {
                    return;
                }
                if (obj != this) {
                    obj.getClass();
                    lockFreeLinkedListNodeA = (LockFreeLinkedListNode) obj;
                    lockFreeLinkedListNode5 = lockFreeLinkedListNode6;
                } else {
                    if (obj2 == lockFreeLinkedListNode6) {
                        return;
                    }
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
                    while (true) {
                        atomicReferenceFieldUpdater.getClass();
                        Unsafe unsafe = cy5.a;
                        long j = e;
                        lockFreeLinkedListNode3 = this;
                        boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(lockFreeLinkedListNode3, j, obj2, lockFreeLinkedListNode6);
                        Object obj3 = obj2;
                        lockFreeLinkedListNodeA = lockFreeLinkedListNode6;
                        if (zCompareAndSwapObject) {
                            if (lockFreeLinkedListNodeA._prev instanceof Removed) {
                                break;
                            } else {
                                return;
                            }
                        } else {
                            if (unsafe.getObjectVolatile(lockFreeLinkedListNode3, j) != obj3) {
                                break;
                            }
                            this = lockFreeLinkedListNode3;
                            lockFreeLinkedListNode6 = lockFreeLinkedListNodeA;
                            obj2 = obj3;
                        }
                    }
                }
            } else if (lockFreeLinkedListNode5 != null) {
                lockFreeLinkedListNodeA.e();
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                LockFreeLinkedListNode lockFreeLinkedListNode7 = ((Removed) obj).a;
                while (true) {
                    atomicReferenceFieldUpdater2.getClass();
                    Unsafe unsafe2 = cy5.a;
                    long j2 = d;
                    lockFreeLinkedListNode4 = lockFreeLinkedListNode5;
                    if (unsafe2.compareAndSwapObject(lockFreeLinkedListNode5, j2, lockFreeLinkedListNodeA, lockFreeLinkedListNode7) || unsafe2.getObjectVolatile(lockFreeLinkedListNode4, j2) != lockFreeLinkedListNodeA) {
                        break;
                    } else {
                        lockFreeLinkedListNode5 = lockFreeLinkedListNode4;
                    }
                }
                lockFreeLinkedListNode5 = null;
                lockFreeLinkedListNodeA = lockFreeLinkedListNode4;
            } else {
                lockFreeLinkedListNodeA = LockFreeLinkedListKt.a(lockFreeLinkedListNodeA._prev);
            }
            this = lockFreeLinkedListNode3;
            lockFreeLinkedListNode5 = lockFreeLinkedListNode2;
        }
    }

    public final Object c() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).a(this);
        }
    }

    public final void d() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        LockFreeLinkedListNode lockFreeLinkedListNodeE = e();
        Object obj = this._next;
        obj.getClass();
        LockFreeLinkedListNode lockFreeLinkedListNode2 = ((Removed) obj).a;
        LockFreeLinkedListNode lockFreeLinkedListNodeA = lockFreeLinkedListNodeE;
        LockFreeLinkedListNode lockFreeLinkedListNode3 = null;
        while (true) {
            Object objC = lockFreeLinkedListNode2.c();
            if (objC instanceof Removed) {
                lockFreeLinkedListNode2.e();
                lockFreeLinkedListNode2 = ((Removed) objC).a;
            } else {
                Object objC2 = lockFreeLinkedListNodeA.c();
                if (objC2 instanceof Removed) {
                    if (lockFreeLinkedListNode3 != null) {
                        lockFreeLinkedListNodeA.e();
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                        LockFreeLinkedListNode lockFreeLinkedListNode4 = ((Removed) objC2).a;
                        while (true) {
                            atomicReferenceFieldUpdater.getClass();
                            Unsafe unsafe = cy5.a;
                            long j = d;
                            LockFreeLinkedListNode lockFreeLinkedListNode5 = lockFreeLinkedListNodeA;
                            lockFreeLinkedListNode = lockFreeLinkedListNode3;
                            boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(lockFreeLinkedListNode, j, lockFreeLinkedListNode5, lockFreeLinkedListNode4);
                            lockFreeLinkedListNodeA = lockFreeLinkedListNode5;
                            if (zCompareAndSwapObject || unsafe.getObjectVolatile(lockFreeLinkedListNode, j) != lockFreeLinkedListNodeA) {
                                break;
                            } else {
                                lockFreeLinkedListNode3 = lockFreeLinkedListNode;
                            }
                        }
                        lockFreeLinkedListNode3 = null;
                        lockFreeLinkedListNodeA = lockFreeLinkedListNode;
                    } else {
                        lockFreeLinkedListNodeA = LockFreeLinkedListKt.a(lockFreeLinkedListNodeA._prev);
                        lockFreeLinkedListNode3 = lockFreeLinkedListNode3;
                    }
                } else if (objC2 != this) {
                    objC2.getClass();
                    LockFreeLinkedListNode lockFreeLinkedListNode6 = (LockFreeLinkedListNode) objC2;
                    if (lockFreeLinkedListNode6 == lockFreeLinkedListNode2) {
                        return;
                    }
                    LockFreeLinkedListNode lockFreeLinkedListNode7 = lockFreeLinkedListNodeA;
                    lockFreeLinkedListNodeA = lockFreeLinkedListNode6;
                    lockFreeLinkedListNode3 = lockFreeLinkedListNode7;
                } else {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                    while (true) {
                        atomicReferenceFieldUpdater2.getClass();
                        Unsafe unsafe2 = cy5.a;
                        long j2 = d;
                        LockFreeLinkedListNode lockFreeLinkedListNode8 = this;
                        LockFreeLinkedListNode lockFreeLinkedListNode9 = lockFreeLinkedListNode2;
                        if (unsafe2.compareAndSwapObject(lockFreeLinkedListNodeA, j2, lockFreeLinkedListNode8, lockFreeLinkedListNode9)) {
                            return;
                        }
                        if (unsafe2.getObjectVolatile(lockFreeLinkedListNodeA, j2) != lockFreeLinkedListNode8) {
                            this = lockFreeLinkedListNode8;
                            lockFreeLinkedListNode2 = lockFreeLinkedListNode9;
                            break;
                        } else {
                            this = lockFreeLinkedListNode8;
                            lockFreeLinkedListNode2 = lockFreeLinkedListNode9;
                        }
                    }
                    lockFreeLinkedListNode3 = lockFreeLinkedListNode3;
                }
            }
        }
    }

    public void dispose() {
        f();
    }

    public final LockFreeLinkedListNode e() {
        LockFreeLinkedListNode lockFreeLinkedListNodeA;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        while (true) {
            Object obj = this._prev;
            if (obj instanceof Removed) {
                return ((Removed) obj).a;
            }
            if (obj == this) {
                lockFreeLinkedListNodeA = this;
                while (true) {
                    if (lockFreeLinkedListNodeA instanceof LockFreeLinkedListHead) {
                        break;
                    }
                    lockFreeLinkedListNodeA = LockFreeLinkedListKt.a(lockFreeLinkedListNodeA.c());
                    if (lockFreeLinkedListNodeA == this) {
                        j2b.h("Cannot loop to this while looking for list head");
                        return null;
                    }
                }
            } else {
                obj.getClass();
                lockFreeLinkedListNodeA = (LockFreeLinkedListNode) obj;
            }
            Removed removedG = lockFreeLinkedListNodeA.g();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = cy5.a;
                long j = e;
                lockFreeLinkedListNode = this;
                if (unsafe.compareAndSwapObject(lockFreeLinkedListNode, j, obj, removedG)) {
                    return (LockFreeLinkedListNode) obj;
                }
                if (unsafe.getObjectVolatile(lockFreeLinkedListNode, j) != obj) {
                    break;
                }
                this = lockFreeLinkedListNode;
            }
            this = lockFreeLinkedListNode;
        }
    }

    public final boolean f() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        while (true) {
            Object objC = this.c();
            if ((objC instanceof Removed) || objC == this) {
                return false;
            }
            objC.getClass();
            LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) objC;
            Removed removedG = lockFreeLinkedListNode2.g();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = cy5.a;
                long j = d;
                lockFreeLinkedListNode = this;
                if (unsafe.compareAndSwapObject(lockFreeLinkedListNode, j, objC, removedG)) {
                    lockFreeLinkedListNode.d();
                    lockFreeLinkedListNode2.b(LockFreeLinkedListKt.a(lockFreeLinkedListNode._prev));
                    return true;
                }
                if (unsafe.getObjectVolatile(lockFreeLinkedListNode, j) != objC) {
                    break;
                }
                this = lockFreeLinkedListNode;
            }
            this = lockFreeLinkedListNode;
        }
    }

    public final Removed g() {
        Removed removed = (Removed) this.removedRef;
        if (removed != null) {
            return removed;
        }
        Removed removed2 = new Removed(this);
        c.lazySet(this, removed2);
        return removed2;
    }

    public final String toString() {
        return wq8.a(getClass()).getSimpleName() + '@' + hashCode();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode$CondAddOp;", "Lio/ktor/util/internal/AtomicOp;", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "Lio/ktor/util/internal/Node;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class CondAddOp extends AtomicOp<LockFreeLinkedListNode> {
        @Override // io.ktor.util.internal.AtomicOp
        public final void b(LockFreeLinkedListNode lockFreeLinkedListNode) {
        }
    }
}
