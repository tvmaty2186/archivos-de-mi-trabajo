package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class u69 extends l0 implements CoroutineStackFrame {
    public final Continuation f;

    public u69(Continuation continuation, CoroutineContext coroutineContext) {
        super(coroutineContext, true);
        this.f = continuation;
    }

    @Override // kotlinx.coroutines.d
    public final boolean c0() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.d
    public void y(Object obj) throws DispatchException {
        xz8.J(r32.C(obj), IntrinsicsKt__IntrinsicsJvmKt.intercepted(this.f));
    }

    @Override // kotlinx.coroutines.d
    public void z(Object obj) {
        this.f.resumeWith(r32.C(obj));
    }

    public void z0() {
    }
}
