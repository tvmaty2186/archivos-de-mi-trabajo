package com.appsflyer.internal;

import defpackage.j2b;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFk1oSDK extends FilterInputStream {
    private static final short getMonetizationNetwork = (short) (Math.pow(2.0d, 15.0d) * (Math.sqrt(5.0d) - 1.0d));
    private byte[] AFAdRevenueData;
    private int AFInAppEventType;
    private int areAllFieldsValid;
    private int component1;
    private int component2;
    private int component3;
    private int component4;
    private int copy;
    private int copydefault;
    private final int equals;
    private int getCurrencyIso4217Code;
    private byte[] getMediationNetwork;
    private byte[] getRevenue;
    private final int hashCode;
    private int toString;

    private AFk1oSDK(InputStream inputStream, int[] iArr, int i2, byte[] bArr, int i3, int i4, byte b) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.component4 = Integer.MAX_VALUE;
        this.AFInAppEventType = 1;
        this.AFAdRevenueData = new byte[8];
        this.getMediationNetwork = new byte[8];
        this.getRevenue = new byte[8];
        this.getCurrencyIso4217Code = 8;
        this.component3 = 8;
        this.areAllFieldsValid = Math.min(Math.max(i3, 5), 16);
        this.component2 = i4;
        if (i4 == 3) {
            System.arraycopy(bArr, 0, this.getMediationNetwork, 0, 8);
        }
        long j = (((long) iArr[1]) & 4294967295L) | ((((long) iArr[0]) & 4294967295L) << 32);
        if (i2 == 0) {
            this.component1 = (int) j;
            long j2 = j >> 3;
            short s = getMonetizationNetwork;
            this.copy = (int) ((((long) s) * j2) >> 32);
            this.copydefault = (int) (j >> 32);
            this.toString = (int) (j2 + ((long) s));
        } else {
            int i5 = (int) j;
            this.component1 = i5;
            this.copy = i5 * i2;
            this.copydefault = i2 ^ i5;
            this.toString = (int) (j >> 32);
        }
        this.hashCode = 100;
        this.equals = 100;
    }

    private void getCurrencyIso4217Code() {
        if (this.component2 == 3) {
            byte[] bArr = this.AFAdRevenueData;
            System.arraycopy(bArr, 0, this.getRevenue, 0, bArr.length);
        }
        byte[] bArr2 = this.AFAdRevenueData;
        boolean z = true;
        char c = 2;
        int i2 = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i3 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i4 = 0;
        while (true) {
            int i5 = this.areAllFieldsValid;
            if (i4 >= i5) {
                break;
            }
            short s = getMonetizationNetwork;
            i3 -= ((((i5 - i4) * s) + i2) ^ ((i2 << 4) + this.copydefault)) ^ ((i2 >>> 5) + this.toString);
            i2 -= (((i3 << 4) + this.component1) ^ (((i5 - i4) * s) + i3)) ^ ((i3 >>> 5) + this.copy);
            i4++;
            c = c;
            z = z;
        }
        byte[] bArr3 = this.AFAdRevenueData;
        bArr3[0] = (byte) (i2 >> 24);
        bArr3[z ? 1 : 0] = (byte) (i2 >> 16);
        bArr3[c] = (byte) (i2 >> 8);
        bArr3[3] = (byte) i2;
        bArr3[4] = (byte) (i3 >> 24);
        bArr3[5] = (byte) (i3 >> 16);
        bArr3[6] = (byte) (i3 >> 8);
        bArr3[7] = (byte) i3;
        if (this.component2 == 3) {
            for (int i6 = 0; i6 < 8; i6++) {
                byte[] bArr4 = this.AFAdRevenueData;
                bArr4[i6] = (byte) (bArr4[i6] ^ this.getMediationNetwork[i6]);
            }
            byte[] bArr5 = this.getRevenue;
            System.arraycopy(bArr5, 0, this.getMediationNetwork, 0, bArr5.length);
        }
    }

    private int getRevenue() throws IOException {
        if (this.component4 == Integer.MAX_VALUE) {
            this.component4 = ((FilterInputStream) this).in.read();
        }
        if (this.getCurrencyIso4217Code == 8) {
            byte[] bArr = this.AFAdRevenueData;
            int i2 = this.component4;
            bArr[0] = (byte) i2;
            if (i2 < 0) {
                j2b.h("unexpected block size");
                return 0;
            }
            int i3 = 1;
            do {
                int i4 = ((FilterInputStream) this).in.read(this.AFAdRevenueData, i3, 8 - i3);
                if (i4 <= 0) {
                    break;
                }
                i3 += i4;
            } while (i3 < 8);
            if (i3 < 8) {
                j2b.h("unexpected block size");
                return 0;
            }
            int i5 = this.hashCode;
            if (i5 == this.equals) {
                getCurrencyIso4217Code();
            } else {
                if (this.AFInAppEventType <= i5) {
                    getCurrencyIso4217Code();
                }
                int i6 = this.AFInAppEventType;
                if (i6 < this.equals) {
                    this.AFInAppEventType = i6 + 1;
                } else {
                    this.AFInAppEventType = 1;
                }
            }
            int i7 = ((FilterInputStream) this).in.read();
            this.component4 = i7;
            this.getCurrencyIso4217Code = 0;
            this.component3 = i7 < 0 ? 8 - (this.AFAdRevenueData[7] & 255) : 8;
        }
        return this.component3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getRevenue();
        return this.component3 - this.getCurrencyIso4217Code;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            getRevenue();
            int i6 = this.getCurrencyIso4217Code;
            if (i6 >= this.component3) {
                if (i5 == i2) {
                    return -1;
                }
                return i3 - (i4 - i5);
            }
            byte[] bArr2 = this.AFAdRevenueData;
            this.getCurrencyIso4217Code = i6 + 1;
            bArr[i5] = bArr2[i6];
        }
        return i3;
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
    public final int read() throws IOException {
        getRevenue();
        int i2 = this.getCurrencyIso4217Code;
        if (i2 >= this.component3) {
            return -1;
        }
        byte[] bArr = this.AFAdRevenueData;
        this.getCurrencyIso4217Code = i2 + 1;
        return bArr[i2] & 255;
    }

    public AFk1oSDK(InputStream inputStream, int[] iArr, int i2, byte[] bArr, int i3, int i4) throws IOException {
        this(inputStream, iArr, i2, bArr, i3, i4, (byte) 0);
    }
}
