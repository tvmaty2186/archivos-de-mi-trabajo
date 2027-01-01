package defpackage;

import androidx.compose.animation.core.e;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fja {
    public final ah6 a;
    public final String b;
    public ve9 c;
    public final /* synthetic */ e d;

    public fja(e eVar, ah6 ah6Var, String str) {
        ah6Var.getClass();
        str.getClass();
        this.d = eVar;
        this.a = ah6Var;
        this.b = str;
    }

    public final ve9 a(Function1 function1, Function1 function2) {
        function1.getClass();
        ve9 ve9Var = this.c;
        e eVar = this.d;
        if (ve9Var == null) {
            Object objInvoke = function2.invoke(eVar.b());
            Object objInvoke2 = function2.invoke(eVar.b());
            ah6 ah6Var = this.a;
            ah6Var.getClass();
            lja ljaVar = new lja(eVar, objInvoke, sa2.K((lo) ((Function1) ah6Var.b).invoke(objInvoke2)), this.a, this.b);
            ve9Var = new ve9(this, ljaVar, function1, function2);
            this.c = ve9Var;
            eVar.f109h.add(ljaVar);
        }
        ve9Var.d = function2;
        ve9Var.c = function1;
        ve9Var.f0(eVar.c());
        return ve9Var;
    }
}
