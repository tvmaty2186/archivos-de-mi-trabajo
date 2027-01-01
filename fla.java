package defpackage;

import com.applovin.shadow.okio.Utf8;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fla {
    public static final byte[] g = {13, 10};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f2777h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f2778i = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};
    public final /* synthetic */ int a;
    public final Serializable b;
    public final int c;
    public final int d;
    public int e;
    public Serializable f;

    /* JADX WARN: Type inference failed for: r8v1, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [byte[], java.io.Serializable, java.lang.Object] */
    public fla(int i2, byte[] bArr) {
        this.a = 2;
        int length = bArr.length;
        this.c = (i2 <= 0 || length <= 0) ? 0 : (i2 / 4) * 4;
        this.d = length;
        for (byte b : bArr) {
            if (61 == b || (b >= 0 && b < 123 && f2778i[b] != -1)) {
                zg0.p(yz0.h("lineSeparator must not contain base64 characters: [", new String(bArr, v51.a), "]"));
                throw null;
            }
        }
        if (i2 > 0) {
            this.e = bArr.length + 4;
            ?? r8 = new byte[bArr.length];
            this.f = r8;
            System.arraycopy(bArr, 0, r8, 0, bArr.length);
        } else {
            this.e = 4;
            this.f = null;
        }
        this.b = f2777h;
    }

    public static byte[] c(int i2, of0 of0Var) {
        byte[] bArr = of0Var.b;
        if (bArr != null && bArr.length >= of0Var.c + i2) {
            return bArr;
        }
        if (bArr == null) {
            of0Var.b = new byte[8192];
            of0Var.c = 0;
            of0Var.d = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            of0Var.b = bArr2;
        }
        return of0Var.b;
    }

    public void a(byte[] bArr, int i2, of0 of0Var) {
        int i3 = this.e;
        byte[] bArr2 = (byte[]) this.b;
        byte[] bArr3 = (byte[]) this.f;
        if (of0Var.e) {
            return;
        }
        int i4 = this.c;
        if (i2 >= 0) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < i2) {
                byte[] bArrC = c(i3, of0Var);
                int i7 = (of0Var.g + 1) % 3;
                of0Var.g = i7;
                int i8 = i6 + 1;
                int i9 = bArr[i6];
                if (i9 < 0) {
                    i9 += 256;
                }
                int i10 = (of0Var.a << 8) + i9;
                of0Var.a = i10;
                if (i7 == 0) {
                    int i11 = of0Var.c;
                    int i12 = i11 + 1;
                    of0Var.c = i12;
                    bArrC[i11] = bArr2[(i10 >> 18) & 63];
                    int i13 = i11 + 2;
                    of0Var.c = i13;
                    bArrC[i12] = bArr2[(i10 >> 12) & 63];
                    int i14 = i11 + 3;
                    of0Var.c = i14;
                    bArrC[i13] = bArr2[(i10 >> 6) & 63];
                    int i15 = i11 + 4;
                    of0Var.c = i15;
                    bArrC[i14] = bArr2[i10 & 63];
                    int i16 = of0Var.f + 4;
                    of0Var.f = i16;
                    if (i4 > 0 && i4 <= i16) {
                        System.arraycopy(bArr3, 0, bArrC, i15, bArr3.length);
                        of0Var.c += bArr3.length;
                        of0Var.f = 0;
                    }
                }
                i5++;
                i6 = i8;
            }
            return;
        }
        of0Var.e = true;
        if (of0Var.g == 0 && i4 == 0) {
            return;
        }
        byte[] bArrC2 = c(i3, of0Var);
        int i17 = of0Var.c;
        int i18 = of0Var.g;
        if (i18 != 0) {
            byte[] bArr4 = f2777h;
            if (i18 == 1) {
                int i19 = i17 + 1;
                of0Var.c = i19;
                int i20 = of0Var.a;
                bArrC2[i17] = bArr2[(i20 >> 2) & 63];
                int i21 = i17 + 2;
                of0Var.c = i21;
                bArrC2[i19] = bArr2[(i20 << 4) & 63];
                if (bArr2 == bArr4) {
                    int i22 = i17 + 3;
                    of0Var.c = i22;
                    bArrC2[i21] = 61;
                    of0Var.c = i17 + 4;
                    bArrC2[i22] = 61;
                }
            } else {
                if (i18 != 2) {
                    cp.h(of0Var.g, "Impossible modulus ");
                    return;
                }
                int i23 = i17 + 1;
                of0Var.c = i23;
                int i24 = of0Var.a;
                bArrC2[i17] = bArr2[(i24 >> 10) & 63];
                int i25 = i17 + 2;
                of0Var.c = i25;
                bArrC2[i23] = bArr2[(i24 >> 4) & 63];
                int i26 = i17 + 3;
                of0Var.c = i26;
                bArrC2[i25] = bArr2[(i24 << 2) & 63];
                if (bArr2 == bArr4) {
                    of0Var.c = i17 + 4;
                    bArrC2[i26] = 61;
                }
            }
        }
        int i27 = of0Var.f;
        int i28 = of0Var.c;
        int i29 = (i28 - i17) + i27;
        of0Var.f = i29;
        if (i4 <= 0 || i29 <= 0) {
            return;
        }
        System.arraycopy(bArr3, 0, bArrC2, i28, bArr3.length);
        of0Var.c += bArr3.length;
    }

    public byte[] b(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            int length = bArr.length;
            if (bArr.length == 0) {
                return bArr;
            }
            of0 of0Var = new of0();
            a(bArr, length, of0Var);
            a(bArr, -1, of0Var);
            int i2 = of0Var.c - of0Var.d;
            bArr = new byte[i2];
            if (of0Var.b != null) {
                int iMin = Math.min(i2, i2);
                System.arraycopy(of0Var.b, of0Var.d, bArr, 0, iMin);
                int i3 = of0Var.d + iMin;
                of0Var.d = i3;
                if (i3 >= of0Var.c) {
                    of0Var.b = null;
                }
            }
        }
        return bArr;
    }

    public void d() {
        int i2 = this.a;
        Serializable serializable = this.b;
        int i3 = this.d;
        int i4 = this.c;
        switch (i2) {
            case 0:
                int i5 = this.e;
                if (i5 != Integer.MIN_VALUE) {
                    i4 = i5 + i3;
                }
                this.e = i4;
                this.f = ((String) serializable) + this.e;
                break;
            default:
                int i6 = this.e;
                if (i6 != Integer.MIN_VALUE) {
                    i4 = i6 + i3;
                }
                this.e = i4;
                this.f = ((String) serializable) + this.e;
                break;
        }
    }

    public void e() {
        switch (this.a) {
            case 0:
                if (this.e == Integer.MIN_VALUE) {
                    j2b.h("generateNewId() must be called before retrieving ids.");
                    break;
                }
                break;
            default:
                if (this.e == Integer.MIN_VALUE) {
                    j2b.h("generateNewId() must be called before retrieving ids.");
                    break;
                }
                break;
        }
    }

    public fla(int i2, int i3, int i4, int i5) {
        String strF;
        String strF2;
        this.a = i5;
        switch (i5) {
            case 1:
                if (i2 == Integer.MIN_VALUE) {
                    strF = "";
                } else {
                    strF = dv9.f(i2, "/");
                }
                this.b = strF;
                this.c = i3;
                this.d = i4;
                this.e = Integer.MIN_VALUE;
                this.f = "";
                break;
            default:
                if (i2 == Integer.MIN_VALUE) {
                    strF2 = "";
                } else {
                    strF2 = dv9.f(i2, "/");
                }
                this.b = strF2;
                this.c = i3;
                this.d = i4;
                this.e = Integer.MIN_VALUE;
                this.f = "";
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fla(int i2, int i3, int i4, byte b) {
        this(Integer.MIN_VALUE, i2, i3, 0);
        this.a = i4;
        switch (i4) {
            case 1:
                this(Integer.MIN_VALUE, i2, i3, 1);
                break;
            default:
                break;
        }
    }
}
