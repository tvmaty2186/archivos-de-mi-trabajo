package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class lm9 {
    public static final lm9 c = new lm9(-1, -1);
    public final int a;
    public final int b;

    static {
        new lm9(0, 0);
    }

    public lm9(int i2, int i3) {
        bxb.h((i2 == -1 || i2 >= 0) && (i3 == -1 || i3 >= 0));
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof lm9) {
            lm9 lm9Var = (lm9) obj;
            if (this.a == lm9Var.a && this.b == lm9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.a;
        int i3 = i2 << 16;
        return this.b ^ ((i2 >>> 16) | i3);
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
