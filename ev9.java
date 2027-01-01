package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ev9 extends b3 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.b3
    public final boolean a(a3 a3Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(abc.g);
        return true;
    }

    @Override // defpackage.b3
    public final Continuation[] b(a3 a3Var) {
        this.a.set(null);
        return lb0.b;
    }

    public final Object c(Continuation continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        if (!dv9.z(this.a, zz0Var)) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }
}
