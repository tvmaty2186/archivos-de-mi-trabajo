package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e53 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public e53(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e53)) {
            return false;
        }
        e53 e53Var = (e53) obj;
        return Float.compare(this.a, e53Var.a) == 0 && Float.compare(this.b, e53Var.b) == 0 && Float.compare(this.c, e53Var.c) == 0 && Float.compare(this.d, e53Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + js1.a(this.c, js1.a(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "EdgeInsets(top=" + this.a + ", right=" + this.b + ", bottom=" + this.c + ", left=" + this.d + ")";
    }
}
