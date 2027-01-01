package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class af2 {
    public final xd8 a;
    public final int b;
    public final int c;

    public af2(xd8 xd8Var, int i2, int i3) {
        l8c.a(xd8Var, "Null dependency anInterface.");
        this.a = xd8Var;
        this.b = i2;
        this.c = i3;
    }

    public static af2 a(xd8 xd8Var) {
        return new af2(xd8Var, 1, 0);
    }

    public static af2 b(Class cls) {
        return new af2(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof af2)) {
            return false;
        }
        af2 af2Var = (af2) obj;
        return this.a.equals(af2Var.a) && this.b == af2Var.b && this.c == af2Var.c;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i2 = this.b;
        if (i2 == 1) {
            str = "required";
        } else {
            str = i2 == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i3 = this.c;
        if (i3 == 0) {
            str2 = "direct";
        } else if (i3 == 1) {
            str2 = "provider";
        } else {
            if (i3 != 2) {
                zg0.o(dv9.h("Unsupported injection: ", i3));
                return null;
            }
            str2 = "deferred";
        }
        return dv9.l(sb, str2, "}");
    }

    public af2(int i2, int i3, Class cls) {
        this(xd8.a(cls), i2, i3);
    }
}
