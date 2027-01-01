package coil.util;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleObserver;
import defpackage.d;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qr5;
import defpackage.zz0;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, androidx.lifecycle.LifecycleObserver, d] */
    public static final Object a(qr5 qr5Var, ContinuationImpl continuationImpl) throws Throwable {
        Lifecycles$awaitStarted$1 lifecycles$awaitStarted$1;
        qr5 qr5Var2;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        qr5 qr5Var3;
        LifecycleObserver lifecycleObserver;
        LifecycleObserver lifecycleObserver2;
        if (continuationImpl instanceof Lifecycles$awaitStarted$1) {
            lifecycles$awaitStarted$1 = (Lifecycles$awaitStarted$1) continuationImpl;
            int i2 = lifecycles$awaitStarted$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lifecycles$awaitStarted$1.label = i2 - Integer.MIN_VALUE;
            } else {
                lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuationImpl);
            }
        } else {
            lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuationImpl);
        }
        Object obj = lifecycles$awaitStarted$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = lifecycles$awaitStarted$1.label;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) lifecycles$awaitStarted$1.L$1;
            qr5Var2 = (qr5) lifecycles$awaitStarted$1.L$0;
            try {
                kotlin.b.b(obj);
                qr5Var3 = qr5Var2;
                lifecycleObserver2 = (LifecycleObserver) ref$ObjectRef.element;
                if (lifecycleObserver2 != null) {
                    qr5Var3.c(lifecycleObserver2);
                }
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                lifecycleObserver = (LifecycleObserver) ref$ObjectRef.element;
                if (lifecycleObserver != null) {
                    qr5Var2.c(lifecycleObserver);
                }
                throw th;
            }
        }
        kotlin.b.b(obj);
        if (qr5Var.b().isAtLeast(Lifecycle$State.STARTED)) {
            return Unit.a;
        }
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        try {
            lifecycles$awaitStarted$1.L$0 = qr5Var;
            lifecycles$awaitStarted$1.L$1 = ref$ObjectRef2;
            lifecycles$awaitStarted$1.label = 1;
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(lifecycles$awaitStarted$1));
            zz0Var.v();
            ?? dVar = new d(zz0Var);
            ref$ObjectRef2.element = dVar;
            qr5Var.a(dVar);
            Object objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(lifecycles$awaitStarted$1);
            }
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
            qr5Var3 = qr5Var;
            ref$ObjectRef = ref$ObjectRef2;
            lifecycleObserver2 = (LifecycleObserver) ref$ObjectRef.element;
            if (lifecycleObserver2 != null) {
                qr5Var3.c(lifecycleObserver2);
            }
            return Unit.a;
        } catch (Throwable th3) {
            qr5Var2 = qr5Var;
            ref$ObjectRef = ref$ObjectRef2;
            th = th3;
            lifecycleObserver = (LifecycleObserver) ref$ObjectRef.element;
            if (lifecycleObserver != null) {
                qr5Var2.c(lifecycleObserver);
            }
            throw th;
        }
    }
}
