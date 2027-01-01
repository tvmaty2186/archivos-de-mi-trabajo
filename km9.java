package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class km9 {
    public static final km9 c = new km9(-1, -1);
    public final int a;
    public final int b;

    public km9(int i2, int i3) {
        jna.d((i2 == -1 || i2 >= 0) && (i3 == -1 || i3 >= 0));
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
        if (obj instanceof km9) {
            km9 km9Var = (km9) obj;
            if (this.a == km9Var.a && this.b == km9Var.b) {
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
