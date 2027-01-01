package androidx.work.impl;

import androidx.work.DirectExecutor;
import defpackage.dea;
import defpackage.gv5;
import defpackage.m55;
import defpackage.vy5;
import defpackage.zu5;
import defpackage.zz0;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static final String a = vy5.e("WorkerWrapper");

    public static final Object a(final zu5 zu5Var, final gv5 gv5Var, SuspendLambda suspendLambda) throws Throwable {
        Object obj;
        try {
            boolean z = false;
            if (!zu5Var.isDone()) {
                zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(suspendLambda));
                zz0Var.v();
                zu5Var.addListener(new dea(zu5Var, zz0Var, 0), DirectExecutor.INSTANCE);
                zz0Var.y(new Function1<Throwable, Unit>() { // from class: androidx.work.impl.WorkerWrapperKt$awaitWithin$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(Throwable th) {
                        if (th instanceof WorkerStoppedException) {
                            gv5Var.stop(((WorkerStoppedException) th).getReason());
                        }
                        zu5Var.cancel(false);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return Unit.a;
                    }
                });
                Object objS = zz0Var.s();
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(suspendLambda);
                }
                return objS;
            }
            while (true) {
                try {
                    obj = zu5Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            return obj;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            cause.getClass();
            throw cause;
        }
    }
}
