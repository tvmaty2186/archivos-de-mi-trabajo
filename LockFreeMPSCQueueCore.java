package io.ktor.network.selector;

import defpackage.cy5;
import defpackage.j2b;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore;", "", "E", "Placeholder", "Companion", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class LockFreeMPSCQueueCore<E> {
    public final int a;
    public final int b;
    public final AtomicReferenceArray c;

    @NotNull
    private volatile /* synthetic */ Object nextRef = null;

    @NotNull
    private volatile /* synthetic */ long stateRef = 0;
    public static final Companion d = new Companion(0);
    public static final LockFreeMPSCQueueCore$Companion$REMOVE_FROZEN$1 g = new Object() { // from class: io.ktor.network.selector.LockFreeMPSCQueueCore$Companion$REMOVE_FROZEN$1
        public final String toString() {
            return "REMOVE_FROZEN";
        }
    };
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, Object.class, "nextRef");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ long f3305h = cy5.a.objectFieldOffset(LockFreeMPSCQueueCore.class.getDeclaredField("nextRef"));
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, "stateRef");

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore$Placeholder;", "", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Placeholder {
    }

    public LockFreeMPSCQueueCore(int i2) {
        this.a = i2;
        int i3 = i2 - 1;
        this.b = i3;
        this.c = new AtomicReferenceArray(i2);
        if (i3 > 1073741823) {
            j2b.h("Check failed.");
            throw null;
        }
        if ((i2 & i3) == 0) {
            return;
        }
        j2b.h("Check failed.");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LockFreeMPSCQueueCore a(long j) {
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore;
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore2 = (LockFreeMPSCQueueCore) this.nextRef;
            if (lockFreeMPSCQueueCore2 != null) {
                return lockFreeMPSCQueueCore2;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore3 = new LockFreeMPSCQueueCore(this.a * 2);
            int i2 = (int) (1073741823 & j);
            int i3 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i4 = this.b;
                int i5 = i2 & i4;
                if (i5 == (i4 & i3)) {
                    break;
                }
                AtomicReferenceArray atomicReferenceArray = lockFreeMPSCQueueCore3.c;
                int i6 = lockFreeMPSCQueueCore3.b & i2;
                Object placeholder = this.c.get(i5);
                if (placeholder == null) {
                    placeholder = new Placeholder();
                }
                atomicReferenceArray.set(i6, placeholder);
                i2++;
            }
            d.getClass();
            lockFreeMPSCQueueCore3.stateRef = (-1152921504606846977L) & j;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = cy5.a;
                long j2 = f3305h;
                lockFreeMPSCQueueCore = this;
                if (unsafe.compareAndSwapObject(lockFreeMPSCQueueCore, j2, (Object) null, lockFreeMPSCQueueCore3) || unsafe.getObjectVolatile(lockFreeMPSCQueueCore, j2) != null) {
                    break;
                }
                this = lockFreeMPSCQueueCore;
            }
            this = lockFreeMPSCQueueCore;
        }
    }

    public final boolean b() {
        long j = this.stateRef;
        return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
    }

    public final LockFreeMPSCQueueCore c() {
        long j;
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore;
        while (true) {
            j = this.stateRef;
            if ((j & 1152921504606846976L) != 0) {
                lockFreeMPSCQueueCore = this;
                break;
            }
            long j2 = j | 1152921504606846976L;
            lockFreeMPSCQueueCore = this;
            if (f.compareAndSet(lockFreeMPSCQueueCore, j, j2)) {
                j = j2;
                break;
            }
            this = lockFreeMPSCQueueCore;
        }
        return lockFreeMPSCQueueCore.a(j);
    }

    public final Object d() {
        Object obj;
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCoreC = this;
        long j = lockFreeMPSCQueueCoreC.stateRef;
        if ((j & 1152921504606846976L) != 0) {
            return g;
        }
        int i2 = (int) (j & 1073741823);
        int i3 = lockFreeMPSCQueueCoreC.b;
        int i4 = ((int) ((1152921503533105152L & j) >> 30)) & i3;
        int i5 = i3 & i2;
        if (i4 == i5 || (obj = lockFreeMPSCQueueCoreC.c.get(i5)) == null || (obj instanceof Placeholder)) {
            return null;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        d.getClass();
        long j2 = (i2 + 1) & 1073741823;
        if (atomicLongFieldUpdater.compareAndSet(lockFreeMPSCQueueCoreC, j, (j & (-1073741824)) | j2)) {
            lockFreeMPSCQueueCoreC.c.set(lockFreeMPSCQueueCoreC.b & i2, null);
            return obj;
        }
        while (true) {
            long j3 = lockFreeMPSCQueueCoreC.stateRef;
            int i6 = (int) (j3 & 1073741823);
            if (i6 != i2) {
                j2b.h("This queue can have only one consumer");
                return null;
            }
            if ((j3 & 1152921504606846976L) != 0) {
                lockFreeMPSCQueueCoreC = lockFreeMPSCQueueCoreC.c();
            } else {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f;
                d.getClass();
                LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = lockFreeMPSCQueueCoreC;
                if (atomicLongFieldUpdater2.compareAndSet(lockFreeMPSCQueueCore, j3, (j3 & (-1073741824)) | j2)) {
                    lockFreeMPSCQueueCore.c.set(i6 & lockFreeMPSCQueueCore.b, null);
                    lockFreeMPSCQueueCoreC = null;
                } else {
                    lockFreeMPSCQueueCoreC = lockFreeMPSCQueueCore;
                }
            }
            if (lockFreeMPSCQueueCoreC == null) {
                return obj;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore$Companion;", "", "<init>", "()V", "", "INITIAL_CAPACITY", "I", "CAPACITY_BITS", "MAX_CAPACITY_MASK", "HEAD_SHIFT", "", "HEAD_MASK", "J", "TAIL_SHIFT", "TAIL_MASK", "FROZEN_SHIFT", "FROZEN_MASK", "CLOSED_SHIFT", "CLOSED_MASK", "REMOVE_FROZEN", "Ljava/lang/Object;", "ADD_SUCCESS", "ADD_FROZEN", "ADD_CLOSED", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
