package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class n41 extends a {
    public final Function2 d;

    public /* synthetic */ n41(Function2 function2) {
        this(function2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public Object b(e88 e88Var, Continuation continuation) {
        Object objInvoke = this.d.invoke(e88Var, continuation);
        return objInvoke == m55.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.a;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public a c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new n41(this.d, coroutineContext, i2, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }

    public n41(Function2 function2, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(coroutineContext, i2, bufferOverflow);
        this.d = function2;
    }
}
