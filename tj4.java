package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tj4 {
    public final String a;
    public final int b;
    public final double c;
    public final String d;

    public tj4(String str, String str2, int i2) {
        boolean z = true;
        if (i2 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z = false;
        }
        bxb.m(z);
        this.a = str;
        this.b = i2;
        this.d = str2;
        this.c = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tj4)) {
            return false;
        }
        tj4 tj4Var = (tj4) obj;
        return this.b == tj4Var.b && Double.compare(this.c, tj4Var.c) == 0 && Objects.equals(this.a, tj4Var.a) && Objects.equals(this.d, tj4Var.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), Double.valueOf(this.c), this.d);
    }

    public tj4(String str, double d) {
        this.a = str;
        this.b = 2;
        this.c = d;
        this.d = null;
    }
}
