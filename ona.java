package defpackage;

import androidx.compose.material.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ona {
    public final xaa a;
    public final xaa b;
    public final xaa c;
    public final xaa d;
    public final xaa e;
    public final xaa f;
    public final xaa g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xaa f3825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xaa f3826i;
    public final xaa j;
    public final xaa k;
    public final xaa l;
    public final xaa m;

    public ona(int i2, xaa xaaVar) {
        xaa xaaVar2;
        xaa xaaVar3;
        pv3 pv3Var = pv3.c;
        xaa xaaVar4 = new xaa(0L, ju1.A(96), pv3Var, null, null, ju1.z(-1.5d), null, null, 0L, 262009);
        xaa xaaVar5 = new xaa(0L, ju1.A(60), pv3Var, null, null, ju1.z(-0.5d), null, null, 0L, 262009);
        pv3 pv3Var2 = pv3.d;
        xaa xaaVar6 = new xaa(0L, ju1.A(48), pv3Var2, null, null, ju1.A(0), null, null, 0L, 262009);
        xaa xaaVar7 = new xaa(0L, ju1.A(34), pv3Var2, null, null, ju1.z(0.25d), null, null, 0L, 262009);
        xaa xaaVar8 = new xaa(0L, ju1.A(24), pv3Var2, null, null, ju1.A(0), null, null, 0L, 262009);
        pv3 pv3Var3 = pv3.e;
        xaa xaaVar9 = new xaa(0L, ju1.A(20), pv3Var3, null, null, ju1.z(0.15d), null, null, 0L, 262009);
        xaa xaaVar10 = new xaa(0L, ju1.A(16), pv3Var2, null, null, ju1.z(0.15d), null, null, 0L, 262009);
        xaa xaaVar11 = new xaa(0L, ju1.A(14), pv3Var3, null, null, ju1.z(0.1d), null, null, 0L, 262009);
        if ((i2 & 512) != 0) {
            xaaVar2 = xaaVar10;
            xaaVar3 = new xaa(0L, ju1.A(16), pv3Var2, null, null, ju1.z(0.5d), null, null, 0L, 262009);
        } else {
            xaaVar2 = xaaVar10;
            xaaVar3 = xaaVar;
        }
        xaa xaaVar12 = xaaVar3;
        xaa xaaVar13 = new xaa(0L, ju1.A(14), pv3Var2, null, null, ju1.z(0.25d), null, null, 0L, 262009);
        xaa xaaVar14 = new xaa(0L, ju1.A(14), pv3Var3, null, null, ju1.z(1.25d), null, null, 0L, 262009);
        xaa xaaVar15 = new xaa(0L, ju1.A(12), pv3Var2, null, null, ju1.z(0.4d), null, null, 0L, 262009);
        xaa xaaVar16 = new xaa(0L, ju1.A(10), pv3Var2, null, null, ju1.z(1.5d), null, null, 0L, 262009);
        d82 d82Var = uu3.a;
        xaa xaaVarA = k.a(xaaVar4, d82Var);
        xaa xaaVarA2 = k.a(xaaVar5, d82Var);
        xaa xaaVarA3 = k.a(xaaVar6, d82Var);
        xaa xaaVarA4 = k.a(xaaVar7, d82Var);
        xaa xaaVarA5 = k.a(xaaVar8, d82Var);
        xaa xaaVarA6 = k.a(xaaVar9, d82Var);
        xaa xaaVarA7 = k.a(xaaVar2, d82Var);
        xaa xaaVarA8 = k.a(xaaVar11, d82Var);
        xaa xaaVarA9 = k.a(xaaVar12, d82Var);
        xaa xaaVarA10 = k.a(xaaVar13, d82Var);
        xaa xaaVarA11 = k.a(xaaVar14, d82Var);
        xaa xaaVarA12 = k.a(xaaVar15, d82Var);
        xaa xaaVarA13 = k.a(xaaVar16, d82Var);
        this.a = xaaVarA;
        this.b = xaaVarA2;
        this.c = xaaVarA3;
        this.d = xaaVarA4;
        this.e = xaaVarA5;
        this.f = xaaVarA6;
        this.g = xaaVarA7;
        this.f3825h = xaaVarA8;
        this.f3826i = xaaVarA9;
        this.j = xaaVarA10;
        this.k = xaaVarA11;
        this.l = xaaVarA12;
        this.m = xaaVarA13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ona)) {
            return false;
        }
        ona onaVar = (ona) obj;
        return Intrinsics.b(this.a, onaVar.a) && Intrinsics.b(this.b, onaVar.b) && Intrinsics.b(this.c, onaVar.c) && Intrinsics.b(this.d, onaVar.d) && Intrinsics.b(this.e, onaVar.e) && Intrinsics.b(this.f, onaVar.f) && Intrinsics.b(this.g, onaVar.g) && Intrinsics.b(this.f3825h, onaVar.f3825h) && Intrinsics.b(this.f3826i, onaVar.f3826i) && Intrinsics.b(this.j, onaVar.j) && Intrinsics.b(this.k, onaVar.k) && Intrinsics.b(this.l, onaVar.l) && Intrinsics.b(this.m, onaVar.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.f3826i.hashCode() + ((this.f3825h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Typography(h1=" + this.a + ", h2=" + this.b + ", h3=" + this.c + ", h4=" + this.d + ", h5=" + this.e + ", h6=" + this.f + ", subtitle1=" + this.g + ", subtitle2=" + this.f3825h + ", body1=" + this.f3826i + ", body2=" + this.j + ", button=" + this.k + ", caption=" + this.l + ", overline=" + this.m + ')';
    }
}
