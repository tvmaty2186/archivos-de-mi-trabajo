package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z80 extends yh3 {
    public final Integer a;

    public z80(Integer num) {
        this.a = num;
    }

    @Override // defpackage.yh3
    public final Integer b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yh3)) {
            return false;
        }
        Integer num = this.a;
        z80 z80Var = (z80) ((yh3) obj);
        if (num == null) {
            return z80Var.a == null;
        }
        return num.equals(z80Var.a);
    }

    public final int hashCode() {
        Integer num = this.a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.a + "}";
    }
}
