package kotlinx.coroutines.flow;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.l57;
import defpackage.m55;
import defpackage.rj9;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class h0 implements rj9 {
    public final rj9 a;
    public final Function2 b;

    public h0(rj9 rj9Var, Function2 function2) {
        this.a = rj9Var;
        this.b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        SubscribedSharedFlow$collect$1 subscribedSharedFlow$collect$1;
        if (continuation instanceof SubscribedSharedFlow$collect$1) {
            subscribedSharedFlow$collect$1 = (SubscribedSharedFlow$collect$1) continuation;
            int i2 = subscribedSharedFlow$collect$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                subscribedSharedFlow$collect$1.label = i2 - Integer.MIN_VALUE;
            } else {
                subscribedSharedFlow$collect$1 = new SubscribedSharedFlow$collect$1(this, continuation);
            }
        } else {
            subscribedSharedFlow$collect$1 = new SubscribedSharedFlow$collect$1(this, continuation);
        }
        Object obj = subscribedSharedFlow$collect$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = subscribedSharedFlow$collect$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            g0 g0Var = new g0(ir3Var, this.b);
            subscribedSharedFlow$collect$1.label = 1;
            if (this.a.collect(g0Var, subscribedSharedFlow$collect$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        l57.j();
        return null;
    }
}
