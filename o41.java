package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.a;
import kotlinx.coroutines.flow.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class o41 extends b {
    public o41(gr3 gr3Var, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow, int i3) {
        super((i3 & 4) != 0 ? -3 : i2, gr3Var, (i3 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i3 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final a c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new o41(i2, this.d, coroutineContext, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final gr3 f() {
        return this.d;
    }

    @Override // kotlinx.coroutines.flow.internal.b
    public final Object h(ir3 ir3Var, Continuation continuation) {
        Object objCollect = this.d.collect(ir3Var, continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }
}
