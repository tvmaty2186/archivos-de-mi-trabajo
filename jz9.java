package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jz9 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof jz9) {
            return this.a == ((jz9) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i2 = this.a;
        if (i2 == 0) {
            return "Miter";
        }
        if (i2 == 1) {
            return "Round";
        }
        return i2 == 2 ? "Bevel" : "Unknown";
    }
}
