package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m9a {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof m9a) {
            return this.a == ((m9a) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i2 = this.a;
        if (i2 == 1) {
            return "Ltr";
        }
        if (i2 == 2) {
            return "Rtl";
        }
        if (i2 == 3) {
            return "Content";
        }
        if (i2 == 4) {
            return "ContentOrLtr";
        }
        return i2 == 5 ? "ContentOrRtl" : "Invalid";
    }
}
