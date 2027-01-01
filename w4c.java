package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class w4c {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public w4c(int i2, int i3, int i4, int i5) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w4c)) {
            return false;
        }
        w4c w4cVar = (w4c) obj;
        return this.a == w4cVar.a && this.b == w4cVar.b && this.c == w4cVar.c && this.d == w4cVar.d;
    }

    public final int hashCode() {
        return t57.d.hashCode() + ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Config(defaultColor=" + this.a + ", maxDimensionPx=" + this.b + ", minSampleStepPx=" + this.c + ", maxSampleStepPx=" + this.d + ", samplingStrategy=" + t57.d + ')';
    }
}
