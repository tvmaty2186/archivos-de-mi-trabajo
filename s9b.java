package defpackage;

import androidx.recyclerview.widget.c0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s9b {
    public final hl9 a = new hl9(0);
    public final w06 b = new w06();

    public final void a(c0 c0Var, mp8 mp8Var) {
        hl9 hl9Var = this.a;
        q9b q9bVarA = (q9b) hl9Var.get(c0Var);
        if (q9bVarA == null) {
            q9bVarA = q9b.a();
            hl9Var.put(c0Var, q9bVarA);
        }
        q9bVarA.c = mp8Var;
        q9bVarA.a |= 8;
    }

    public final mp8 b(c0 c0Var, int i2) {
        q9b q9bVar;
        mp8 mp8Var;
        hl9 hl9Var = this.a;
        int iD = hl9Var.d(c0Var);
        if (iD >= 0 && (q9bVar = (q9b) hl9Var.k(iD)) != null) {
            int i3 = q9bVar.a;
            if ((i3 & i2) != 0) {
                int i4 = i3 & (~i2);
                q9bVar.a = i4;
                if (i2 == 4) {
                    mp8Var = q9bVar.b;
                } else if (i2 == 8) {
                    mp8Var = q9bVar.c;
                } else {
                    zg0.p("Must provide flag PRE or POST");
                }
                if ((i4 & 12) == 0) {
                    hl9Var.i(iD);
                    q9bVar.a = 0;
                    q9bVar.b = null;
                    q9bVar.c = null;
                    q9b.d.d(q9bVar);
                }
                return mp8Var;
            }
        }
        return null;
    }

    public final void c(c0 c0Var) {
        q9b q9bVar = (q9b) this.a.get(c0Var);
        if (q9bVar == null) {
            return;
        }
        q9bVar.a &= -2;
    }

    public final void d(c0 c0Var) {
        w06 w06Var = this.b;
        for (int iG = w06Var.g() - 1; iG >= 0; iG--) {
            if (c0Var == w06Var.h(iG)) {
                Object[] objArr = w06Var.c;
                Object obj = objArr[iG];
                Object obj2 = jx6.b;
                if (obj == obj2) {
                    break;
                }
                objArr[iG] = obj2;
                w06Var.a = true;
                break;
            }
        }
        q9b q9bVar = (q9b) this.a.remove(c0Var);
        if (q9bVar != null) {
            q9bVar.a = 0;
            q9bVar.b = null;
            q9bVar.c = null;
            q9b.d.d(q9bVar);
        }
    }
}
