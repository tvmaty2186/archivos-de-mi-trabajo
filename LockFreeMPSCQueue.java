package io.ktor.network.selector;

import defpackage.cy5;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueue;", "", "E", "<init>", "()V", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LockFreeMPSCQueue<E> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(LockFreeMPSCQueue.class, Object.class, "curRef");
    public static final /* synthetic */ long b = cy5.a.objectFieldOffset(LockFreeMPSCQueue.class.getDeclaredField("curRef"));

    @NotNull
    private volatile /* synthetic */ Object curRef = new LockFreeMPSCQueueCore(8);

    public final boolean a() {
        return ((LockFreeMPSCQueueCore) this.curRef).b();
    }

    public final Object b() {
        LockFreeMPSCQueue<E> lockFreeMPSCQueue;
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) this.curRef;
            Object objD = lockFreeMPSCQueueCore.d();
            if (objD != LockFreeMPSCQueueCore.g) {
                return objD;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            LockFreeMPSCQueueCore lockFreeMPSCQueueCoreC = lockFreeMPSCQueueCore.c();
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = cy5.a;
                long j = b;
                lockFreeMPSCQueue = this;
                if (unsafe.compareAndSwapObject(lockFreeMPSCQueue, j, lockFreeMPSCQueueCore, lockFreeMPSCQueueCoreC) || unsafe.getObjectVolatile(lockFreeMPSCQueue, j) != lockFreeMPSCQueueCore) {
                    break;
                }
                this = lockFreeMPSCQueue;
            }
            this = lockFreeMPSCQueue;
        }
    }
}
