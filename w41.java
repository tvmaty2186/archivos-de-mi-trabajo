package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w41 extends rr4 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final rr4[] f;

    public w41(String str, boolean z, boolean z2, String[] strArr, rr4[] rr4VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = rr4VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w41.class != obj.getClass()) {
            return false;
        }
        w41 w41Var = (w41) obj;
        return this.c == w41Var.c && this.d == w41Var.d && this.b.equals(w41Var.b) && Arrays.equals(this.e, w41Var.e) && Arrays.equals(this.f, w41Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
