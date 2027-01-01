package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yz2 implements Comparable {
    public final float a;

    public static final boolean a(float f, float f2) {
        return Float.valueOf(f).equals(Float.valueOf(f2));
    }

    public static String b(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.a, ((yz2) obj).a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yz2) {
            return Float.valueOf(this.a).equals(Float.valueOf(((yz2) obj).a));
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
