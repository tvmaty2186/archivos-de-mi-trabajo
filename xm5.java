package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xm5 {
    public final String a;
    public final String b;

    static {
        jya.J(0);
        jya.J(1);
    }

    public xm5(String str, String str2) {
        this.a = jya.P(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xm5.class == obj.getClass()) {
            xm5 xm5Var = (xm5) obj;
            if (Objects.equals(this.a, xm5Var.a) && Objects.equals(this.b, xm5Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
