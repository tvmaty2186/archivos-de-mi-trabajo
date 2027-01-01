package defpackage;

import androidx.compose.foundation.interaction.a;
import androidx.compose.runtime.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f72 implements gx4 {
    public static final f72 b = new f72(0);
    public static final f72 c = new f72(1);
    public final /* synthetic */ int a;

    public /* synthetic */ f72(int i2) {
        this.a = i2;
    }

    @Override // defpackage.gx4
    public final hx4 a(f35 f35Var, d dVar) {
        int i2 = this.a;
        f35Var.getClass();
        switch (i2) {
            case 0:
                dVar.O(1683566979);
                zr6 zr6VarC = a.c(f35Var, dVar);
                zr6 zr6VarB = a.b(f35Var, dVar);
                zr6 zr6VarA = a.a(f35Var, dVar);
                dVar.O(1157296644);
                boolean zE = dVar.e(f35Var);
                Object objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new e72(zr6VarC, zr6VarB, zr6VarA);
                    dVar.V(objF);
                }
                dVar.p(false);
                e72 e72Var = (e72) objF;
                dVar.p(false);
                return e72Var;
            default:
                dVar.O(285654452);
                kl4 kl4Var = kl4.c;
                dVar.p(false);
                return kl4Var;
        }
    }
}
