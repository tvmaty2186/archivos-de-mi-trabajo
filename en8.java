package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class en8 implements rj9, a01, g54 {
    public final /* synthetic */ rj9 a;

    public en8(b0 b0Var) {
        this.a = b0Var;
    }

    @Override // defpackage.g54
    public final gr3 a(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return e94.u(this, coroutineContext, i2, bufferOverflow);
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        return this.a.collect(ir3Var, continuation);
    }
}
