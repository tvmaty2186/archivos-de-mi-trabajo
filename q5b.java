package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q5b {
    public static final q5b d = new q5b(0, 0, 1.0f);
    public final int a;
    public final int b;
    public final float c;

    static {
        jya.J(0);
        jya.J(1);
        jya.J(3);
    }

    public q5b(int i2, int i3, float f) {
        this.a = i2;
        this.b = i3;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q5b) {
            q5b q5bVar = (q5b) obj;
            if (this.a == q5bVar.a && this.b == q5bVar.b && this.c == q5bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }
}
