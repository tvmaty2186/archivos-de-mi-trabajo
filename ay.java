package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ay {
    public final int a;
    public final float b;
    public int c;
    public int d;
    public final float e;
    public final float f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f308h;

    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    public ay(int i2, float f, float f2, float f3, int i3, float f4, int i4, float f5, int i5, float f6) {
        float fAbs;
        this.a = i2;
        float fN = w34.n(f, f2, f3);
        this.b = fN;
        this.c = i3;
        this.e = f4;
        this.d = i4;
        this.f = f5;
        this.g = i5;
        float f7 = i5;
        float f8 = (f4 * i4) + (f5 * f7);
        float f9 = i3;
        float f10 = f6 - ((fN * f9) + f8);
        if (i3 > 0 && f10 > 0.0f) {
            this.b = Math.min(f10 / f9, f3 - fN) + fN;
        } else if (i3 > 0 && f10 < 0.0f) {
            this.b = Math.max(f10 / f9, f2 - fN) + fN;
        }
        int i6 = this.c;
        float f11 = i6 > 0 ? this.b : 0.0f;
        this.b = f11;
        int i7 = this.d;
        float f12 = i7;
        float f13 = f12 / 2.0f;
        float f14 = (f6 - ((i6 + f13) * (i6 > 0 ? f11 : 0.0f))) / (f13 + f7);
        this.f = f14;
        float f15 = (f11 + f14) / 2.0f;
        this.e = f15;
        if (i7 > 0 && f14 != f5) {
            float f16 = (f5 - f14) * f7;
            float fMin = Math.min(Math.abs(f16), f15 * 0.1f * f12);
            float f17 = this.e;
            int i8 = this.d;
            if (f16 > 0.0f) {
                this.e = f17 - (fMin / i8);
                this.f = (fMin / f7) + this.f;
            } else {
                this.e = (fMin / i8) + f17;
                this.f -= fMin / f7;
            }
        }
        if (i5 > 0 && this.c > 0 && this.d > 0) {
            float f18 = this.f;
            float f19 = this.e;
            if (f18 <= f19 || f19 <= this.b) {
                fAbs = Float.MAX_VALUE;
            } else {
                fAbs = i2 * Math.abs(f5 - this.f);
            }
        } else if (i5 <= 0 || this.c <= 0 || this.f > this.b) {
            fAbs = i2 * Math.abs(f5 - this.f);
        } else {
            fAbs = Float.MAX_VALUE;
        }
        this.f308h = fAbs;
    }

    public static ay a(float f, float f2, float f3, float f4, int[] iArr, float f5, int[] iArr2, float f6, int[] iArr3) {
        ay ayVar = null;
        int i2 = 1;
        for (int i3 : iArr3) {
            int length = iArr2.length;
            int i4 = 0;
            while (i4 < length) {
                int i5 = iArr2[i4];
                int length2 = iArr.length;
                int i6 = 0;
                while (i6 < length2) {
                    int i7 = length;
                    int i8 = i4;
                    int i9 = i2;
                    int i10 = length2;
                    int i11 = i6;
                    ay ayVar2 = new ay(i9, f2, f3, f4, iArr[i6], f5, i5, f6, i3, f);
                    float f7 = ayVar2.f308h;
                    if (ayVar == null || f7 < ayVar.f308h) {
                        if (f7 == 0.0f) {
                            return ayVar2;
                        }
                        ayVar = ayVar2;
                    }
                    int i12 = i9 + 1;
                    i6 = i11 + 1;
                    i4 = i8;
                    i2 = i12;
                    length = i7;
                    length2 = i10;
                }
                i4++;
                i2 = i2;
                length = length;
            }
        }
        return ayVar;
    }

    public final String toString() {
        return "Arrangement [priority=" + this.a + ", smallCount=" + this.c + ", smallSize=" + this.b + ", mediumCount=" + this.d + ", mediumSize=" + this.e + ", largeCount=" + this.g + ", largeSize=" + this.f + ", cost=" + this.f308h + "]";
    }
}
