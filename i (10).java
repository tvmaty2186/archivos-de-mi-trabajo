package kotlinx.coroutines.flow.internal;

import defpackage.ir3;
import defpackage.m55;
import defpackage.tba;
import defpackage.te6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements ir3 {
    public final CoroutineContext a;
    public final Object b;
    public final Function2 c;

    public i(ir3 ir3Var, CoroutineContext coroutineContext) {
        this.a = coroutineContext;
        this.b = tba.b(coroutineContext);
        this.c = new UndispatchedContextCollector$emitRef$1(ir3Var, null);
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        Object objL0 = te6.L0(this.a, obj, this.b, this.c, continuation);
        return objL0 == m55.getCOROUTINE_SUSPENDED() ? objL0 : Unit.a;
    }
}
