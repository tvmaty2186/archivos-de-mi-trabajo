package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.channels.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b88 extends l0 implements e88, m41 {
    public final a f;

    public b88(CoroutineContext coroutineContext, a aVar) {
        super(coroutineContext, true);
        this.f = aVar;
    }

    @Override // kotlinx.coroutines.d
    public final void E(CancellationException cancellationException) {
        this.f.i(true, cancellationException);
        D(cancellationException);
    }

    @Override // defpackage.fb9
    public final void e(Function1 function1) {
        this.f.e(function1);
    }

    @Override // defpackage.fb9
    public final Object f(Object obj) {
        return this.f.f(obj);
    }

    @Override // defpackage.fb9
    public final boolean g() {
        return this.f.g();
    }

    @Override // kotlinx.coroutines.d, defpackage.xh5
    public final void h(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(H(), null, this);
        }
        E(cancellationException);
    }

    @Override // defpackage.m41
    public final et0 iterator() {
        a aVar = this.f;
        aVar.getClass();
        return new et0(aVar);
    }

    @Override // defpackage.m41
    public final Object j(ContinuationImpl continuationImpl) {
        a aVar = this.f;
        aVar.getClass();
        return a.H(aVar, continuationImpl);
    }

    @Override // defpackage.m41
    public final Object l() {
        return this.f.l();
    }

    @Override // defpackage.m41
    public final Object o(Continuation continuation) {
        a aVar = this.f;
        aVar.getClass();
        Object objI = a.I(aVar, (ContinuationImpl) continuation);
        m55.getCOROUTINE_SUSPENDED();
        return objI;
    }

    @Override // defpackage.m41
    public final boolean t() {
        return this.f.t();
    }

    @Override // defpackage.fb9
    public final boolean v(Throwable th) {
        return this.f.i(false, th);
    }

    @Override // defpackage.fb9
    public final Object x(Object obj, Continuation continuation) {
        return this.f.x(obj, continuation);
    }

    @Override // defpackage.l0
    public final void x0(boolean z, Throwable th) {
        if (this.f.i(false, th) || z) {
            return;
        }
        te6.j0(this.e, th);
    }

    @Override // defpackage.l0
    public final void y0(Object obj) {
        this.f.v(null);
    }
}
