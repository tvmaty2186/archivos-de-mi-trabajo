package io.ktor.util.pipeline;

import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.u44;
import defpackage.xla;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/util/pipeline/SuspendFunctionGun;", "", "TSubject", "TContext", "Lio/ktor/util/pipeline/PipelineContext;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SuspendFunctionGun<TSubject, TContext> extends PipelineContext<TSubject, TContext> {
    public final List b;
    public final SuspendFunctionGun$continuation$1 c;
    public Object d;
    public final Continuation[] e;
    public int f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendFunctionGun(Object obj, Object obj2, List list) {
        super(obj2);
        obj.getClass();
        obj2.getClass();
        list.getClass();
        this.b = list;
        this.c = new SuspendFunctionGun$continuation$1(this);
        this.d = obj;
        this.e = new Continuation[list.size()];
        this.f = -1;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object a(Object obj, ContinuationImpl continuationImpl) {
        this.g = 0;
        if (this.b.size() == 0) {
            return obj;
        }
        obj.getClass();
        this.d = obj;
        if (this.f < 0) {
            return f(continuationImpl);
        }
        j2b.h("Already started");
        return null;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final void b() {
        this.g = this.b.size();
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Object getD() {
        return this.d;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object f(Continuation continuation) {
        Object coroutine_suspended;
        if (this.g == this.b.size()) {
            coroutine_suspended = this.d;
        } else {
            Continuation continuationIntercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation);
            continuationIntercepted.getClass();
            int i2 = this.f + 1;
            this.f = i2;
            Continuation[] continuationArr = this.e;
            continuationArr[i2] = continuationIntercepted;
            if (h(true)) {
                int i3 = this.f;
                if (i3 < 0) {
                    j2b.h("No more continuations to resume");
                    return null;
                }
                this.f = i3 - 1;
                continuationArr[i3] = null;
                coroutine_suspended = this.d;
            } else {
                coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            }
        }
        if (coroutine_suspended == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object g(Object obj, Continuation continuation) {
        obj.getClass();
        this.d = obj;
        return f(continuation);
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return this.c.getContext();
    }

    public final boolean h(boolean z) {
        u44 u44Var;
        Object obj;
        SuspendFunctionGun$continuation$1 suspendFunctionGun$continuation$1;
        do {
            int i2 = this.g;
            List list = this.b;
            if (i2 == list.size()) {
                if (z) {
                    return true;
                }
                px8 px8Var = Result.Companion;
                i(Result.m806constructorimpl(this.d));
                return false;
            }
            this.g = i2 + 1;
            u44Var = (u44) list.get(i2);
            try {
                obj = this.d;
                suspendFunctionGun$continuation$1 = this.c;
                u44Var.getClass();
                obj.getClass();
                suspendFunctionGun$continuation$1.getClass();
                xla.e(3, u44Var);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                i(Result.m806constructorimpl(new Result.Failure(th)));
                return false;
            }
        } while (u44Var.invoke(this, obj, suspendFunctionGun$continuation$1) != m55.getCOROUTINE_SUSPENDED());
        return false;
    }

    public final void i(Object obj) {
        int i2 = this.f;
        if (i2 < 0) {
            j2b.h("No more continuations to resume");
            return;
        }
        Continuation[] continuationArr = this.e;
        Continuation continuation = continuationArr[i2];
        continuation.getClass();
        int i3 = this.f;
        this.f = i3 - 1;
        continuationArr[i3] = null;
        if (!Result.m812isFailureimpl(obj)) {
            continuation.resumeWith(obj);
            return;
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj);
        thM809exceptionOrNullimpl.getClass();
        try {
            thM809exceptionOrNullimpl.getCause();
        } catch (Throwable unused) {
        }
        px8 px8Var = Result.Companion;
        continuation.resumeWith(Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl)));
    }
}
