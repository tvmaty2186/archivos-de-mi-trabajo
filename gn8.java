package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gn8 implements cv9, a01, g54 {
    public final /* synthetic */ cv9 a;

    public gn8(as6 as6Var) {
        this.a = as6Var;
    }

    @Override // defpackage.g54
    public final gr3 a(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return (((i2 < 0 || i2 >= 2) && i2 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? e94.u(this, coroutineContext, i2, bufferOverflow) : this;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        return this.a.collect(ir3Var, continuation);
    }

    @Override // defpackage.cv9
    public final Object getValue() {
        return this.a.getValue();
    }
}
