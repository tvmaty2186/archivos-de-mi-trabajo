package com.appsflyer.internal;

import defpackage.j2b;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFk1qSDK extends FilterInputStream {
    private int AFInAppEventType;
    private int AFKeystoreWrapper;
    private final byte[] areAllFieldsValid;
    private final byte[][] component1;
    private final int[] component2;
    private final int component3;
    private final int[] component4;
    private final int copy;
    private int copydefault;
    private final int equals;
    private int hashCode;
    private final byte[] toString;
    private static final byte[] getMediationNetwork = AFk1uSDK.getMonetizationNetwork;
    private static final int[] AFAdRevenueData = AFk1uSDK.getCurrencyIso4217Code;
    private static final int[] getCurrencyIso4217Code = AFk1uSDK.getMediationNetwork;
    private static final int[] getRevenue = AFk1uSDK.AFAdRevenueData;
    private static final int[] getMonetizationNetwork = AFk1uSDK.getRevenue;

    private AFk1qSDK(InputStream inputStream, int i2, byte[] bArr, byte[][] bArr2, byte b) {
        super(new BufferedInputStream(inputStream, 4096));
        this.component2 = new int[4];
        this.areAllFieldsValid = new byte[16];
        this.toString = new byte[16];
        this.copydefault = 1;
        this.hashCode = Integer.MAX_VALUE;
        this.AFKeystoreWrapper = 16;
        this.AFInAppEventType = 16;
        this.component3 = i2;
        this.component4 = AFk1uSDK.getMediationNetwork(bArr, i2);
        this.component1 = getMonetizationNetwork(bArr2);
        this.equals = 100;
        this.copy = 100;
    }

    private void AFAdRevenueData(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.component2;
        char c = 1;
        char c2 = 2;
        char c3 = '\b';
        char c4 = 3;
        int i2 = (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int[] iArr2 = this.component4;
        iArr[0] = i2 ^ iArr2[0];
        char c5 = 5;
        char c6 = 6;
        iArr[1] = ((((bArr[4] << 24) | ((bArr[5] & 255) << 16)) | ((bArr[6] & 255) << 8)) | (bArr[7] & 255)) ^ iArr2[1];
        iArr[2] = ((bArr[11] & 255) | (((bArr[8] << 24) | ((bArr[9] & 255) << 16)) | ((bArr[10] & 255) << 8))) ^ iArr2[2];
        char c7 = 14;
        iArr[3] = (((((bArr[13] & 255) << 16) | (bArr[12] << 24)) | ((bArr[14] & 255) << 8)) | (bArr[15] & 255)) ^ iArr2[3];
        int i3 = 1;
        int i4 = 4;
        while (i3 < this.component3) {
            int[] iArr3 = AFAdRevenueData;
            int[] iArr4 = this.component2;
            char c8 = c;
            byte[][] bArr3 = this.component1;
            byte[] bArr4 = bArr3[0];
            int i5 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = getCurrencyIso4217Code;
            byte[] bArr5 = bArr3[c8];
            char c9 = c2;
            int i6 = i5 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & 255];
            int[] iArr6 = getRevenue;
            byte[] bArr6 = bArr3[c9];
            char c10 = c4;
            int i7 = i6 ^ iArr6[(iArr4[bArr6[0]] >>> 8) & 255];
            int[] iArr7 = getMonetizationNetwork;
            byte[] bArr7 = bArr3[c10];
            char c11 = c3;
            int i8 = i7 ^ iArr7[iArr4[bArr7[0]] & 255];
            int[] iArr8 = this.component4;
            int i9 = i8 ^ iArr8[i4];
            char c12 = c7;
            char c13 = c5;
            int i10 = (((iArr3[iArr4[bArr4[c8]] >>> 24] ^ iArr5[(iArr4[bArr5[c8]] >>> 16) & 255]) ^ iArr6[(iArr4[bArr6[c8]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[c8]] & 255]) ^ iArr8[i4 + 1];
            int i11 = (((iArr3[iArr4[bArr4[c9]] >>> 24] ^ iArr5[(iArr4[bArr5[c9]] >>> 16) & 255]) ^ iArr6[(iArr4[bArr6[c9]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[c9]] & 255]) ^ iArr8[i4 + 2];
            int i12 = (((iArr3[iArr4[bArr4[c10]] >>> 24] ^ iArr5[(iArr4[bArr5[c10]] >>> 16) & 255]) ^ iArr6[(iArr4[bArr6[c10]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[c10]] & 255]) ^ iArr8[i4 + 3];
            iArr4[0] = i9;
            iArr4[c8] = i10;
            iArr4[c9] = i11;
            iArr4[c10] = i12;
            i3++;
            i4 += 4;
            c = c8;
            c2 = c9;
            c4 = c10;
            c3 = c11;
            c5 = c13;
            c7 = c12;
            c6 = c6;
        }
        char c14 = c;
        char c15 = c2;
        char c16 = c4;
        char c17 = c3;
        int[] iArr9 = this.component4;
        int i13 = iArr9[i4];
        byte[] bArr8 = getMediationNetwork;
        int[] iArr10 = this.component2;
        byte[][] bArr9 = this.component1;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i13 >>> 24));
        byte[] bArr11 = bArr9[c14];
        bArr2[c14] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & 255] ^ (i13 >>> 16));
        byte[] bArr12 = bArr9[c15];
        bArr2[c15] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & 255] ^ (i13 >>> 8));
        byte[] bArr13 = bArr9[c16];
        bArr2[c16] = (byte) (i13 ^ bArr8[iArr10[bArr13[0]] & 255]);
        int i14 = iArr9[i4 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[c14]] >>> 24] ^ (i14 >>> 24));
        bArr2[c5] = (byte) (bArr8[(iArr10[bArr11[c14]] >>> 16) & 255] ^ (i14 >>> 16));
        bArr2[c6] = (byte) (bArr8[(iArr10[bArr12[c14]] >>> 8) & 255] ^ (i14 >>> 8));
        bArr2[7] = (byte) (i14 ^ bArr8[iArr10[bArr13[c14]] & 255]);
        int i15 = iArr9[i4 + 2];
        bArr2[c17] = (byte) (bArr8[iArr10[bArr10[c15]] >>> 24] ^ (i15 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[c15]] >>> 16) & 255] ^ (i15 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[c15]] >>> 8) & 255] ^ (i15 >>> 8));
        bArr2[11] = (byte) (i15 ^ bArr8[iArr10[bArr13[c15]] & 255]);
        int i16 = iArr9[i4 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[c16]] >>> 24] ^ (i16 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[c16]] >>> 16) & 255] ^ (i16 >>> 16));
        bArr2[c7] = (byte) (bArr8[(iArr10[bArr12[c16]] >>> 8) & 255] ^ (i16 >>> 8));
        bArr2[15] = (byte) (bArr8[iArr10[bArr13[c16]] & 255] ^ i16);
    }

    private int getMonetizationNetwork() throws IOException {
        if (this.hashCode == Integer.MAX_VALUE) {
            this.hashCode = ((FilterInputStream) this).in.read();
        }
        if (this.AFKeystoreWrapper == 16) {
            byte[] bArr = this.areAllFieldsValid;
            int i2 = this.hashCode;
            bArr[0] = (byte) i2;
            if (i2 < 0) {
                j2b.h("unexpected block size");
                return 0;
            }
            int i3 = 1;
            do {
                int i4 = ((FilterInputStream) this).in.read(this.areAllFieldsValid, i3, 16 - i3);
                if (i4 <= 0) {
                    break;
                }
                i3 += i4;
            } while (i3 < 16);
            if (i3 < 16) {
                j2b.h("unexpected block size");
                return 0;
            }
            int i5 = this.equals;
            if (i5 == this.copy) {
                AFAdRevenueData(this.areAllFieldsValid, this.toString);
            } else {
                int i6 = this.copydefault;
                byte[] bArr2 = this.areAllFieldsValid;
                if (i6 <= i5) {
                    AFAdRevenueData(bArr2, this.toString);
                } else {
                    System.arraycopy(bArr2, 0, this.toString, 0, bArr2.length);
                }
                int i7 = this.copydefault;
                if (i7 < this.copy) {
                    this.copydefault = i7 + 1;
                } else {
                    this.copydefault = 1;
                }
            }
            int i8 = ((FilterInputStream) this).in.read();
            this.hashCode = i8;
            this.AFKeystoreWrapper = 0;
            this.AFInAppEventType = i8 < 0 ? 16 - (this.toString[15] & 255) : 16;
        }
        return this.AFInAppEventType;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getMonetizationNetwork();
        return this.AFInAppEventType - this.AFKeystoreWrapper;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i2) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            getMonetizationNetwork();
            int i6 = this.AFKeystoreWrapper;
            if (i6 >= this.AFInAppEventType) {
                if (i5 == i2) {
                    return -1;
                }
                return i3 - (i4 - i5);
            }
            byte[] bArr2 = this.toString;
            this.AFKeystoreWrapper = i6 + 1;
            bArr[i5] = bArr2[i6];
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = 0;
        while (j2 < j && read() != -1) {
            j2++;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        getMonetizationNetwork();
        int i2 = this.AFKeystoreWrapper;
        if (i2 >= this.AFInAppEventType) {
            return -1;
        }
        byte[] bArr = this.toString;
        this.AFKeystoreWrapper = i2 + 1;
        return bArr[i2] & 255;
    }

    public AFk1qSDK(InputStream inputStream, int i2, byte[] bArr, byte[][] bArr2) {
        this(inputStream, i2, bArr, bArr2, (byte) 0);
    }

    private static byte[][] getMonetizationNetwork(byte[][] bArr) {
        byte[][] bArr2 = new byte[bArr.length][];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr2[i2] = new byte[bArr[i2].length];
            int i3 = 0;
            while (true) {
                byte[] bArr3 = bArr[i2];
                if (i3 < bArr3.length) {
                    bArr2[i2][bArr3[i3]] = (byte) i3;
                    i3++;
                }
            }
        }
        return bArr2;
    }
}
