package kotlinx.coroutines.sync;

import defpackage.abc;
import defpackage.cy5;
import defpackage.ed6;
import defpackage.gs6;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r32;
import defpackage.rv;
import defpackage.zg0;
import defpackage.zz0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b implements Mutex {
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long k = cy5.a.objectFieldOffset(a.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public a(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : rv.c;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final Object a(Continuation continuation) {
        if (h()) {
            return Unit.a;
        }
        zz0 zz0VarZ = abc.z(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        try {
            gs6 gs6Var = new gs6(this, zz0VarZ);
            while (true) {
                int andDecrement = b.g.getAndDecrement(this);
                if (andDecrement <= this.a) {
                    if (andDecrement > 0) {
                        gs6Var.w(Unit.a, this.b);
                        break;
                    }
                    if (d(gs6Var)) {
                        break;
                    }
                }
            }
            Object objS = zz0VarZ.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (objS != m55.getCOROUTINE_SUSPENDED()) {
                objS = Unit.a;
            }
            return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
        } catch (Throwable th) {
            zz0VarZ.D();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final void b(Object obj) {
        while (g()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, k);
            if (objectVolatile != rv.c) {
                if (objectVolatile != obj && obj != null) {
                    ed6.h("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                } else if (ij6.C(atomicReferenceFieldUpdater, this, objectVolatile)) {
                    e();
                    return;
                }
            }
        }
        j2b.h("This mutex is not locked");
    }

    public final boolean g() {
        return Math.max(b.g.get(this), 0) == 0;
    }

    public final boolean h() {
        int i2 = i();
        if (i2 == 0) {
            return true;
        }
        if (i2 == 1) {
            return false;
        }
        if (i2 != 2) {
            j2b.h("unexpected");
            return false;
        }
        zg0.u("This mutex is already locked by the specified owner: null");
        return false;
    }

    public final int i() {
        int i2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b.g;
            int i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = this.a;
            if (i3 > i4) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i4) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i4));
            } else {
                if (i3 <= 0) {
                    return 1;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 - 1)) {
                    j.getClass();
                    cy5.a.putObjectVolatile(this, k, (Object) null);
                    return 0;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(r32.p(this));
        sb.append("[isLocked=");
        sb.append(g());
        sb.append(",owner=");
        j.getClass();
        sb.append(cy5.a.getObjectVolatile(this, k));
        sb.append(']');
        return sb.toString();
    }
}
