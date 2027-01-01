package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class kra extends u69 {
    public final ThreadLocal g;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public kra(Continuation continuation, CoroutineContext coroutineContext) {
        lra lraVar = lra.a;
        super(continuation, coroutineContext.get(lraVar) == null ? coroutineContext.plus(lraVar) : coroutineContext);
        this.g = new ThreadLocal();
        if (continuation.getContext().get(d.o9) instanceof ns1) {
            return;
        }
        Object objC = tba.c(coroutineContext, null);
        tba.a(coroutineContext, objC);
        C0(coroutineContext, objC);
    }

    public final boolean A0() {
        boolean z = this.threadLocalIsSet && this.g.get() == null;
        this.g.remove();
        return !z;
    }

    public final void B0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.g.get();
            if (pair != null) {
                tba.a((CoroutineContext) pair.component1(), pair.component2());
            }
            this.g.remove();
        }
    }

    public final void C0(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.g.set(new Pair(coroutineContext, obj));
    }

    @Override // defpackage.u69, kotlinx.coroutines.d
    public final void z(Object obj) {
        B0();
        Object objC = r32.C(obj);
        Continuation continuation = this.f;
        CoroutineContext context = continuation.getContext();
        Object objC2 = tba.c(context, null);
        kra kraVarC = objC2 != tba.a ? ks1.c(continuation, context, objC2) : null;
        try {
            continuation.resumeWith(objC);
            Unit unit = Unit.a;
        } finally {
            if (kraVarC == null || kraVarC.A0()) {
                tba.a(context, objC2);
            }
        }
    }

    @Override // defpackage.u69
    public final void z0() {
        B0();
    }
}
