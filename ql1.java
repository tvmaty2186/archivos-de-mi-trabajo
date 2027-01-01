package defpackage;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ql1 implements kf6, w13 {
    public final Object a;
    public u13 b;
    public u13 c;
    public final /* synthetic */ tl1 d;

    public ql1(tl1 tl1Var, Object obj) {
        this.d = tl1Var;
        this.b = tl1Var.a(null);
        this.c = new u13(tl1Var.d.c, 0, null);
        this.a = obj;
    }

    @Override // defpackage.kf6
    public final void B(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var, int i3) {
        if (a(i2, xe6Var)) {
            u13 u13Var = this.b;
            xd6 xd6VarB = b(xd6Var, xe6Var);
            u13Var.getClass();
            u13Var.a(new ef6(u13Var, ew5Var, xd6VarB, i3));
        }
    }

    @Override // defpackage.kf6
    public final void C(int i2, xe6 xe6Var, xd6 xd6Var) {
        if (a(i2, xe6Var)) {
            u13 u13Var = this.b;
            xd6 xd6VarB = b(xd6Var, xe6Var);
            xe6 xe6Var2 = u13Var.b;
            xe6Var2.getClass();
            u13Var.a(new cd(u13Var, 11, xe6Var2, xd6VarB));
        }
    }

    public final boolean a(int i2, xe6 xe6Var) {
        xe6 xe6VarT;
        Object obj = this.a;
        tl1 tl1Var = this.d;
        if (xe6Var != null) {
            xe6VarT = tl1Var.t(obj, xe6Var);
            if (xe6VarT == null) {
                return false;
            }
        } else {
            xe6VarT = null;
        }
        int iV = tl1Var.v(obj, i2);
        u13 u13Var = this.b;
        if (u13Var.a != iV || !Objects.equals(u13Var.b, xe6VarT)) {
            this.b = new u13(tl1Var.c.c, iV, xe6VarT);
        }
        u13 u13Var2 = this.c;
        if (u13Var2.a == iV && Objects.equals(u13Var2.b, xe6VarT)) {
            return true;
        }
        this.c = new u13(tl1Var.d.c, iV, xe6VarT);
        return true;
    }

    public final xd6 b(xd6 xd6Var, xe6 xe6Var) {
        long j = xd6Var.f;
        tl1 tl1Var = this.d;
        Object obj = this.a;
        long jU = tl1Var.u(obj, j);
        long j2 = xd6Var.g;
        long jU2 = tl1Var.u(obj, j2);
        return (jU == j && jU2 == j2) ? xd6Var : new xd6(xd6Var.a, xd6Var.b, xd6Var.c, xd6Var.d, xd6Var.e, jU, jU2);
    }

    @Override // defpackage.kf6
    public final void c(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var, IOException iOException, boolean z) {
        if (a(i2, xe6Var)) {
            u13 u13Var = this.b;
            xd6 xd6VarB = b(xd6Var, xe6Var);
            u13Var.getClass();
            u13Var.a(new cf6(u13Var, ew5Var, xd6VarB, iOException, z));
        }
    }

    @Override // defpackage.kf6
    public final void d(int i2, xe6 xe6Var, xd6 xd6Var) {
        if (a(i2, xe6Var)) {
            u13 u13Var = this.b;
            xd6 xd6VarB = b(xd6Var, xe6Var);
            u13Var.getClass();
            u13Var.a(new hf6(0, u13Var, xd6VarB));
        }
    }

    @Override // defpackage.kf6
    public final void e(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var) {
        if (a(i2, xe6Var)) {
            u13 u13Var = this.b;
            xd6 xd6VarB = b(xd6Var, xe6Var);
            u13Var.getClass();
            u13Var.a(new gf6(u13Var, ew5Var, xd6VarB, 0));
        }
    }

    @Override // defpackage.kf6
    public final void x(int i2, xe6 xe6Var, ew5 ew5Var, xd6 xd6Var) {
        if (a(i2, xe6Var)) {
            u13 u13Var = this.b;
            xd6 xd6VarB = b(xd6Var, xe6Var);
            u13Var.getClass();
            u13Var.a(new gf6(u13Var, ew5Var, xd6VarB, 1));
        }
    }
}
