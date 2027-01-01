package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class u55 extends fi5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4262i = AtomicIntegerFieldUpdater.newUpdater(u55.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f4263h;

    public u55(Function1 function1) {
        this.f4263h = function1;
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return true;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) {
        if (f4262i.compareAndSet(this, 0, 1)) {
            this.f4263h.invoke(th);
        }
    }
}
