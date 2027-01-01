package kotlinx.coroutines.flow.internal;

import defpackage.b88;
import defpackage.e88;
import defpackage.gb9;
import defpackage.gr3;
import defpackage.ki1;
import defpackage.ks1;
import defpackage.r32;
import defpackage.ws1;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class e extends a {
    public final Iterable d;

    public /* synthetic */ e(Iterable iterable) {
        this(iterable, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final Object b(e88 e88Var, Continuation continuation) {
        gb9 gb9Var = new gb9(e88Var);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ki1.C(e88Var, null, null, new ChannelLimitedFlowMerge$collectTo$2$1((gr3) it.next(), gb9Var, null), 3);
        }
        return Unit.a;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final a c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new e(this.d, coroutineContext, i2, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final b88 g(ws1 ws1Var) {
        ChannelFlow$collectToFun$1 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(this, null);
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        b88 b88Var = new b88(ks1.b(ws1Var, this.a), r32.a(this.b, 4, bufferOverflow));
        coroutineStart.invoke(channelFlow$collectToFun$1, b88Var, b88Var);
        return b88Var;
    }

    public e(Iterable iterable, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(coroutineContext, i2, bufferOverflow);
        this.d = iterable;
    }
}
