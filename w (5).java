package kotlinx.coroutines.flow;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class w implements ir3 {
    public final /* synthetic */ Function2 a;
    public final /* synthetic */ Ref$ObjectRef b;

    public w(Function2 function2, Ref$ObjectRef ref$ObjectRef) {
        this.a = function2;
        this.b = ref$ObjectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1;
        T t;
        if (continuation instanceof FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1) {
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1) continuation;
            int i2 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1(this, continuation);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1(this, continuation);
        }
        Object objInvoke = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label;
        if (i3 == 0) {
            kotlin.b.b(objInvoke);
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$0 = this;
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$1 = obj;
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label = 1;
            objInvoke = this.a.invoke(obj, flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1);
            if (objInvoke == coroutine_suspended) {
                t = obj;
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj2 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$1;
            this = (w) flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$0;
            kotlin.b.b(objInvoke);
            t = obj2;
        }
        t = obj;
        if (!((Boolean) objInvoke).booleanValue()) {
            return Unit.a;
        }
        this.b.element = t;
        throw new AbortFlowException(this);
    }
}
