package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class xd1 {
    public final String a;
    public final long b;
    public final int c;

    public xd1(String str, long j, int i2) {
        this.a = str;
        this.b = j;
        this.c = i2;
        if (str.length() == 0) {
            zg0.p("The name of a color space cannot be null and must contain at least 1 character");
            throw null;
        }
        if (i2 < -1 || i2 > 63) {
            zg0.p("The id must be between -1 and 63");
            throw null;
        }
    }

    public abstract float[] a(float[] fArr);

    public abstract float b(int i2);

    public abstract float c(int i2);

    public boolean d() {
        return false;
    }

    public abstract float[] e(float[] fArr);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !wq8.a(getClass()).equals(wq8.a(obj.getClass()))) {
            return false;
        }
        xd1 xd1Var = (xd1) obj;
        if (this.c == xd1Var.c && this.a.equals(xd1Var.a)) {
            return gf8.t(this.b, xd1Var.b);
        }
        return false;
    }

    public int hashCode() {
        return y02.c(this.a.hashCode() * 31, 31, this.b) + this.c;
    }

    public final String toString() {
        return this.a + " (id=" + this.c + ", model=" + ((Object) gf8.U(this.b)) + ')';
    }
}
