package defpackage;

import com.google.firebase.sessions.c;
import com.google.firebase.sessions.d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.z;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class bs3 implements gr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gr3 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bs3(gr3 gr3Var, Object obj, int i2) {
        this.a = i2;
        this.b = gr3Var;
        this.c = obj;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) throws Throwable {
        int i2 = this.a;
        Object obj = this.c;
        gr3 gr3Var = this.b;
        switch (i2) {
            case 0:
                Object objCollect = gr3Var.collect(new n(new Ref$BooleanRef(), ir3Var, (Function2) obj), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            case 1:
                Object objCollect2 = gr3Var.collect(new z(ir3Var, (Function2) obj), continuation);
                return objCollect2 == m55.getCOROUTINE_SUSPENDED() ? objCollect2 : Unit.a;
            default:
                Object objCollect3 = ((j) gr3Var).collect(new c(ir3Var, (d) obj), continuation);
                return objCollect3 == m55.getCOROUTINE_SUSPENDED() ? objCollect3 : Unit.a;
        }
    }
}
