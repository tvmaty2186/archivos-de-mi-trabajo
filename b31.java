package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b31 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public byte[] d;
    public int e;

    public b31(int i2, int i3, int i4) {
        this.a = i4;
        switch (i4) {
            case 1:
                this.b = i2;
                this.c = i3;
                this.d = new byte[(i3 * 2) - 1];
                this.e = 0;
                break;
            default:
                this.b = i2;
                this.c = i3;
                this.d = new byte[(i3 * 2) - 1];
                this.e = 0;
                break;
        }
    }

    public void a() {
        int i2;
        int i3;
        int i4;
        int i5;
        switch (this.a) {
            case 2:
                int i6 = this.b;
                bxb.m(i6 >= 0 && (i6 < (i2 = this.e) || (i6 == i2 && this.c == 0)));
                break;
            case 3:
                int i7 = this.b;
                jna.h(i7 >= 0 && (i7 < (i3 = this.e) || (i7 == i3 && this.c == 0)));
                break;
            case 4:
                int i8 = this.c;
                bxb.m(i8 >= 0 && (i8 < (i4 = this.b) || (i8 == i4 && this.e == 0)));
                break;
            default:
                int i9 = this.c;
                jna.h(i9 >= 0 && (i9 < (i5 = this.b) || (i9 == i5 && this.e == 0)));
                break;
        }
    }

    public int b() {
        int i2;
        int i3;
        switch (this.a) {
            case 2:
                i2 = (this.e - this.b) * 8;
                i3 = this.c;
                break;
            default:
                i2 = (this.e - this.b) * 8;
                i3 = this.c;
                break;
        }
        return i2 - i3;
    }

    public void c() {
        switch (this.a) {
            case 2:
                if (this.c != 0) {
                    this.c = 0;
                    this.b++;
                    a();
                    break;
                }
                break;
            default:
                if (this.c != 0) {
                    this.c = 0;
                    this.b++;
                    a();
                    break;
                }
                break;
        }
    }

    public boolean d(int i2) {
        switch (this.a) {
            case 4:
                int i3 = this.c;
                int i4 = i2 / 8;
                int i5 = i3 + i4;
                int i6 = (this.e + i2) - (i4 * 8);
                if (i6 > 7) {
                    i5++;
                    i6 -= 8;
                }
                while (true) {
                    i3++;
                    if (i3 > i5 || i5 >= this.b) {
                        break;
                    }
                    if (r(i3)) {
                        i5++;
                        i3 += 2;
                    }
                }
                int i7 = this.b;
                if (i5 >= i7) {
                    return i5 == i7 && i6 == 0;
                }
                return true;
            default:
                int i8 = this.c;
                int i9 = i2 / 8;
                int i10 = i8 + i9;
                int i11 = (this.e + i2) - (i9 * 8);
                if (i11 > 7) {
                    i10++;
                    i11 -= 8;
                }
                while (true) {
                    i8++;
                    if (i8 > i10 || i10 >= this.b) {
                        break;
                    }
                    if (r(i8)) {
                        i10++;
                        i8 += 2;
                    }
                }
                int i12 = this.b;
                if (i10 >= i12) {
                    return i10 == i12 && i11 == 0;
                }
                return true;
        }
    }

    public boolean e() {
        switch (this.a) {
            case 4:
                int i2 = this.c;
                int i3 = this.e;
                int i4 = 0;
                while (this.c < this.b && !h()) {
                    i4++;
                }
                boolean z = this.c == this.b;
                this.c = i2;
                this.e = i3;
                return !z && d((i4 * 2) + 1);
            default:
                int i5 = this.c;
                int i6 = this.e;
                int i7 = 0;
                while (this.c < this.b && !h()) {
                    i7++;
                }
                boolean z2 = this.c == this.b;
                this.c = i5;
                this.e = i6;
                return !z2 && d((i7 * 2) + 1);
        }
    }

    public int f() {
        switch (this.a) {
            case 2:
                bxb.m(this.c == 0);
                break;
            default:
                jna.h(this.c == 0);
                break;
        }
        return this.b;
    }

    public int g() {
        int i2;
        int i3;
        switch (this.a) {
            case 2:
                i2 = this.b * 8;
                i3 = this.c;
                break;
            default:
                i2 = this.b * 8;
                i3 = this.c;
                break;
        }
        return i2 + i3;
    }

    public boolean h() {
        switch (this.a) {
            case 2:
                boolean z = (this.d[this.b] & (128 >> this.c)) != 0;
                s();
                return z;
            case 3:
                boolean z2 = (this.d[this.b] & (128 >> this.c)) != 0;
                s();
                return z2;
            case 4:
                boolean z3 = (this.d[this.c] & (128 >> this.e)) != 0;
                s();
                return z3;
            case 5:
                boolean z4 = (this.d[this.c] & (128 >> this.e)) != 0;
                s();
                return z4;
            case 6:
                boolean z5 = (((this.d[this.c] & 255) >> this.e) & 1) == 1;
                t(1);
                return z5;
            default:
                boolean z6 = (((this.d[this.c] & 255) >> this.e) & 1) == 1;
                t(1);
                return z6;
        }
    }

    public int i(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        switch (this.a) {
            case 2:
                if (i2 == 0) {
                    return 0;
                }
                this.c += i2;
                int i7 = 0;
                while (true) {
                    i3 = this.c;
                    if (i3 <= 8) {
                        break;
                    }
                    int i8 = i3 - 8;
                    this.c = i8;
                    byte[] bArr = this.d;
                    int i9 = this.b;
                    this.b = i9 + 1;
                    i7 |= (bArr[i9] & 255) << i8;
                }
                byte[] bArr2 = this.d;
                int i10 = this.b;
                int i11 = ((-1) >>> (32 - i2)) & (i7 | ((255 & bArr2[i10]) >> (8 - i3)));
                if (i3 == 8) {
                    this.c = 0;
                    this.b = i10 + 1;
                }
                a();
                return i11;
            case 3:
                if (i2 == 0) {
                    return 0;
                }
                this.c += i2;
                int i12 = 0;
                while (true) {
                    i4 = this.c;
                    if (i4 <= 8) {
                        break;
                    }
                    int i13 = i4 - 8;
                    this.c = i13;
                    byte[] bArr3 = this.d;
                    int i14 = this.b;
                    this.b = i14 + 1;
                    i12 |= (bArr3[i14] & 255) << i13;
                }
                byte[] bArr4 = this.d;
                int i15 = this.b;
                int i16 = ((-1) >>> (32 - i2)) & (i12 | ((255 & bArr4[i15]) >> (8 - i4)));
                if (i4 == 8) {
                    this.c = 0;
                    this.b = i15 + 1;
                }
                a();
                return i16;
            case 4:
                this.e += i2;
                int i17 = 0;
                while (true) {
                    i5 = this.e;
                    if (i5 <= 8) {
                        break;
                    }
                    int i18 = i5 - 8;
                    this.e = i18;
                    byte[] bArr5 = this.d;
                    int i19 = this.c;
                    i17 |= (bArr5[i19] & 255) << i18;
                    this.c = i19 + (r(i19 + 1) ? 2 : 1);
                }
                byte[] bArr6 = this.d;
                int i20 = this.c;
                int i21 = ((-1) >>> (32 - i2)) & (i17 | ((255 & bArr6[i20]) >> (8 - i5)));
                if (i5 == 8) {
                    this.e = 0;
                    this.c = i20 + (r(i20 + 1) ? 2 : 1);
                }
                a();
                return i21;
            case 5:
                this.e += i2;
                int i22 = 0;
                while (true) {
                    i6 = this.e;
                    if (i6 <= 8) {
                        break;
                    }
                    int i23 = i6 - 8;
                    this.e = i23;
                    byte[] bArr7 = this.d;
                    int i24 = this.c;
                    i22 |= (bArr7[i24] & 255) << i23;
                    this.c = i24 + (r(i24 + 1) ? 2 : 1);
                }
                byte[] bArr8 = this.d;
                int i25 = this.c;
                int i26 = ((-1) >>> (32 - i2)) & (i22 | ((255 & bArr8[i25]) >> (8 - i6)));
                if (i6 == 8) {
                    this.e = 0;
                    this.c = i25 + (r(i25 + 1) ? 2 : 1);
                }
                a();
                return i26;
            case 6:
                int i27 = this.c;
                int iMin = Math.min(i2, 8 - this.e);
                byte[] bArr9 = this.d;
                int i28 = i27 + 1;
                int i29 = ((bArr9[i27] & 255) >> this.e) & (255 >> (8 - iMin));
                while (iMin < i2) {
                    i29 |= (bArr9[i28] & 255) << iMin;
                    iMin += 8;
                    i28++;
                }
                int i30 = i29 & ((-1) >>> (32 - i2));
                t(i2);
                return i30;
            default:
                int i31 = this.c;
                int iMin2 = Math.min(i2, 8 - this.e);
                byte[] bArr10 = this.d;
                int i32 = i31 + 1;
                int i33 = ((bArr10[i31] & 255) >> this.e) & (255 >> (8 - iMin2));
                while (iMin2 < i2) {
                    i33 |= (bArr10[i32] & 255) << iMin2;
                    iMin2 += 8;
                    i32++;
                }
                int i34 = i33 & ((-1) >>> (32 - i2));
                t(i2);
                return i34;
        }
    }

    public void j(int i2, byte[] bArr) {
        switch (this.a) {
            case 2:
                int i3 = i2 >> 3;
                for (int i4 = 0; i4 < i3; i4++) {
                    byte[] bArr2 = this.d;
                    int i5 = this.b;
                    int i6 = i5 + 1;
                    this.b = i6;
                    byte b = bArr2[i5];
                    int i7 = this.c;
                    byte b2 = (byte) (b << i7);
                    bArr[i4] = b2;
                    bArr[i4] = (byte) (((bArr2[i6] & 255) >> (8 - i7)) | b2);
                }
                int i8 = i2 & 7;
                if (i8 != 0) {
                    byte b3 = (byte) (bArr[i3] & (255 >> i8));
                    bArr[i3] = b3;
                    int i9 = this.c;
                    if (i9 + i8 > 8) {
                        byte[] bArr3 = this.d;
                        int i10 = this.b;
                        this.b = i10 + 1;
                        bArr[i3] = (byte) (b3 | ((bArr3[i10] & 255) << i9));
                        this.c = i9 - 8;
                    }
                    int i11 = this.c + i8;
                    this.c = i11;
                    byte[] bArr4 = this.d;
                    int i12 = this.b;
                    bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i8))) | bArr[i3]);
                    if (i11 == 8) {
                        this.c = 0;
                        this.b = i12 + 1;
                    }
                    a();
                    break;
                }
                break;
            default:
                int i13 = i2 >> 3;
                for (int i14 = 0; i14 < i13; i14++) {
                    byte[] bArr5 = this.d;
                    int i15 = this.b;
                    int i16 = i15 + 1;
                    this.b = i16;
                    byte b4 = bArr5[i15];
                    int i17 = this.c;
                    byte b5 = (byte) (b4 << i17);
                    bArr[i14] = b5;
                    bArr[i14] = (byte) (((bArr5[i16] & 255) >> (8 - i17)) | b5);
                }
                int i18 = i2 & 7;
                if (i18 != 0) {
                    byte b6 = (byte) (bArr[i13] & (255 >> i18));
                    bArr[i13] = b6;
                    int i19 = this.c;
                    if (i19 + i18 > 8) {
                        byte[] bArr6 = this.d;
                        int i20 = this.b;
                        this.b = i20 + 1;
                        bArr[i13] = (byte) (b6 | ((bArr6[i20] & 255) << i19));
                        this.c = i19 - 8;
                    }
                    int i21 = this.c + i18;
                    this.c = i21;
                    byte[] bArr7 = this.d;
                    int i22 = this.b;
                    bArr[i13] = (byte) (((byte) (((255 & bArr7[i22]) >> (8 - i21)) << (8 - i18))) | bArr[i13]);
                    if (i21 == 8) {
                        this.c = 0;
                        this.b = i22 + 1;
                    }
                    a();
                    break;
                }
                break;
        }
    }

    public long k(int i2) {
        if (i2 <= 32) {
            int i3 = i(i2);
            int i4 = jya.a;
            return ((long) i3) & 4294967295L;
        }
        int i5 = i(i2 - 32);
        int i6 = i(32);
        int i7 = jya.a;
        return (((long) i6) & 4294967295L) | ((((long) i5) & 4294967295L) << 32);
    }

    public void l(int i2, byte[] bArr) {
        switch (this.a) {
            case 2:
                bxb.m(this.c == 0);
                System.arraycopy(this.d, this.b, bArr, 0, i2);
                this.b += i2;
                a();
                break;
            default:
                jna.h(this.c == 0);
                System.arraycopy(this.d, this.b, bArr, 0, i2);
                this.b += i2;
                a();
                break;
        }
    }

    public int m() {
        switch (this.a) {
            case 4:
                int i2 = 0;
                while (!h()) {
                    i2++;
                }
                return ((1 << i2) - 1) + (i2 > 0 ? i(i2) : 0);
            default:
                int i3 = 0;
                while (!h()) {
                    i3++;
                }
                return ((1 << i3) - 1) + (i3 > 0 ? i(i3) : 0);
        }
    }

    public int n() {
        int i2;
        int i3;
        switch (this.a) {
            case 4:
                int iM = m();
                i2 = iM % 2 == 0 ? -1 : 1;
                i3 = (iM + 1) / 2;
                break;
            default:
                int iM2 = m();
                i2 = iM2 % 2 == 0 ? -1 : 1;
                i3 = (iM2 + 1) / 2;
                break;
        }
        return i3 * i2;
    }

    public void o(gl7 gl7Var) {
        p(gl7Var.a, gl7Var.c);
        q(gl7Var.b * 8);
    }

    public void p(byte[] bArr, int i2) {
        switch (this.a) {
            case 2:
                this.d = bArr;
                this.b = 0;
                this.c = 0;
                this.e = i2;
                break;
            default:
                this.d = bArr;
                this.b = 0;
                this.c = 0;
                this.e = i2;
                break;
        }
    }

    public void q(int i2) {
        switch (this.a) {
            case 2:
                int i3 = i2 / 8;
                this.b = i3;
                this.c = i2 - (i3 * 8);
                a();
                break;
            default:
                int i4 = i2 / 8;
                this.b = i4;
                this.c = i2 - (i4 * 8);
                a();
                break;
        }
    }

    public boolean r(int i2) {
        switch (this.a) {
            case 4:
                if (2 > i2 || i2 >= this.b) {
                    return false;
                }
                byte[] bArr = this.d;
                return bArr[i2] == 3 && bArr[i2 + (-2)] == 0 && bArr[i2 - 1] == 0;
            default:
                if (2 > i2 || i2 >= this.b) {
                    return false;
                }
                byte[] bArr2 = this.d;
                return bArr2[i2] == 3 && bArr2[i2 + (-2)] == 0 && bArr2[i2 - 1] == 0;
        }
    }

    public void s() {
        switch (this.a) {
            case 2:
                int i2 = this.c + 1;
                this.c = i2;
                if (i2 == 8) {
                    this.c = 0;
                    this.b++;
                }
                a();
                break;
            case 3:
                int i3 = this.c + 1;
                this.c = i3;
                if (i3 == 8) {
                    this.c = 0;
                    this.b++;
                }
                a();
                break;
            case 4:
                int i4 = this.e + 1;
                this.e = i4;
                if (i4 == 8) {
                    this.e = 0;
                    int i5 = this.c;
                    this.c = i5 + (r(i5 + 1) ? 2 : 1);
                }
                a();
                break;
            default:
                int i6 = this.e + 1;
                this.e = i6;
                if (i6 == 8) {
                    this.e = 0;
                    int i7 = this.c;
                    this.c = i7 + (r(i7 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public void t(int i2) {
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                int i5 = i2 / 8;
                int i6 = this.b + i5;
                this.b = i6;
                int i7 = (i2 - (i5 * 8)) + this.c;
                this.c = i7;
                if (i7 > 7) {
                    this.b = i6 + 1;
                    this.c = i7 - 8;
                }
                a();
                break;
            case 3:
                int i8 = i2 / 8;
                int i9 = this.b + i8;
                this.b = i9;
                int i10 = (i2 - (i8 * 8)) + this.c;
                this.c = i10;
                if (i10 > 7) {
                    this.b = i9 + 1;
                    this.c = i10 - 8;
                }
                a();
                break;
            case 4:
                int i11 = this.c;
                int i12 = i2 / 8;
                int i13 = i11 + i12;
                this.c = i13;
                int i14 = (i2 - (i12 * 8)) + this.e;
                this.e = i14;
                if (i14 > 7) {
                    this.c = i13 + 1;
                    this.e = i14 - 8;
                }
                while (true) {
                    i11++;
                    if (i11 > this.c) {
                        a();
                        break;
                    } else if (r(i11)) {
                        this.c++;
                        i11 += 2;
                    }
                }
                break;
            case 5:
                int i15 = this.c;
                int i16 = i2 / 8;
                int i17 = i15 + i16;
                this.c = i17;
                int i18 = (i2 - (i16 * 8)) + this.e;
                this.e = i18;
                if (i18 > 7) {
                    this.c = i17 + 1;
                    this.e = i18 - 8;
                }
                while (true) {
                    i15++;
                    if (i15 > this.c) {
                        a();
                        break;
                    } else if (r(i15)) {
                        this.c++;
                        i15 += 2;
                    }
                }
                break;
            case 6:
                int i19 = i2 / 8;
                int i20 = this.c + i19;
                this.c = i20;
                int i21 = (i2 - (i19 * 8)) + this.e;
                this.e = i21;
                boolean z = true;
                if (i21 > 7) {
                    this.c = i20 + 1;
                    this.e = i21 - 8;
                }
                int i22 = this.c;
                if (i22 < 0 || (i22 >= (i3 = this.b) && (i22 != i3 || this.e != 0))) {
                    z = false;
                }
                bxb.m(z);
                break;
            default:
                int i23 = i2 / 8;
                int i24 = this.c + i23;
                this.c = i24;
                int i25 = (i2 - (i23 * 8)) + this.e;
                this.e = i25;
                boolean z2 = true;
                if (i25 > 7) {
                    this.c = i24 + 1;
                    this.e = i25 - 8;
                }
                int i26 = this.c;
                if (i26 < 0 || (i26 >= (i4 = this.b) && (i26 != i4 || this.e != 0))) {
                    z2 = false;
                }
                jna.h(z2);
                break;
        }
    }

    public void u(int i2) {
        switch (this.a) {
            case 2:
                bxb.m(this.c == 0);
                this.b += i2;
                a();
                break;
            default:
                jna.h(this.c == 0);
                this.b += i2;
                a();
                break;
        }
    }

    public b31(int i2) {
        this.a = i2;
        switch (i2) {
            case 3:
                this.d = iya.f;
                break;
            default:
                this.d = jya.c;
                break;
        }
    }

    public b31(int i2, int i3, int i4, byte[] bArr) {
        this.a = i4;
        switch (i4) {
            case 5:
                this.d = bArr;
                this.c = i2;
                this.b = i3;
                this.e = 0;
                a();
                break;
            default:
                this.d = bArr;
                this.c = i2;
                this.b = i3;
                this.e = 0;
                a();
                break;
        }
    }

    public b31(byte[] bArr, int i2) {
        this.a = i2;
        switch (i2) {
            case 7:
                this.d = bArr;
                this.b = bArr.length;
                break;
            default:
                this.d = bArr;
                this.b = bArr.length;
                break;
        }
    }

    public /* synthetic */ b31(byte[] bArr, int i2, int i3, byte b) {
        this.a = i3;
        this.d = bArr;
        this.e = i2;
    }
}
