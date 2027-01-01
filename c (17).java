package kotlinx.coroutines.flow;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c implements ir3 {
    public final /* synthetic */ ir3 a;

    public c(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        CancellableFlowImpl$collect$2$emit$1 cancellableFlowImpl$collect$2$emit$1;
        if (continuation instanceof CancellableFlowImpl$collect$2$emit$1) {
            cancellableFlowImpl$collect$2$emit$1 = (CancellableFlowImpl$collect$2$emit$1) continuation;
            int i2 = cancellableFlowImpl$collect$2$emit$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cancellableFlowImpl$collect$2$emit$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cancellableFlowImpl$collect$2$emit$1 = new CancellableFlowImpl$collect$2$emit$1(this, continuation);
            }
        } else {
            cancellableFlowImpl$collect$2$emit$1 = new CancellableFlowImpl$collect$2$emit$1(this, continuation);
        }
        Object obj2 = cancellableFlowImpl$collect$2$emit$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cancellableFlowImpl$collect$2$emit$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            kotlinx.coroutines.c.e(cancellableFlowImpl$collect$2$emit$1.getContext());
            cancellableFlowImpl$collect$2$emit$1.label = 1;
            if (this.a.emit(obj, cancellableFlowImpl$collect$2$emit$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}
