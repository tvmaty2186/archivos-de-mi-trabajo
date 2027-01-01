package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d20 {
    public static final d20 c = new d20(0);
    public final int a;
    public oz6 b;

    static {
        js1.p(0, 1, 2, 3, 4);
    }

    public d20(int i2) {
        this.a = i2;
    }

    public final oz6 a() {
        if (this.b == null) {
            this.b = new oz6(this);
        }
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d20.class == obj.getClass() && this.a == ((d20) obj).a;
    }

    public final int hashCode() {
        return (((((527 + this.a) * 961) + 1) * 31) + 1) * 31;
    }
}
