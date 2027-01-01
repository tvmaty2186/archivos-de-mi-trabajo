package kotlinx.coroutines.flow;

import defpackage.abc;
import defpackage.hx2;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r32;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ir3 {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ ir3 b;

    public d(hx2 hx2Var, Ref$ObjectRef ref$ObjectRef, ir3 ir3Var) {
        this.a = ref$ObjectRef;
        this.b = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
        if (continuation instanceof DistinctFlowImpl$collect$2$emit$1) {
            distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) continuation;
            int i2 = distinctFlowImpl$collect$2$emit$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                distinctFlowImpl$collect$2$emit$1.label = i2 - Integer.MIN_VALUE;
            } else {
                distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, continuation);
            }
        } else {
            distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, continuation);
        }
        Object obj2 = distinctFlowImpl$collect$2$emit$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = distinctFlowImpl$collect$2$emit$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            Ref$ObjectRef ref$ObjectRef = this.a;
            Object obj3 = ref$ObjectRef.element;
            if (obj3 != r32.f4007i && ((Boolean) abc.f.invoke(obj3, obj)).booleanValue()) {
                return Unit.a;
            }
            ref$ObjectRef.element = obj;
            distinctFlowImpl$collect$2$emit$1.label = 1;
            if (this.b.emit(obj, distinctFlowImpl$collect$2$emit$1) == coroutine_suspended) {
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
