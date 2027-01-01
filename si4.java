package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class si4 extends lo1 {
    public lo1[] u0 = new lo1[4];
    public int v0 = 0;

    @Override // defpackage.lo1
    public void h(lo1 lo1Var, HashMap map) {
        super.h(lo1Var, map);
        si4 si4Var = (si4) lo1Var;
        this.v0 = 0;
        int i2 = si4Var.v0;
        for (int i3 = 0; i3 < i2; i3++) {
            r0((lo1) map.get(si4Var.u0[i3]));
        }
    }

    public final void r0(lo1 lo1Var) {
        if (lo1Var == this || lo1Var == null) {
            return;
        }
        int i2 = this.v0 + 1;
        lo1[] lo1VarArr = this.u0;
        if (i2 > lo1VarArr.length) {
            this.u0 = (lo1[]) Arrays.copyOf(lo1VarArr, lo1VarArr.length * 2);
        }
        lo1[] lo1VarArr2 = this.u0;
        int i3 = this.v0;
        lo1VarArr2[i3] = lo1Var;
        this.v0 = i3 + 1;
    }

    public final void s0(int i2, asb asbVar, ArrayList arrayList) {
        for (int i3 = 0; i3 < this.v0; i3++) {
            lo1 lo1Var = this.u0[i3];
            ArrayList arrayList2 = asbVar.a;
            if (!arrayList2.contains(lo1Var)) {
                arrayList2.add(lo1Var);
            }
        }
        for (int i4 = 0; i4 < this.v0; i4++) {
            bxb.x(this.u0[i4], i2, arrayList, asbVar);
        }
    }

    public void t0() {
    }
}
