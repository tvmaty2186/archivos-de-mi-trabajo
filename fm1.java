package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fm1 {
    public final fs1 a;
    public final fs1 b;
    public final fs1 c;
    public final fs1 d;

    public fm1(fs1 fs1Var, fs1 fs1Var2, fs1 fs1Var3, fs1 fs1Var4) {
        this.a = fs1Var;
        this.b = fs1Var2;
        this.c = fs1Var3;
        this.d = fs1Var4;
    }

    public final boolean a() {
        fs1 fs1Var = this.a;
        if (fs1Var.a > 0.0f || fs1Var.b > 0.0f) {
            return true;
        }
        fs1 fs1Var2 = this.b;
        if (fs1Var2.a > 0.0f || fs1Var2.b > 0.0f) {
            return true;
        }
        fs1 fs1Var3 = this.c;
        return fs1Var3.a > 0.0f || fs1Var3.b > 0.0f || this.d.a > 0.0f;
    }

    public final boolean b() {
        fs1 fs1Var = this.b;
        fs1 fs1Var2 = this.a;
        return fs1Var2.equals(fs1Var) && fs1Var2.equals(this.c) && fs1Var2.equals(this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm1)) {
            return false;
        }
        fm1 fm1Var = (fm1) obj;
        return this.a.equals(fm1Var.a) && this.b.equals(fm1Var.b) && this.c.equals(fm1Var.c) && this.d.equals(fm1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ComputedBorderRadius(topLeft=" + this.a + ", topRight=" + this.b + ", bottomLeft=" + this.c + ", bottomRight=" + this.d + ")";
    }
}
