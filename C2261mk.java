package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2261mk {
    public static int A03;
    public static byte[] A04;
    public C2260mj A00;
    public boolean A01;
    public final File A02;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{27, 54, 62, 65, 58, 57, -11, 73, 68, -11, 57, 58, 65, 58, 73, 58, -11, 59, 62, 65, 58, -11, -4, -6, 72, -63, -28, -25, -32, -101, -94, -96, -18, -94, -101, -28, -18, -101, -23, -22, -17, -101, -36, -101, -19, -32, -36, -33, -36, -35, -25, -32, -101, -31, -28, -25, -32, 24, 61, 69, 48, 59, 56, 51, -17, 53, 52, 67, 50, 55, -17, 66, 67, 48, 65, 67, -17, 56, 61, 51, 52, 71, 9, -17, -12, 51, -66, -47, -49, -37, -34, -48, -116, -46, -43, -40, -47, -116, -51, -40, -34, -47, -51, -48, -27, -116, -48, -43, -33, -36, -37, -33, -47, -48};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A05() throws IOException {
        return A00().A00;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized C2252mb A06(int i2, byte[] bArr, int i3, int[] iArr, int i4) throws IOException {
        C2260mj c2260mjA00 = A00();
        int i5 = 1;
        if (i2 < 0) {
            throw new IOException(String.format(Locale.US, A01(57, 29, 114), Integer.valueOf(i2)));
        }
        int i6 = i2;
        int i7 = 0;
        long j = -1;
        boolean z = false;
        while (i6 < c2260mjA00.A00) {
            if ((i6 - i2) + i4 >= iArr.length) {
                z = true;
                break;
            }
            long j2 = c2260mjA00.A03[i6];
            long j3 = (i6 == c2260mjA00.A00 - i5 ? c2260mjA00.A01 : c2260mjA00.A03[i6 + 1]) - j2;
            if (j == -1) {
                j = j2;
            }
            if (((int) j3) + i7 + i3 > bArr.length) {
                z = true;
                break;
            }
            i7 += (int) j3;
            iArr[(i6 - i2) + i4] = (int) j3;
            i6++;
            i5 = 1;
        }
        if (i6 <= i2) {
            return new C2252mb(z ? EnumC2251ma.A03 : EnumC2251ma.A04, i2, i2, 0);
        }
        c2260mjA00.A02.seek(j);
        c2260mjA00.A02.read(bArr, i3, i7);
        return new C2252mb(EnumC2251ma.A02, i2, i6, i7);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized boolean A09(byte[] bArr) throws IOException {
        C2260mj c2260mjA00 = A00();
        if (A05() == A03) {
            return false;
        }
        A03(c2260mjA00.A00, c2260mjA00.A01);
        A04(c2260mjA00.A01, bArr);
        c2260mjA00.A02.getFD().sync();
        c2260mjA00.A00++;
        c2260mjA00.A01 += (long) bArr.length;
        return true;
    }

    static {
        A02();
        A03 = 1000;
    }

    public C2261mk(File file) throws IOException {
        this.A02 = file;
        if (!file.exists()) {
            this.A00 = C2260mj.A03(file);
        } else if (!file.isFile()) {
            throw new IOException(String.format(Locale.US, A01(25, 32, 30), file.getCanonicalPath()));
        }
    }

    private C2260mj A00() throws IOException {
        if (!this.A01) {
            if (this.A00 == null) {
                this.A00 = C2260mj.A04(this.A02);
            }
            return this.A00;
        }
        throw new IOException(A01(86, 28, 15));
    }

    private void A03(int i2, long j) throws IOException {
        this.A00.A03[i2] = j;
        this.A00.A02.seek(C2260mj.A02(i2));
        this.A00.A02.writeLong(j);
    }

    private void A04(long j, byte[] bArr) throws IOException {
        this.A00.A02.seek(j);
        this.A00.A02.write(bArr);
    }

    public final synchronized void A07() throws IOException {
        this.A01 = true;
        if (this.A00 == null) {
            return;
        }
        RandomAccessFile randomAccessFile = this.A00.A02;
        this.A00 = null;
        randomAccessFile.close();
    }

    public final synchronized void A08() throws IOException {
        if (!this.A01) {
            A07();
            if (!this.A02.delete()) {
                throw new IOException(String.format(Locale.US, A01(0, 25, 120), this.A02.getCanonicalPath()));
            }
        } else {
            throw new IOException(A01(86, 28, 15));
        }
    }
}
