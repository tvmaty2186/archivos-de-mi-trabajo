package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x70 extends nu1 {
    public final String a;
    public final String b;
    public final List c;
    public final nu1 d;
    public final int e;

    public x70(String str, String str2, List list, nu1 nu1Var, int i2) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = nu1Var;
        this.e = i2;
    }

    @Override // defpackage.nu1
    public final nu1 b() {
        return this.d;
    }

    @Override // defpackage.nu1
    public final List c() {
        return this.c;
    }

    @Override // defpackage.nu1
    public final int d() {
        return this.e;
    }

    @Override // defpackage.nu1
    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nu1) {
            x70 x70Var = (x70) ((nu1) obj);
            if (this.a.equals(x70Var.a)) {
                String str = x70Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(x70Var.c)) {
                        nu1 nu1Var = x70Var.d;
                        nu1 nu1Var2 = this.d;
                        if (nu1Var2 != null ? nu1Var2.equals(nu1Var) : nu1Var == null) {
                            if (this.e == x70Var.e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.nu1
    public final String f() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        nu1 nu1Var = this.d;
        return this.e ^ ((iHashCode2 ^ (nu1Var != null ? nu1Var.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return js1.k(sb, "}", this.e);
    }
}
