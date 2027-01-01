package defpackage;

import com.newleaf.app.android.victor.login.email.v2.d;
import com.newleaf.app.android.victor.rewards.bindemail.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bm0 implements gr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;
    public final /* synthetic */ Function2 c;

    public /* synthetic */ bm0(g gVar, Function2 function2, int i2) {
        this.a = i2;
        this.b = gVar;
        this.c = function2;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) throws Throwable {
        int i2 = this.a;
        Function2 function2 = this.c;
        g gVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = gVar.collect(new c(ir3Var, function2), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            case 1:
                Object objCollect2 = gVar.collect(new d(ir3Var, function2), continuation);
                return objCollect2 == m55.getCOROUTINE_SUSPENDED() ? objCollect2 : Unit.a;
            default:
                Object objCollect3 = gVar.collect(new com.newleaf.app.android.victor.login.email.c(ir3Var, function2), continuation);
                return objCollect3 == m55.getCOROUTINE_SUSPENDED() ? objCollect3 : Unit.a;
        }
    }
}
