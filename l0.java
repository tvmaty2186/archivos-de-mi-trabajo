package defpackage;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 extends d implements Continuation, ws1 {
    public final CoroutineContext e;

    public l0(CoroutineContext coroutineContext, boolean z) {
        super(z);
        a0((xh5) coroutineContext.get(xj6.f4567h));
        this.e = coroutineContext.plus(this);
    }

    @Override // kotlinx.coroutines.d
    public final String H() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlinx.coroutines.d
    public final void X(CompletionHandlerException completionHandlerException) {
        te6.j0(this.e, completionHandlerException);
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.e;
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return this.e;
    }

    @Override // kotlinx.coroutines.d
    public final void l0(Object obj) {
        if (!(obj instanceof sj1)) {
            y0(obj);
            return;
        }
        sj1 sj1Var = (sj1) obj;
        x0(sj1Var.a(), sj1Var.a);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj);
        if (thM809exceptionOrNullimpl != null) {
            obj = new sj1(thM809exceptionOrNullimpl);
        }
        Object objF0 = f0(obj);
        if (objF0 == ki1.e) {
            return;
        }
        z(objF0);
    }

    public void y0(Object obj) {
    }

    public void x0(boolean z, Throwable th) {
    }
}
