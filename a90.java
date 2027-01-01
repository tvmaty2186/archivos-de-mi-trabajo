package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a90 extends zh3 {
    public final yh3 a;

    public a90(z80 z80Var) {
        this.a = z80Var;
    }

    @Override // defpackage.zh3
    public final yh3 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zh3)) {
            return false;
        }
        yh3 yh3Var = this.a;
        a90 a90Var = (a90) ((zh3) obj);
        if (yh3Var == null) {
            return a90Var.a == null;
        }
        return yh3Var.equals(a90Var.a);
    }

    public final int hashCode() {
        yh3 yh3Var = this.a;
        return (yh3Var == null ? 0 : yh3Var.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.a + "}";
    }
}
