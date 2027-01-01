package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class hx2 implements gr3 {
    public final gr3 a;

    public hx2(gr3 gr3Var) {
        this.a = gr3Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, ra2] */
    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = r32.f4007i;
        Object objCollect = this.a.collect(new d(this, ref$ObjectRef, ir3Var), continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }
}
