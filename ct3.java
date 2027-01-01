package defpackage;

import androidx.room.coroutines.b;
import androidx.work.impl.WorkDatabase_Impl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ct3 implements gr3 {
    public final /* synthetic */ gr3 a;
    public final /* synthetic */ WorkDatabase_Impl b;
    public final /* synthetic */ op0 c;

    public ct3(gr3 gr3Var, WorkDatabase_Impl workDatabase_Impl, op0 op0Var) {
        this.a = gr3Var;
        this.b = workDatabase_Impl;
        this.c = op0Var;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        Object objCollect = this.a.collect(new b(ir3Var, this.b, this.c), continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }
}
