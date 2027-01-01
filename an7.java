package defpackage;

import java.util.ArrayDeque;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class an7 extends ns1 {
    public final iw2 b = new iw2();

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        coroutineContext.getClass();
        runnable.getClass();
        iw2 iw2Var = this.b;
        iw2Var.getClass();
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a.e;
        if (yg4Var.s(coroutineContext) || iw2Var.b || !iw2Var.a) {
            yg4Var.d(coroutineContext, new ld2(4, iw2Var, runnable));
        } else if (((ArrayDeque) iw2Var.d).offer(runnable)) {
            iw2Var.a();
        } else {
            j2b.h("cannot enqueue any more runnables");
        }
    }

    @Override // defpackage.ns1
    public final boolean s(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        pa2 pa2Var = ow2.a;
        if (b46.a.e.s(coroutineContext)) {
            return true;
        }
        iw2 iw2Var = this.b;
        return !(iw2Var.b || !iw2Var.a);
    }
}
