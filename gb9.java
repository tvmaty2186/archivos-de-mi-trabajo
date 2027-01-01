package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gb9 implements ir3 {
    public final fb9 a;

    public gb9(e88 e88Var) {
        this.a = e88Var;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        Object objX = this.a.x(obj, continuation);
        return objX == m55.getCOROUTINE_SUSPENDED() ? objX : Unit.a;
    }
}
