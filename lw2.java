package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutinesInternalError;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lw2 extends c8a {
    public int c;

    public lw2(int i2) {
        super(0L, false);
        this.c = i2;
    }

    public abstract Continuation e();

    public Throwable f(Object obj) {
        sj1 sj1Var = obj instanceof sj1 ? (sj1) obj : null;
        if (sj1Var != null) {
            return sj1Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        te6.j0(e().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation continuationE = e();
            continuationE.getClass();
            kw2 kw2Var = (kw2) continuationE;
            Continuation continuation = kw2Var.e;
            Object obj = kw2Var.g;
            CoroutineContext context = continuation.getContext();
            Object objC = tba.c(context, obj);
            xh5 xh5Var = null;
            kra kraVarC = objC != tba.a ? ks1.c(continuation, context, objC) : null;
            try {
                CoroutineContext context2 = continuation.getContext();
                Object objI = i();
                Throwable thF = f(objI);
                if (thF == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        xh5Var = (xh5) context2.get(xj6.f4567h);
                    }
                }
                if (xh5Var != null && !xh5Var.isActive()) {
                    CancellationException cancellationExceptionZ = xh5Var.Z();
                    d(cancellationExceptionZ);
                    px8 px8Var = Result.Companion;
                    continuation.resumeWith(Result.m806constructorimpl(b.a(cancellationExceptionZ)));
                } else if (thF != null) {
                    px8 px8Var2 = Result.Companion;
                    continuation.resumeWith(Result.m806constructorimpl(new Result.Failure(thF)));
                } else {
                    px8 px8Var3 = Result.Companion;
                    continuation.resumeWith(Result.m806constructorimpl(g(objI)));
                }
                Unit unit = Unit.a;
            } finally {
                if (kraVarC == null || kraVarC.A0()) {
                    tba.a(context, objC);
                }
            }
        } catch (DispatchException e) {
            te6.j0(e().getContext(), e.getCause());
        } catch (Throwable th) {
            h(th);
        }
    }

    public void d(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
