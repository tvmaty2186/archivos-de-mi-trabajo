package defpackage;

import kotlin.Unit;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class yh5 extends d implements mj1 {
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh5(xh5 xh5Var) {
        super(true);
        boolean z = true;
        a0(xh5Var);
        c61 c61VarT = T();
        d61 d61Var = c61VarT instanceof d61 ? (d61) c61VarT : null;
        if (d61Var == null) {
            z = false;
            break;
        }
        d dVarN = d61Var.n();
        while (!dVarN.P()) {
            c61 c61VarT2 = dVarN.T();
            d61 d61Var2 = c61VarT2 instanceof d61 ? (d61) c61VarT2 : null;
            if (d61Var2 == null) {
                z = false;
                break;
            }
            dVarN = d61Var2.n();
        }
        this.e = z;
    }

    @Override // kotlinx.coroutines.d
    public final boolean P() {
        return this.e;
    }

    @Override // kotlinx.coroutines.d
    public final boolean R() {
        return true;
    }

    public final boolean x0() {
        return e0(Unit.a);
    }
}
