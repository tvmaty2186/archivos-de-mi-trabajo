package kotlinx.coroutines.flow.internal;

import defpackage.abc;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.m55;
import defpackage.u44;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {
    public final u44 e;

    public d(u44 u44Var, gr3 gr3Var, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(i2, gr3Var, coroutineContext, bufferOverflow);
        this.e = u44Var;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final a c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new d(this.e, this.d, coroutineContext, i2, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.b
    public final Object h(ir3 ir3Var, Continuation continuation) {
        Object objV = abc.v(new ChannelFlowTransformLatest$flowCollect$3(this, ir3Var, null), continuation);
        return objV == m55.getCOROUTINE_SUSPENDED() ? objV : Unit.a;
    }
}
