package androidx.compose.runtime;

import android.view.Choreographer;
import defpackage.an6;
import defpackage.b46;
import defpackage.ki1;
import defpackage.lm;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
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
public final class g implements an6 {
    public static final g a = new g();
    public static final Choreographer b;

    static {
        pa2 pa2Var = ow2.a;
        b = (Choreographer) ki1.K(b46.a.e, new DefaultChoreographerFrameClock$choreographer$1(null));
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return kotlin.coroutines.f.fold(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.g gVar) {
        return kotlin.coroutines.f.get(this, gVar);
    }

    @Override // defpackage.an6
    public final Object i(Function1 function1, ContinuationImpl continuationImpl) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        zz0Var.v();
        final lm lmVar = new lm(zz0Var, function1);
        b.postFrameCallback(lmVar);
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.DefaultChoreographerFrameClock$withFrameNanos$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@Nullable Throwable th) {
                g.b.removeFrameCallback(lmVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }
        });
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objS;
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
