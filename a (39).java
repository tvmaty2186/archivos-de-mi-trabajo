package kotlinx.coroutines;

import defpackage.j2b;
import defpackage.r32;
import defpackage.u69;
import defpackage.xz8;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends u69 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(a.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.u69, kotlinx.coroutines.d
    public final void y(Object obj) throws DispatchException {
        z(obj);
    }

    @Override // defpackage.u69, kotlinx.coroutines.d
    public final void z(Object obj) throws DispatchException {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = g;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 != 0) {
                if (i2 != 1) {
                    j2b.h("Already resumed");
                    return;
                } else {
                    xz8.J(r32.C(obj), IntrinsicsKt__IntrinsicsJvmKt.intercepted(this.f));
                    return;
                }
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
