package com.facebook.ads.redexgen.X;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class V7 {
    public static String[] A07 = {"mW7OOoPen6v8lIS9gRjPOcLgr19PV69b", "4II", "OpY0PDcxd4YQUiLGm1", "pWnzAU", "iBjHb9", "ttct0QJuk4n7ZDwV2TPNE35XfY4Y", "IcvegCSF7knR6vORhUHkyFsVormUfrvR", "Q8IlWw1jKWrGiTCJkPxPTl0LJBPxPB"};
    public long A00;
    public C1264Rd A01;
    public C1264Rd A02;
    public C1264Rd A03;
    public final int A04;
    public final C1153Mk A05 = new C1153Mk(32);
    public final InterfaceC1396Wm A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1264Rd A04(C1264Rd c1264Rd, T2 t2, V9 v9, C1153Mk c1153Mk) {
        int iA0M;
        long j = v9.A01;
        c1153Mk.A0d(1);
        C1264Rd c1264RdA03 = A03(c1264Rd, j, c1153Mk.A0l(), 1);
        long j2 = j + 1;
        byte b = c1153Mk.A0l()[0];
        boolean z = (b & 128) != 0;
        int i2 = b & 127;
        C1183No c1183No = t2.A05;
        if (c1183No.A04 == null) {
            c1183No.A04 = new byte[16];
        } else {
            Arrays.fill(c1183No.A04, (byte) 0);
        }
        C1264Rd c1264RdA04 = A03(c1264RdA03, j2, c1183No.A04, i2);
        long j3 = j2 + ((long) i2);
        if (z) {
            c1153Mk.A0d(2);
            c1264RdA04 = A03(c1264RdA04, j3, c1153Mk.A0l(), 2);
            j3 += 2;
            iA0M = c1153Mk.A0M();
        } else {
            iA0M = 1;
        }
        int[] iArr = c1183No.A06;
        if (iArr == null || iArr.length < iA0M) {
            iArr = new int[iA0M];
        }
        int[] iArr2 = c1183No.A07;
        if (iArr2 == null || iArr2.length < iA0M) {
            iArr2 = new int[iA0M];
        }
        if (z) {
            int i3 = iA0M * 6;
            c1153Mk.A0d(i3);
            c1264RdA04 = A03(c1264RdA04, j3, c1153Mk.A0l(), i3);
            j3 += (long) i3;
            c1153Mk.A0f(0);
            for (int i4 = 0; i4 < iA0M; i4++) {
                iArr[i4] = c1153Mk.A0M();
                iArr2[i4] = c1153Mk.A0L();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = v9.A00 - ((int) (j3 - v9.A01));
        }
        ZN zn = (ZN) N1.A0f(v9.A02);
        c1183No.A02(iA0M, iArr, iArr2, zn.A03, c1183No.A04, zn.A01, zn.A02, zn.A00);
        int i5 = (int) (j3 - v9.A01);
        v9.A01 += (long) i5;
        v9.A00 -= i5;
        return c1264RdA04;
    }

    public V7(InterfaceC1396Wm interfaceC1396Wm) {
        this.A06 = interfaceC1396Wm;
        this.A04 = interfaceC1396Wm.A8u();
        this.A01 = new C1264Rd(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
    }

    private int A00(int i2) {
        if (this.A03.A03 == null) {
            this.A03.A03(this.A06.A4Z(), new C1264Rd(this.A03.A00, this.A04));
        }
        return Math.min(i2, (int) (this.A03.A00 - this.A00));
    }

    public static C1264Rd A01(C1264Rd c1264Rd, long j) {
        while (j >= c1264Rd.A00) {
            c1264Rd = c1264Rd.A02;
        }
        return c1264Rd;
    }

    public static C1264Rd A02(C1264Rd c1264Rd, long j, ByteBuffer byteBuffer, int i2) {
        C1264Rd c1264RdA01 = A01(c1264Rd, j);
        while (i2 > 0) {
            int remaining = (int) (c1264RdA01.A00 - j);
            int iMin = Math.min(i2, remaining);
            byte[] bArr = c1264RdA01.A03.A01;
            int remaining2 = c1264RdA01.A00(j);
            byteBuffer.put(bArr, remaining2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == c1264RdA01.A00) {
                c1264RdA01 = c1264RdA01.A02;
            }
        }
        return c1264RdA01;
    }

    public static C1264Rd A03(C1264Rd c1264Rd, long j, byte[] bArr, int i2) {
        C1264Rd c1264RdA01 = A01(c1264Rd, j);
        int i3 = i2;
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (c1264RdA01.A00 - j));
            byte[] bArr2 = c1264RdA01.A03.A01;
            int toCopy = c1264RdA01.A00(j);
            int remaining = i2 - i3;
            System.arraycopy(bArr2, toCopy, bArr, remaining, iMin);
            i3 -= iMin;
            j += (long) iMin;
            if (j == c1264RdA01.A00) {
                c1264RdA01 = c1264RdA01.A02;
            }
        }
        return c1264RdA01;
    }

    public static C1264Rd A05(C1264Rd c1264Rd, T2 t2, V9 v9, C1153Mk c1153Mk) {
        if (t2.A0E()) {
            c1264Rd = A04(c1264Rd, t2, v9, c1153Mk);
        }
        if (t2.A03()) {
            c1153Mk.A0d(4);
            C1264Rd c1264RdA03 = A03(c1264Rd, v9.A01, c1153Mk.A0l(), 4);
            int iA0L = c1153Mk.A0L();
            v9.A01 += 4;
            v9.A00 -= 4;
            t2.A0C(iA0L);
            C1264Rd c1264RdA02 = A02(c1264RdA03, v9.A01, t2.A02, iA0L);
            v9.A01 += (long) iA0L;
            v9.A00 -= iA0L;
            t2.A0D(v9.A00);
            return A02(c1264RdA02, v9.A01, t2.A03, v9.A00);
        }
        t2.A0C(v9.A00);
        return A02(c1264Rd, v9.A01, t2.A02, v9.A00);
    }

    private void A06(int i2) {
        this.A00 += (long) i2;
        if (this.A00 == this.A03.A00) {
            this.A03 = this.A03.A02;
        }
    }

    private void A07(C1264Rd c1264Rd) {
        if (c1264Rd.A03 == null) {
            return;
        }
        this.A06.AIs(c1264Rd);
        c1264Rd.A01();
    }

    public final int A08(KR kr, int i2, boolean z) throws IOException {
        int i3 = kr.read(this.A03.A03.A01, this.A03.A00(this.A00), A00(i2));
        if (i3 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        A06(i3);
        return i3;
    }

    public final long A09() {
        return this.A00;
    }

    public final void A0A() {
        A07(this.A01);
        this.A01.A02(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
        this.A00 = 0L;
        this.A06.ALn();
    }

    public final void A0B() {
        this.A02 = this.A01;
    }

    public final void A0C(long j) {
        if (j == -1) {
            return;
        }
        while (j >= this.A01.A00) {
            InterfaceC1396Wm interfaceC1396Wm = this.A06;
            C1394Wk c1394Wk = this.A01.A03;
            String[] strArr = A07;
            if (strArr[4].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            A07[1] = "FHIHsn1zJK";
            interfaceC1396Wm.AIr(c1394Wk);
            this.A01 = this.A01.A01();
        }
        if (this.A02.A01 < this.A01.A01) {
            this.A02 = this.A01;
        }
    }

    public final void A0D(C1153Mk c1153Mk, int i2) {
        while (i2 > 0) {
            int iA00 = A00(i2);
            byte[] bArr = this.A03.A03.A01;
            int bytesAppended = this.A03.A00(this.A00);
            c1153Mk.A0k(bArr, bytesAppended, iA00);
            i2 -= iA00;
            A06(iA00);
        }
    }

    public final void A0E(T2 t2, V9 v9) {
        A05(this.A02, t2, v9, this.A05);
    }

    public final void A0F(T2 t2, V9 v9) {
        this.A02 = A05(this.A02, t2, v9, this.A05);
    }
}
