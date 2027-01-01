package kotlinx.coroutines;

import defpackage.dx2;
import defpackage.e94;
import defpackage.fi5;
import defpackage.gx2;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.o52;
import defpackage.qda;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.xz8;
import defpackage.yh5;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static yh5 a() {
        return new yh5(null);
    }

    public static final void b(String str, Throwable th, xh5 xh5Var) {
        xh5Var.h(e94.a(str, th));
    }

    public static void c(CoroutineContext coroutineContext) {
        xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
        if (xh5Var != null) {
            xh5Var.h(null);
        }
    }

    public static void d(CoroutineContext coroutineContext) {
        Sequence sequenceU;
        xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
        if (xh5Var == null || (sequenceU = xh5Var.U()) == null) {
            return;
        }
        Iterator it = sequenceU.iterator();
        while (it.hasNext()) {
            ((xh5) it.next()).h(null);
        }
    }

    public static final void e(CoroutineContext coroutineContext) {
        xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
        if (xh5Var != null && !xh5Var.isActive()) {
            throw xh5Var.Z();
        }
    }

    public static final xh5 f(CoroutineContext coroutineContext) {
        xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
        if (xh5Var != null) {
            return xh5Var;
        }
        o52.g(coroutineContext, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static dx2 g(xh5 xh5Var, fi5 fi5Var) {
        return xh5Var instanceof d ? ((d) xh5Var).b0(true, fi5Var) : xh5Var.Y(fi5Var.p(), true, new JobKt__JobKt$invokeOnCompletion$1(fi5Var));
    }

    public static final boolean h(CoroutineContext coroutineContext) {
        xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
        if (xh5Var != null) {
            return xh5Var.isActive();
        }
        return true;
    }

    public static final Object i(qda qdaVar, Function2 function2) {
        g(qdaVar, new gx2(l8c.k(qdaVar.f.getContext()).c(qdaVar.g, qdaVar, qdaVar.e)));
        return xz8.N(qdaVar, false, qdaVar, function2);
    }

    public static final Object j(long j, Function2 function2, ContinuationImpl continuationImpl) {
        if (j <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objI = i(new qda(j, continuationImpl), function2);
        if (objI == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, qda] */
    public static final Object k(long j, Function2 function2, Continuation continuation) {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        if (continuation instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) continuation;
            int i2 = timeoutKt$withTimeoutOrNull$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.label = i2 - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuation);
            }
        } else {
            timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuation);
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = timeoutKt$withTimeoutOrNull$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (j > 0) {
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                try {
                    timeoutKt$withTimeoutOrNull$1.L$0 = function2;
                    timeoutKt$withTimeoutOrNull$1.L$1 = ref$ObjectRef2;
                    timeoutKt$withTimeoutOrNull$1.J$0 = j;
                    timeoutKt$withTimeoutOrNull$1.label = 1;
                    ?? qdaVar = new qda(j, timeoutKt$withTimeoutOrNull$1);
                    ref$ObjectRef2.element = qdaVar;
                    Object objI = i(qdaVar, function2);
                    if (objI == m55.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(timeoutKt$withTimeoutOrNull$1);
                    }
                    return objI == coroutine_suspended ? coroutine_suspended : objI;
                } catch (TimeoutCancellationException e) {
                    e = e;
                    ref$ObjectRef = ref$ObjectRef2;
                }
            }
            return null;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ref$ObjectRef = (Ref$ObjectRef) timeoutKt$withTimeoutOrNull$1.L$1;
        try {
            kotlin.b.b(obj);
            return obj;
        } catch (TimeoutCancellationException e2) {
            e = e2;
        }
        if (e.coroutine != ref$ObjectRef.element) {
            throw e;
        }
        return null;
    }

    public static final Object l(long j, Function2 function2, ContinuationImpl continuationImpl) {
        return k(l8c.y(j), function2, continuationImpl);
    }
}
