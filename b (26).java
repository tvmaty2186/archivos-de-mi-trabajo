package kotlinx.coroutines.flow.internal;

import defpackage.dr1;
import defpackage.e88;
import defpackage.gb9;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.ks1;
import defpackage.m55;
import defpackage.tba;
import defpackage.te6;
import defpackage.xo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends a {
    public final gr3 d;

    public b(int i2, gr3 gr3Var, CoroutineContext coroutineContext, BufferOverflow bufferOverflow) {
        super(coroutineContext, i2, bufferOverflow);
        this.d = gr3Var;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final Object b(e88 e88Var, Continuation continuation) {
        Object objH = h(new gb9(e88Var), continuation);
        return objH == m55.getCOROUTINE_SUSPENDED() ? objH : Unit.a;
    }

    @Override // kotlinx.coroutines.flow.internal.a, defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        if (this.b == -3) {
            CoroutineContext context = continuation.getContext();
            Boolean bool = Boolean.FALSE;
            xo xoVar = new xo(16);
            CoroutineContext coroutineContext = this.a;
            CoroutineContext coroutineContextPlus = !((Boolean) coroutineContext.fold(bool, xoVar)).booleanValue() ? context.plus(coroutineContext) : ks1.a(context, coroutineContext, false);
            if (Intrinsics.b(coroutineContextPlus, context)) {
                Object objH = h(ir3Var, continuation);
                return objH == m55.getCOROUTINE_SUSPENDED() ? objH : Unit.a;
            }
            dr1 dr1Var = kotlin.coroutines.d.o9;
            if (Intrinsics.b(coroutineContextPlus.get(dr1Var), context.get(dr1Var))) {
                Object objL0 = te6.L0(coroutineContextPlus, te6.K(ir3Var, continuation.getContext()), tba.b(coroutineContextPlus), new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), continuation);
                return objL0 == m55.getCOROUTINE_SUSPENDED() ? objL0 : Unit.a;
            }
        }
        Object objCollect = super.collect(ir3Var, continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }

    public abstract Object h(ir3 ir3Var, Continuation continuation);

    @Override // kotlinx.coroutines.flow.internal.a
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
