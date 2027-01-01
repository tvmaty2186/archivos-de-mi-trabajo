package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gs6 implements xz0, elb {
    public final zz0 a;
    public final /* synthetic */ a b;

    public gs6(a aVar, zz0 zz0Var) {
        this.b = aVar;
        this.a = zz0Var;
    }

    @Override // defpackage.xz0
    public final boolean a(Throwable th) {
        return this.a.a(th);
    }

    @Override // defpackage.elb
    public final void c(ca9 ca9Var, int i2) {
        this.a.c(ca9Var, i2);
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.a.e;
    }

    @Override // defpackage.xz0
    public final boolean isActive() {
        return this.a.t() instanceof g67;
    }

    @Override // defpackage.xz0
    public final void q(Object obj) throws DispatchException {
        this.a.q(obj);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }

    @Override // defpackage.xz0
    public final ra2 u(Object obj, u44 u44Var) {
        a aVar = this.b;
        fe feVar = new fe(6, aVar, this);
        ra2 ra2VarJ = this.a.J((Unit) obj, feVar);
        if (ra2VarJ != null) {
            a.j.set(aVar, null);
        }
        return ra2VarJ;
    }

    @Override // defpackage.xz0
    public final void w(Object obj, u44 u44Var) throws DispatchException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a.j;
        a aVar = this.b;
        atomicReferenceFieldUpdater.set(aVar, null);
        nd4 nd4Var = new nd4(aVar, this);
        this.a.F((Unit) obj, nd4Var);
    }
}
