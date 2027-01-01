package androidx.compose.runtime;

import defpackage.an6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.xz0;
import defpackage.yn5;
import defpackage.zz0;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements an6 {
    public final an6 a;
    public final yn5 b = new yn5();

    public j(an6 an6Var) {
        this.a = an6Var;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return kotlin.coroutines.f.fold(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.g gVar) {
        return kotlin.coroutines.f.get(this, gVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.an6
    public final Object i(Function1 function1, ContinuationImpl continuationImpl) {
        PausableMonotonicFrameClock$withFrameNanos$1 pausableMonotonicFrameClock$withFrameNanos$1;
        boolean z;
        Object objS;
        if (continuationImpl instanceof PausableMonotonicFrameClock$withFrameNanos$1) {
            pausableMonotonicFrameClock$withFrameNanos$1 = (PausableMonotonicFrameClock$withFrameNanos$1) continuationImpl;
            int i2 = pausableMonotonicFrameClock$withFrameNanos$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pausableMonotonicFrameClock$withFrameNanos$1.label = i2 - Integer.MIN_VALUE;
            } else {
                pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, continuationImpl);
            }
        } else {
            pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, continuationImpl);
        }
        Object obj = pausableMonotonicFrameClock$withFrameNanos$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = pausableMonotonicFrameClock$withFrameNanos$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            final yn5 yn5Var = this.b;
            pausableMonotonicFrameClock$withFrameNanos$1.L$0 = this;
            pausableMonotonicFrameClock$withFrameNanos$1.L$1 = function1;
            pausableMonotonicFrameClock$withFrameNanos$1.label = 1;
            synchronized (yn5Var.a) {
                z = yn5Var.d;
            }
            if (z) {
                objS = Unit.a;
            } else {
                final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(pausableMonotonicFrameClock$withFrameNanos$1));
                zz0Var.v();
                synchronized (yn5Var.a) {
                    yn5Var.b.add(zz0Var);
                }
                zz0Var.y(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Latch$await$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@Nullable Throwable th) {
                        yn5 yn5Var2 = yn5Var;
                        Object obj2 = yn5Var2.a;
                        xz0 xz0Var = zz0Var;
                        synchronized (obj2) {
                            yn5Var2.b.remove(xz0Var);
                            Unit unit = Unit.a;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return Unit.a;
                    }
                });
                objS = zz0Var.s();
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(pausableMonotonicFrameClock$withFrameNanos$1);
                }
                if (objS != m55.getCOROUTINE_SUSPENDED()) {
                    objS = Unit.a;
                }
            }
            if (objS != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = (Function1) pausableMonotonicFrameClock$withFrameNanos$1.L$1;
        this = (j) pausableMonotonicFrameClock$withFrameNanos$1.L$0;
        kotlin.b.b(obj);
        an6 an6Var = this.a;
        pausableMonotonicFrameClock$withFrameNanos$1.L$0 = null;
        pausableMonotonicFrameClock$withFrameNanos$1.L$1 = null;
        pausableMonotonicFrameClock$withFrameNanos$1.label = 2;
        Object objI = an6Var.i(function1, pausableMonotonicFrameClock$withFrameNanos$1);
        return objI == coroutine_suspended ? coroutine_suspended : objI;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(kotlin.coroutines.g gVar) {
        return kotlin.coroutines.f.minusKey(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return kotlin.coroutines.f.plus(this, coroutineContext);
    }
}
