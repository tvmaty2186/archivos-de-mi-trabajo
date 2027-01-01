package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tn2 extends d12 {
    public final int q;

    public tn2(int i2) {
        this.q = i2;
        if (i2 > 0) {
            return;
        }
        zg0.p("px must be > 0.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tn2) {
            return this.q == ((tn2) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q;
    }

    public final String toString() {
        return String.valueOf(this.q);
    }
}
