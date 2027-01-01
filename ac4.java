package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ac4 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public ac4(int i2, int i3, int i4, int i5, int i6, int i7) {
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
        if (!(obj instanceof ac4)) {
            return false;
        }
        ac4 ac4Var = (ac4) obj;
        return this.a == ac4Var.a && this.b == ac4Var.b && this.c == ac4Var.c && this.d == ac4Var.d && this.e == ac4Var.e && this.f == ac4Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ij6.d(this.e, ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = jl5.m(this.a, this.b, "TextSlotCacheKey(configurationHash=", ", densityDpi=", ", titleTextSizeBits=");
        dv9.r(this.c, this.d, ", tagTextSizeBits=", ", titleTypefaceHash=", sbM);
        return js1.h(this.e, this.f, ", tagTypefaceHash=", ")", sbM);
    }
}
