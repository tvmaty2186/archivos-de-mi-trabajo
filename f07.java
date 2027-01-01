package defpackage;

import io.bidmachine.util.taskmanager.coroutine.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f07 extends tz0 {
    public final /* synthetic */ i07 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f07(i07 i07Var) {
        super(0);
        this.c = i07Var;
    }

    @Override // defpackage.tz0
    public final void c() {
        h8a h8aVar;
        i07 i07Var = this.c;
        AtomicBoolean atomicBoolean = i07Var.n;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        f07 f07Var = i07Var.r;
        if (f07Var != null) {
            a aVar = i07.v;
            aVar.getClass();
            aVar.c(f07Var, true);
        }
        i07Var.r = null;
        io.bidmachine.util.network.a aVar2 = i07Var.q;
        if (aVar2 != null && (h8aVar = i07Var.p) != null) {
            ((dh0) h8aVar).c(aVar2, true);
        }
        i07Var.p = null;
        i07Var.q = null;
        i07Var.s = null;
        i07.u.b(new zo6(i07Var, 9));
    }
}
