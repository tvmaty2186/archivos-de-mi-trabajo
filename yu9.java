package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class yu9 {
    public static final yu9 e = new yu9(sea.b, 0, 0, 0);
    public final int a;
    public final sea b;
    public final int c;
    public final int d;

    public yu9(sea seaVar, int i2, int i3, int i4) {
        this.b = seaVar;
        this.a = i2;
        this.c = i3;
        this.d = i4;
    }

    public final yu9 a(int i2) {
        int i3;
        sea wl9Var = this.b;
        int i4 = this.a;
        int i5 = this.d;
        if (i4 == 4 || i4 == 2) {
            int[] iArr = yi4.b[i4];
            i4 = 0;
            int i6 = iArr[0];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            wl9Var.getClass();
            i5 += i8;
            wl9Var = new wl9(wl9Var, i7, i8);
        }
        int i9 = this.c;
        if (i9 == 0 || i9 == 31) {
            i3 = 18;
        } else {
            i3 = i9 == 62 ? 9 : 8;
        }
        int i10 = i9 + 1;
        yu9 yu9Var = new yu9(wl9Var, i4, i10, i5 + i3);
        return i10 == 2078 ? yu9Var.b(i2 + 1) : yu9Var;
    }

    public final yu9 b(int i2) {
        int i3 = this.c;
        if (i3 == 0) {
            return this;
        }
        sea seaVar = this.b;
        seaVar.getClass();
        return new yu9(new pl0(seaVar, i2 - i3, i3), this.a, 0, this.d);
    }

    public final boolean c(yu9 yu9Var) {
        int i2;
        int i3 = this.d + (yi4.b[this.a][yu9Var.a] >> 16);
        int i4 = yu9Var.c;
        if (i4 > 0 && ((i2 = this.c) == 0 || i2 > i4)) {
            i3 += 10;
        }
        return i3 <= yu9Var.d;
    }

    public final yu9 d(int i2, int i3) {
        int i4 = this.d;
        sea wl9Var = this.b;
        int i5 = this.a;
        if (i2 != i5) {
            int i6 = yi4.b[i5][i2];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            wl9Var.getClass();
            i4 += i8;
            wl9Var = new wl9(wl9Var, i7, i8);
        }
        int i9 = i2 == 2 ? 4 : 5;
        wl9Var.getClass();
        return new yu9(new wl9(wl9Var, i3, i9), i2, 0, i4 + i9);
    }

    public final yu9 e(int i2, int i3) {
        int i4 = this.a;
        int i5 = i4 == 2 ? 4 : 5;
        int i6 = yi4.d[i4][i2];
        sea seaVar = this.b;
        seaVar.getClass();
        return new yu9(new wl9(new wl9(seaVar, i6, i5), i3, 5), i4, 0, this.d + i5 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", yi4.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
