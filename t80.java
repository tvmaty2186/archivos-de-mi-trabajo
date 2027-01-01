package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class t80 {
    public final boolean a;
    public final hw9 b;

    public t80(boolean z, hw9 hw9Var) {
        this.a = z;
        this.b = hw9Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t80)) {
            return false;
        }
        t80 t80Var = (t80) obj;
        if (this.a != t80Var.a) {
            return false;
        }
        hw9 hw9Var = t80Var.b;
        hw9 hw9Var2 = this.b;
        if (hw9Var2 == null) {
            return hw9Var == null;
        }
        return hw9Var2.equals(hw9Var);
    }

    public final int hashCode() {
        int i2 = ((this.a ? 1231 : 1237) ^ 1000003) * 1000003;
        hw9 hw9Var = this.b;
        return (hw9Var == null ? 0 : hw9Var.hashCode()) ^ i2;
    }

    public final String toString() {
        return "EndSpanOptions{sampleToLocalSpanStore=" + this.a + ", status=" + this.b + "}";
    }
}
