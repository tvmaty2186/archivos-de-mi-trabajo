package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bp0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public bp0(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp0)) {
            return false;
        }
        bp0 bp0Var = (bp0) obj;
        return this.a == bp0Var.a && this.b == bp0Var.b && this.c == bp0Var.c && this.d == bp0Var.d && this.e == bp0Var.e && this.f == bp0Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ij6.d(this.e, ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = jl5.m(this.a, this.b, "TextSlotCacheKey(configurationHash=", ", densityDpi=", ", titleTextSizeBits=");
        dv9.r(this.c, this.d, ", metadataTextSizeBits=", ", titleTypefaceHash=", sbM);
        return js1.h(this.e, this.f, ", metadataTypefaceHash=", ")", sbM);
    }
}
