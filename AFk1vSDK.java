package com.appsflyer.internal;

import defpackage.j2b;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFk1vSDK extends FilterInputStream {
    private final int AFAdRevenueData;
    private byte[] areAllFieldsValid;
    private int component1;
    private byte[] component2;
    private byte[] component3;
    private int[] component4;
    private int copy;
    private int copydefault;
    private AFk1sSDK getCurrencyIso4217Code;
    private final int getMediationNetwork;
    private final int getMonetizationNetwork;
    private int getRevenue;
    private int toString;

    private AFk1vSDK(InputStream inputStream, int[] iArr, byte[] bArr, int i2, boolean z, int i3, byte b) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.getRevenue = 1;
        this.copy = Integer.MAX_VALUE;
        int iMin = Math.min(Math.max(i2, 3), 16);
        this.getMonetizationNetwork = iMin;
        this.component3 = new byte[8];
        byte[] bArr2 = new byte[8];
        this.component2 = bArr2;
        this.areAllFieldsValid = new byte[8];
        this.component4 = new int[2];
        this.component1 = 8;
        this.toString = 8;
        this.copydefault = i3;
        if (i3 == 2) {
            System.arraycopy(bArr, 0, bArr2, 0, 8);
        }
        this.getCurrencyIso4217Code = new AFk1sSDK(iArr, iMin, true, false);
        this.AFAdRevenueData = 100;
        this.getMediationNetwork = 100;
    }

    private void getCurrencyIso4217Code() {
        if (this.copydefault == 2) {
            byte[] bArr = this.component3;
            System.arraycopy(bArr, 0, this.areAllFieldsValid, 0, bArr.length);
        }
        byte[] bArr2 = this.component3;
        int i2 = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i3 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i4 = this.getMonetizationNetwork;
        AFk1sSDK aFk1sSDK = this.getCurrencyIso4217Code;
        AFk1tSDK.getMonetizationNetwork(i2, i3, false, i4, aFk1sSDK.AFAdRevenueData, aFk1sSDK.getMediationNetwork, this.component4);
        int[] iArr = this.component4;
        int i5 = iArr[0];
        int i6 = iArr[1];
        byte[] bArr3 = this.component3;
        bArr3[0] = (byte) (i5 >> 24);
        bArr3[1] = (byte) (i5 >> 16);
        bArr3[2] = (byte) (i5 >> 8);
        bArr3[3] = (byte) i5;
        bArr3[4] = (byte) (i6 >> 24);
        bArr3[5] = (byte) (i6 >> 16);
        bArr3[6] = (byte) (i6 >> 8);
        bArr3[7] = (byte) i6;
        if (this.copydefault == 2) {
            for (int i7 = 0; i7 < 8; i7++) {
                byte[] bArr4 = this.component3;
                bArr4[i7] = (byte) (bArr4[i7] ^ this.component2[i7]);
            }
            byte[] bArr5 = this.areAllFieldsValid;
            System.arraycopy(bArr5, 0, this.component2, 0, bArr5.length);
        }
    }

    private int getRevenue() throws IOException {
        if (this.copy == Integer.MAX_VALUE) {
            this.copy = ((FilterInputStream) this).in.read();
        }
        if (this.component1 == 8) {
            byte[] bArr = this.component3;
            int i2 = this.copy;
            bArr[0] = (byte) i2;
            if (i2 < 0) {
                j2b.h("unexpected block size");
                return 0;
            }
            int i3 = 1;
            do {
                int i4 = ((FilterInputStream) this).in.read(this.component3, i3, 8 - i3);
                if (i4 <= 0) {
                    break;
                }
                i3 += i4;
            } while (i3 < 8);
            if (i3 < 8) {
                j2b.h("unexpected block size");
                return 0;
            }
            int i5 = this.AFAdRevenueData;
            if (i5 == this.getMediationNetwork) {
                getCurrencyIso4217Code();
            } else {
                if (this.getRevenue <= i5) {
                    getCurrencyIso4217Code();
                }
                int i6 = this.getRevenue;
                if (i6 < this.getMediationNetwork) {
                    this.getRevenue = i6 + 1;
                } else {
                    this.getRevenue = 1;
                }
            }
            int i7 = ((FilterInputStream) this).in.read();
            this.copy = i7;
            this.component1 = 0;
            this.toString = i7 < 0 ? 8 - (this.component3[7] & 255) : 8;
        }
        return this.toString;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getRevenue();
        return this.toString - this.component1;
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
            int i6 = this.component1;
            if (i6 >= this.toString) {
                if (i5 == i2) {
                    return -1;
                }
                return i3 - (i4 - i5);
            }
            byte[] bArr2 = this.component3;
            this.component1 = i6 + 1;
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
        int i2 = this.component1;
        if (i2 >= this.toString) {
            return -1;
        }
        byte[] bArr = this.component3;
        this.component1 = i2 + 1;
        return bArr[i2] & 255;
    }

    public AFk1vSDK(InputStream inputStream, int[] iArr, byte[] bArr, int i2, boolean z, int i3) throws IOException {
        this(inputStream, iArr, bArr, i2, false, i3, (byte) 0);
    }
}
