package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class l0c {
    public final int a;
    public final int b;
    public final a0b c;

    public l0c(int i2, int i3, a0b a0bVar) {
        this.a = i2;
        this.b = i3;
        this.c = a0bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l0c) {
            l0c l0cVar = (l0c) obj;
            return this.a == l0cVar.a && this.b == l0cVar.b && this.c == l0cVar.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ij6.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Config(maxOffsetPx=" + this.a + ", maxSampleSizePx=" + this.b + ", samplingStrategy=" + this.c + ')';
    }
}
