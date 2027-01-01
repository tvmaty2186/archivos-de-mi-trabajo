package kotlinx.coroutines.flow;

import defpackage.b88;
import defpackage.e88;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n41;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b extends n41 {
    public final Function2 e;

    public /* synthetic */ b(Function2 function2) {
        this(function2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.n41, kotlinx.coroutines.flow.internal.a
    public final Object b(e88 e88Var, Continuation continuation) {
        CallbackFlowBuilder$collectTo$1 callbackFlowBuilder$collectTo$1;
        if (continuation instanceof CallbackFlowBuilder$collectTo$1) {
            callbackFlowBuilder$collectTo$1 = (CallbackFlowBuilder$collectTo$1) continuation;
            int i2 = callbackFlowBuilder$collectTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                callbackFlowBuilder$collectTo$1.label = i2 - Integer.MIN_VALUE;
            } else {
                callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, continuation);
            }
        } else {
            callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, continuation);
        }
        Object obj = callbackFlowBuilder$collectTo$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = callbackFlowBuilder$collectTo$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            callbackFlowBuilder$collectTo$1.L$0 = e88Var;
            callbackFlowBuilder$collectTo$1.label = 1;
            if (super.b(e88Var, callbackFlowBuilder$collectTo$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e88Var = (e88) callbackFlowBuilder$collectTo$1.L$0;
            kotlin.b.b(obj);
        }
        if (((b88) e88Var).f.g()) {
            return Unit.a;
        }
        j2b.h("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.n41, kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.a c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new b(this.e, coroutineContext, i2, bufferOverflow);
    }

    public b(Function2 function2, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(function2, coroutineContext, i2, bufferOverflow);
        this.e = function2;
    }
}
