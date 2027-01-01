package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t70 extends ru1 {
    public final List a;
    public final nu1 b;
    public final fu1 c;
    public final ou1 d;
    public final List e;

    public t70(List list, x70 x70Var, fu1 fu1Var, z70 z70Var, List list2) {
        this.a = list;
        this.b = x70Var;
        this.c = fu1Var;
        this.d = z70Var;
        this.e = list2;
    }

    @Override // defpackage.ru1
    public final fu1 b() {
        return this.c;
    }

    @Override // defpackage.ru1
    public final List c() {
        return this.e;
    }

    @Override // defpackage.ru1
    public final nu1 d() {
        return this.b;
    }

    @Override // defpackage.ru1
    public final ou1 e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ru1) {
            ru1 ru1Var = (ru1) obj;
            List list = this.a;
            if (list != null ? list.equals(((t70) ru1Var).a) : ((t70) ru1Var).a == null) {
                nu1 nu1Var = this.b;
                if (nu1Var != null ? nu1Var.equals(((t70) ru1Var).b) : ((t70) ru1Var).b == null) {
                    fu1 fu1Var = this.c;
                    if (fu1Var != null ? fu1Var.equals(((t70) ru1Var).c) : ((t70) ru1Var).c == null) {
                        t70 t70Var = (t70) ru1Var;
                        if (this.d.equals(t70Var.d) && this.e.equals(t70Var.e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.ru1
    public final List f() {
        return this.a;
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        nu1 nu1Var = this.b;
        int iHashCode2 = (iHashCode ^ (nu1Var == null ? 0 : nu1Var.hashCode())) * 1000003;
        fu1 fu1Var = this.c;
        return this.e.hashCode() ^ (((((fu1Var != null ? fu1Var.hashCode() : 0) ^ iHashCode2) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Execution{threads=");
        sb.append(this.a);
        sb.append(", exception=");
        sb.append(this.b);
        sb.append(", appExitInfo=");
        sb.append(this.c);
        sb.append(", signal=");
        sb.append(this.d);
        sb.append(", binaries=");
        return dv9.m(sb, this.e, "}");
    }
}
