package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ZG {
    public static String[] A04 = {"6cfK2SEhcNY0t6O61IIkSh1cdjy9AVTs", "S6FRotj9S3LxkYZUIYwX0cdvC", "aXgbMraHzHmVfTDwRL7UINjwNdtKq6Qj", "iwRpyNVSDVb4jhaYl22seJzB5", "e1e9fmI8GHnDflnZGyuKFj4jIKXXBLJn", "dhtXRyTgGs6WTpWM7DETJJzdxUR7SZQj", "eCD6AOTXSD0hJrKWNappBoXtCFtNYv7T", "WMy6pEJ0P9VZ7a"};
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public ZG(byte[] bArr, int i2, int i3) {
        A08(bArr, i2, i3);
    }

    private int A00() {
        int i2 = 0;
        while (true) {
            boolean zA0A = A0A();
            if (A04[4].charAt(18) == 't') {
                throw new RuntimeException();
            }
            A04[7] = "eugSG2kUTvqB10uBRDPWNd";
            if (!zA0A) {
                i2++;
            } else {
                int i3 = (1 << i2) - 1;
                int leadingZeros = i2 > 0 ? A05(i2) : 0;
                return i3 + leadingZeros;
            }
        }
    }

    private void A01() {
        AbstractC1131Ln.A08(this.A02 >= 0 && (this.A02 < this.A01 || (this.A02 == this.A01 && this.A00 == 0)));
    }

    private boolean A02(int i2) {
        return 2 <= i2 && i2 < this.A01 && this.A03[i2] == 3 && this.A03[i2 + (-2)] == 0 && this.A03[i2 + (-1)] == 0;
    }

    public final int A03() {
        int iA00 = A00();
        int codeNum = iA00 % 2;
        int i2 = codeNum == 0 ? -1 : 1;
        int codeNum2 = iA00 + 1;
        return i2 * (codeNum2 / 2);
    }

    public final int A04() {
        return A00();
    }

    public final int A05(int i2) {
        int i3 = 0;
        int returnValue = this.A00;
        this.A00 = returnValue + i2;
        while (true) {
            int returnValue2 = this.A00;
            int i4 = 2;
            if (returnValue2 <= 8) {
                break;
            }
            int returnValue3 = this.A00;
            this.A00 = returnValue3 - 8;
            byte[] bArr = this.A03;
            int returnValue4 = this.A02;
            int i5 = bArr[returnValue4] & 255;
            int returnValue5 = this.A00;
            i3 |= i5 << returnValue5;
            int i6 = this.A02;
            int returnValue6 = this.A02;
            if (!A02(returnValue6 + 1)) {
                i4 = 1;
            }
            this.A02 = i6 + i4;
        }
        byte[] bArr2 = this.A03;
        int returnValue7 = this.A02;
        int i7 = bArr2[returnValue7] & 255;
        int returnValue8 = this.A00;
        int i8 = i3 | (i7 >> (8 - returnValue8));
        int returnValue9 = (-1) >>> (32 - i2);
        int i9 = i8 & returnValue9;
        int returnValue10 = this.A00;
        if (returnValue10 == 8) {
            this.A00 = 0;
            int i10 = this.A02;
            int returnValue11 = this.A02;
            this.A02 = i10 + (A02(returnValue11 + 1) ? 2 : 1);
        }
        A01();
        return i9;
    }

    public final void A06() {
        int i2 = this.A00 + 1;
        this.A00 = i2;
        if (i2 == 8) {
            this.A00 = 0;
            this.A02 += A02(this.A02 + 1) ? 2 : 1;
        }
        A01();
    }

    public final void A07(int i2) {
        int i3 = this.A02;
        int i4 = i2 / 8;
        int oldByteOffset = this.A02;
        this.A02 = oldByteOffset + i4;
        int numBytes = this.A00;
        int oldByteOffset2 = i4 * 8;
        this.A00 = numBytes + (i2 - oldByteOffset2);
        int numBytes2 = this.A00;
        if (numBytes2 > 7) {
            int oldByteOffset3 = this.A02;
            this.A02 = oldByteOffset3 + 1;
            int oldByteOffset4 = this.A00;
            this.A00 = oldByteOffset4 - 8;
        }
        int numBytes3 = i3 + 1;
        while (numBytes3 <= oldByteOffset) {
            if (A02(numBytes3)) {
                int oldByteOffset5 = this.A02;
                this.A02 = oldByteOffset5 + 1;
                numBytes3 += 2;
            }
            numBytes3++;
        }
        A01();
    }

    public final void A08(byte[] bArr, int i2, int i3) {
        this.A03 = bArr;
        this.A02 = i2;
        this.A01 = i3;
        this.A00 = 0;
        A01();
    }

    public final boolean A09() {
        int i2 = this.A02;
        int leadingZeros = this.A00;
        int i3 = 0;
        while (initialBitOffset < initialByteOffset && !A0A()) {
            i3++;
        }
        int initialBitOffset = this.A02;
        int initialByteOffset = this.A01;
        boolean hitLimit = initialBitOffset == initialByteOffset;
        this.A02 = i2;
        this.A00 = leadingZeros;
        int initialBitOffset2 = A04[7].length();
        if (initialBitOffset2 == 20) {
            throw new RuntimeException();
        }
        A04[4] = "qlgz1R2XdR7h8Rrer08PAKYmOrQRjfIL";
        if (hitLimit) {
            return false;
        }
        int initialByteOffset2 = i3 * 2;
        return A0B(initialByteOffset2 + 1);
    }

    public final boolean A0A() {
        boolean returnValue = (this.A03[this.A02] & (128 >> this.A00)) != 0;
        A06();
        return returnValue;
    }

    public final boolean A0B(int i2) {
        int numBytes = this.A02;
        int oldByteOffset = i2 / 8;
        int i3 = this.A02 + oldByteOffset;
        int newBitOffset = (this.A00 + i2) - (oldByteOffset * 8);
        if (newBitOffset > 7) {
            i3++;
            newBitOffset -= 8;
        }
        int i4 = numBytes + 1;
        while (i4 <= i3 && i3 < this.A01) {
            if (A02(i4)) {
                i3++;
                int numBytes2 = A04[5].charAt(21);
                if (numBytes2 == 117) {
                    throw new RuntimeException();
                }
                String[] strArr = A04;
                strArr[2] = "qNIfVaT7niohBV4nPcXHWNnwvet2BOdk";
                strArr[6] = "8WraZM4RorbcJSgLTXU1u2Z8JWtChySX";
                i4 += 2;
            }
            i4++;
        }
        if (i3 >= this.A01) {
            return i3 == this.A01 && newBitOffset == 0;
        }
        return true;
    }
}
