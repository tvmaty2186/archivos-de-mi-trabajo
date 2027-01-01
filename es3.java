package defpackage;

import androidx.room.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.t;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class es3 implements gr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gr3 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ es3(a01 a01Var, Object obj, int i2) {
        this.a = i2;
        this.b = a01Var;
        this.c = obj;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) throws Throwable {
        int i2 = this.a;
        Object obj = this.c;
        gr3 gr3Var = this.b;
        switch (i2) {
            case 0:
                Object objCollect = ((x39) gr3Var).collect(new t(ir3Var, (Function2) obj), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            default:
                Object objCollect2 = gr3Var.collect(new c(ir3Var, (String[]) obj), continuation);
                return objCollect2 == m55.getCOROUTINE_SUSPENDED() ? objCollect2 : Unit.a;
        }
    }
}
