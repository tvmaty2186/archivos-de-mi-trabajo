package kotlinx.coroutines.flow;

import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements gr3 {
    public final /* synthetic */ h a;
    public final /* synthetic */ Function2 b;

    public q(h hVar, Function2 function2) {
        this.a = hVar;
        this.b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1;
        r rVar;
        if (continuation instanceof FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) {
            flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 = (FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) continuation;
            int i2 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 = new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 = new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1(this, continuation);
        }
        Object obj = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            h hVar = this.a;
            r rVar2 = new r(ir3Var, this.b);
            try {
                flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.L$0 = rVar2;
                flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.label = 1;
                if (hVar.collect(rVar2, flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (AbortFlowException e) {
                e = e;
                rVar = rVar2;
                if (e.owner == rVar) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.getContext());
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rVar = (r) flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.L$0;
            try {
                kotlin.b.b(obj);
            } catch (AbortFlowException e2) {
                e = e2;
                if (e.owner == rVar) {
                    throw e;
                }
                kotlinx.coroutines.c.e(flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.getContext());
            }
        }
        return Unit.a;
    }
}
