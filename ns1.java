package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;
import kotlin.coroutines.c;
import kotlin.coroutines.d;
import kotlin.coroutines.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ns1 extends a implements d {
    public static final ms1 a = new ms1(d.o9, new ls1(0));

    public ns1() {
        super(d.o9);
    }

    public abstract void d(CoroutineContext coroutineContext, Runnable runnable);

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        return c.get(this, gVar);
    }

    public ns1 h0(int i2) {
        abc.r(i2);
        return new ns5(this, i2);
    }

    @Override // kotlin.coroutines.d
    public final Continuation interceptContinuation(Continuation continuation) {
        return new kw2(this, continuation);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        return c.minusKey(this, gVar);
    }

    public void n(CoroutineContext coroutineContext, Runnable runnable) {
        xz8.K(this, coroutineContext, runnable);
    }

    @Override // kotlin.coroutines.d
    public final void releaseInterceptedContinuation(Continuation continuation) {
        continuation.getClass();
        kw2 kw2Var = (kw2) continuation;
        kw2Var.j();
        zz0 zz0VarL = kw2Var.l();
        if (zz0VarL != null) {
            zz0VarL.m();
        }
    }

    public boolean s(CoroutineContext coroutineContext) {
        return !(this instanceof jra);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + r32.p(this);
    }
}
