package kotlinx.coroutines.flow;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class s implements ir3 {
    public final /* synthetic */ u44 a;
    public final /* synthetic */ ir3 b;

    public s(u44 u44Var, ir3 ir3Var) {
        this.a = u44Var;
        this.b = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1 flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1;
        if (continuation instanceof FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1) {
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1 = (FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1) continuation;
            int i2 = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1 = new FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1 = new FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1(this, continuation);
        }
        Object objInvoke = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.label;
        if (i3 == 0) {
            kotlin.b.b(objInvoke);
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.L$0 = this;
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.label = 1;
            objInvoke = this.a.invoke(this.b, obj, flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (s) flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.L$0;
            kotlin.b.b(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            return Unit.a;
        }
        throw new AbortFlowException(this);
    }
}
