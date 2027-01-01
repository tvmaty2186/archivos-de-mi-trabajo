package defpackage;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lr6 implements kr6 {
    public final b0 a = e94.d(0, 16, BufferOverflow.DROP_OLDEST, 1);

    public final Object a(e35 e35Var, ContinuationImpl continuationImpl) throws Throwable {
        Object objEmit = this.a.emit(e35Var, continuationImpl);
        return objEmit == m55.getCOROUTINE_SUSPENDED() ? objEmit : Unit.a;
    }
}
