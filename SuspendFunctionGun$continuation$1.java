package io.ktor.util.pipeline;

import defpackage.j2b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"io/ktor/util/pipeline/SuspendFunctionGun$continuation$1", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lio/ktor/util/CoroutineStackFrame;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SuspendFunctionGun$continuation$1 implements Continuation<Unit>, CoroutineStackFrame {
    public int a = Integer.MIN_VALUE;
    public final /* synthetic */ SuspendFunctionGun b;

    public SuspendFunctionGun$continuation$1(SuspendFunctionGun suspendFunctionGun) {
        this.b = suspendFunctionGun;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation;
        int i2 = this.a;
        SuspendFunctionGun suspendFunctionGun = this.b;
        if (i2 == Integer.MIN_VALUE) {
            this.a = suspendFunctionGun.f;
        }
        int i3 = this.a;
        if (i3 < 0) {
            this.a = Integer.MIN_VALUE;
            continuation = null;
        } else {
            try {
                continuation = suspendFunctionGun.e[i3];
                if (continuation == null) {
                    continuation = StackWalkingFailedFrame.a;
                } else {
                    this.a = i3 - 1;
                }
            } catch (Throwable unused) {
                continuation = StackWalkingFailedFrame.a;
            }
        }
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        SuspendFunctionGun suspendFunctionGun = this.b;
        Continuation[] continuationArr = suspendFunctionGun.e;
        int i2 = suspendFunctionGun.f;
        Continuation continuation = continuationArr[i2];
        if (continuation != this && continuation != null) {
            return continuation.getContext();
        }
        int i3 = i2 - 1;
        while (i3 >= 0) {
            int i4 = i3 - 1;
            Continuation continuation2 = continuationArr[i3];
            if (continuation2 != this && continuation2 != null) {
                return continuation2.getContext();
            }
            i3 = i4;
        }
        j2b.h("Not started");
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        boolean zM812isFailureimpl = Result.m812isFailureimpl(obj);
        SuspendFunctionGun suspendFunctionGun = this.b;
        if (!zM812isFailureimpl) {
            suspendFunctionGun.h(false);
            return;
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj);
        thM809exceptionOrNullimpl.getClass();
        suspendFunctionGun.i(Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl)));
    }
}
