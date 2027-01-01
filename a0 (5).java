package kotlinx.coroutines.flow;

import defpackage.gr3;
import defpackage.ir3;
import defpackage.m55;
import defpackage.ss;
import defpackage.u44;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a0 implements gr3 {
    public final /* synthetic */ gr3 a;
    public final /* synthetic */ gr3 b;
    public final /* synthetic */ u44 c;

    public a0(gr3 gr3Var, gr3 gr3Var2, u44 u44Var) {
        this.a = gr3Var;
        this.b = gr3Var2;
        this.c = u44Var;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        Object objA = kotlinx.coroutines.flow.internal.g.a(new gr3[]{this.a, this.b}, ss.c, new FlowKt__ZipKt$combine$1$1(this.c, null), ir3Var, continuation);
        return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
    }
}
