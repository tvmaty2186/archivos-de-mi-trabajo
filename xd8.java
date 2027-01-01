package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xd8 {
    public final Class a;
    public final Class b;

    public xd8(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static xd8 a(Class cls) {
        return new xd8(wd8.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xd8.class != obj.getClass()) {
            return false;
        }
        xd8 xd8Var = (xd8) obj;
        if (this.b.equals(xd8Var.b)) {
            return this.a.equals(xd8Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == wd8.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
