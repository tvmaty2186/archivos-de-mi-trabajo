package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b01 implements a01 {
    public final f a;

    public b01(f fVar) {
        this.a = fVar;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        Object objCollect = this.a.collect(new c(ir3Var), continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }
}
