package kotlinx.coroutines.flow;

import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class o implements gr3 {
    public final /* synthetic */ gr3 a;

    public o(gr3 gr3Var) {
        this.a = gr3Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 flowKt__LimitKt$take$$inlined$unsafeFlow$1$1;
        Object obj;
        if (continuation instanceof FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1) {
            flowKt__LimitKt$take$$inlined$unsafeFlow$1$1 = (FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1) continuation;
            int i2 = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$take$$inlined$unsafeFlow$1$1 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$take$$inlined$unsafeFlow$1$1 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1(this, continuation);
        }
        Object obj2 = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            Object obj3 = new Object();
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            try {
                gr3 gr3Var = this.a;
                p pVar = new p(ref$IntRef, ir3Var, obj3);
                flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.L$0 = obj3;
                flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label = 1;
                if (gr3Var.collect(pVar, flowKt__LimitKt$take$$inlined$unsafeFlow$1$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (AbortFlowException e) {
                e = e;
                obj = obj3;
                if (e.owner != obj) {
                    throw e;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.L$0;
            try {
                kotlin.b.b(obj2);
            } catch (AbortFlowException e2) {
                e = e2;
                if (e.owner != obj) {
                    throw e;
                }
            }
        }
        return Unit.a;
    }
}
