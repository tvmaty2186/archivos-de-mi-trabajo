package kotlinx.coroutines.flow;

import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f implements gr3 {
    public final /* synthetic */ Iterable a;

    public f(List list) {
        this.a = list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1;
        Iterator it;
        if (continuation instanceof FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1) {
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1 = (FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1) continuation;
            int i2 = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1(this, continuation);
            }
        } else {
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1(this, continuation);
        }
        Object obj = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            it = this.a.iterator();
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.L$1;
            ir3Var = (ir3) flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.L$0;
            kotlin.b.b(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.L$0 = ir3Var;
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.L$1 = it;
            flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1.label = 1;
            if (ir3Var.emit(next, flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }
}
