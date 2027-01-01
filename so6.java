package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class so6 {
    public final /* synthetic */ int a;
    public int b;
    public String c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4136h;

    public /* synthetic */ so6(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    public final boolean a(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 576;
        switch (this.a) {
            case 0:
                if ((i2 & (-2097152)) == -2097152 && (i3 = (i2 >>> 19) & 3) != 1 && (i4 = (i2 >>> 17) & 3) != 0 && (i5 = (i2 >>> 12) & 15) != 0 && i5 != 15 && (i6 = (i2 >>> 10) & 3) != 3) {
                    this.b = i3;
                    this.c = gf8.b[3 - i4];
                    int i12 = gf8.c[i6];
                    this.e = i12;
                    if (i3 == 2) {
                        this.e = i12 / 2;
                    } else if (i3 == 0) {
                        this.e = i12 / 4;
                    }
                    int i13 = (i2 >>> 9) & 1;
                    if (i4 != 1) {
                        if (i4 == 2) {
                            i11 = 1152;
                        } else if (i4 == 3) {
                            i11 = 384;
                        } else {
                            gx8.c();
                        }
                    } else if (i3 == 3) {
                        i11 = 1152;
                    }
                    this.f4136h = i11;
                    if (i4 == 3) {
                        int i14 = i3 == 3 ? gf8.d[i5 - 1] : gf8.e[i5 - 1];
                        this.g = i14;
                        this.d = (((i14 * 12) / this.e) + i13) * 4;
                    } else if (i3 == 3) {
                        int i15 = i4 == 2 ? gf8.f[i5 - 1] : gf8.g[i5 - 1];
                        this.g = i15;
                        this.d = ((i15 * 144) / this.e) + i13;
                    } else {
                        int i16 = gf8.f2859h[i5 - 1];
                        this.g = i16;
                        this.d = (((i4 != 1 ? 144 : 72) * i16) / this.e) + i13;
                    }
                    this.f = ((i2 >> 6) & 3) == 3 ? 1 : 2;
                    return true;
                }
                return false;
            default:
                if ((i2 & (-2097152)) == -2097152 && (i7 = (i2 >>> 19) & 3) != 1 && (i8 = (i2 >>> 17) & 3) != 0 && (i9 = (i2 >>> 12) & 15) != 0 && i9 != 15 && (i10 = (i2 >>> 10) & 3) != 3) {
                    this.b = i7;
                    this.c = mq5.f[3 - i8];
                    int i17 = mq5.g[i10];
                    this.e = i17;
                    if (i7 == 2) {
                        this.e = i17 / 2;
                    } else if (i7 == 0) {
                        this.e = i17 / 4;
                    }
                    int i18 = (i2 >>> 9) & 1;
                    if (i8 != 1) {
                        if (i8 == 2) {
                            i11 = 1152;
                        } else if (i8 == 3) {
                            i11 = 384;
                        } else {
                            gx8.c();
                        }
                    } else if (i7 == 3) {
                        i11 = 1152;
                    }
                    this.f4136h = i11;
                    if (i8 == 3) {
                        int i19 = i7 == 3 ? mq5.f3665h[i9 - 1] : mq5.f3666i[i9 - 1];
                        this.g = i19;
                        this.d = (((i19 * 12) / this.e) + i18) * 4;
                    } else if (i7 == 3) {
                        int i20 = i8 == 2 ? mq5.j[i9 - 1] : mq5.k[i9 - 1];
                        this.g = i20;
                        this.d = ((i20 * 144) / this.e) + i18;
                    } else {
                        int i21 = mq5.l[i9 - 1];
                        this.g = i21;
                        this.d = (((i8 != 1 ? 144 : 72) * i21) / this.e) + i18;
                    }
                    this.f = ((i2 >> 6) & 3) == 3 ? 1 : 2;
                    return true;
                }
                return false;
        }
    }
}
