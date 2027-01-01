package defpackage;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tf6 implements kf6, w13 {
    public final wf6 a;
    public final /* synthetic */ yf6 b;

    public tf6(yf6 yf6Var, wf6 wf6Var) {
        this.b = yf6Var;
        this.a = wf6Var;
    }

    @Override // defpackage.kf6
    public final void B(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var, int i3) {
        Pair pairA = a(i2, xe6Var);
        if (pairA != null) {
            ((m5a) this.b.k).c(new rf6(this, pairA, ew5Var, xd6Var, i3));
        }
    }

    @Override // defpackage.kf6
    public final void C(int i2, xe6 xe6Var, xd6 xd6Var) {
        Pair pairA = a(i2, xe6Var);
        if (pairA != null) {
            ((m5a) this.b.k).c(new qf6(this, pairA, xd6Var, 0));
        }
    }

    public final Pair a(int i2, xe6 xe6Var) {
        xe6 xe6VarA;
        wf6 wf6Var = this.a;
        xe6 xe6Var2 = null;
        if (xe6Var != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= wf6Var.c.size()) {
                    xe6VarA = null;
                    break;
                }
                if (((xe6) wf6Var.c.get(i3)).d == xe6Var.d) {
                    Object obj = xe6Var.a;
                    Object obj2 = wf6Var.b;
                    int i4 = g18.k;
                    xe6VarA = xe6Var.a(Pair.create(obj2, obj));
                    break;
                }
                i3++;
            }
            if (xe6VarA == null) {
                return null;
            }
            xe6Var2 = xe6VarA;
        }
        return Pair.create(Integer.valueOf(i2 + wf6Var.d), xe6Var2);
    }

    @Override // defpackage.kf6
    public final void c(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var, IOException iOException, boolean z) {
        Pair pairA = a(i2, xe6Var);
        if (pairA != null) {
            ((m5a) this.b.k).c(new ff6(this, pairA, ew5Var, xd6Var, iOException, z, 1));
        }
    }

    @Override // defpackage.kf6
    public final void d(int i2, xe6 xe6Var, xd6 xd6Var) {
        Pair pairA = a(i2, xe6Var);
        if (pairA != null) {
            ((m5a) this.b.k).c(new qf6(this, pairA, xd6Var, 1));
        }
    }

    @Override // defpackage.kf6
    public final void e(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var) {
        Pair pairA = a(i2, xe6Var);
        if (pairA != null) {
            ((m5a) this.b.k).c(new sf6(this, pairA, ew5Var, xd6Var, 0));
        }
    }

    @Override // defpackage.kf6
    public final void x(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var) {
        Pair pairA = a(i2, xe6Var);
        if (pairA != null) {
            ((m5a) this.b.k).c(new sf6(this, pairA, ew5Var, xd6Var, 1));
        }
    }
}
