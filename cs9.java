package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cs9 implements Function2 {
    public final /* synthetic */ zz0 a;

    public cs9(zz0 zz0Var) {
        this.a = zz0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws DispatchException {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        Boolean bool2 = (Boolean) obj2;
        bool2.getClass();
        zz0 zz0Var = this.a;
        if (zz0Var.t() instanceof g67) {
            zz0Var.F(new Pair(bool, bool2), null);
        }
        return Unit.a;
    }
}
