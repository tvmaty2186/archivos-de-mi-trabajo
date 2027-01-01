package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ov3 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof ov3) {
            return this.a == ((ov3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i2 = this.a;
        if (i2 == 0) {
            return "None";
        }
        if (i2 == 1) {
            return "All";
        }
        if (i2 == 2) {
            return "Weight";
        }
        return i2 == 3 ? "Style" : "Invalid";
    }
}
