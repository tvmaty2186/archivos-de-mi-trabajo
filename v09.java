package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v09 implements zg9 {
    public final is1 a;
    public final is1 b;
    public final is1 c;
    public final is1 d;

    public v09(is1 is1Var, is1 is1Var2, is1 is1Var3, is1 is1Var4) {
        this.a = is1Var;
        this.b = is1Var2;
        this.c = is1Var3;
        this.d = is1Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v09)) {
            return false;
        }
        v09 v09Var = (v09) obj;
        return this.a.equals(v09Var.a) && this.b.equals(v09Var.b) && this.c.equals(v09Var.c) && this.d.equals(v09Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    @Override // defpackage.zg9
    public final jx6 l(long j, LayoutDirection layoutDirection, xe2 xe2Var) {
        layoutDirection.getClass();
        xe2Var.getClass();
        float fA = this.a.a(j, xe2Var);
        float fA2 = this.b.a(j, xe2Var);
        float fA3 = this.c.a(j, xe2Var);
        float fA4 = this.d.a(j, xe2Var);
        float fC = mm9.c(j);
        float f = fA + fA4;
        if (f > fC) {
            float f2 = fC / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new yh7(gf8.b(vc7.b, j));
        }
        bp8 bp8VarB = gf8.b(vc7.b, j);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f5 = layoutDirection == layoutDirection2 ? fA : fA2;
        long jB = e94.b(f5, f5);
        if (layoutDirection == layoutDirection2) {
            fA = fA2;
        }
        long jB2 = e94.b(fA, fA);
        float f6 = layoutDirection == layoutDirection2 ? fA3 : fA4;
        long jB3 = e94.b(f6, f6);
        if (layoutDirection != layoutDirection2) {
            fA4 = fA3;
        }
        return new zh7(new o09(bp8VarB.a, bp8VarB.b, bp8VarB.c, bp8VarB.d, jB, jB2, jB3, e94.b(fA4, fA4)));
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ')';
    }
}
