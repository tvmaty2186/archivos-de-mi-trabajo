package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class O8 implements InterfaceC1649ch {
    public static byte[] A0F;
    public static String[] A0G = {"5E2Ruv", "As2lK0wpv7EAotnDV0zySIEdp7rDAuRR", "zJq1SqXcVRZcYNSBAed6ZEYj5mJqLWdW", "HU", "Au", "wBYdOmQ4YddSL8awfUza1VzNpagTxGES", "j0tpPR2yAFbckVJ9RgjjaoWQaPtBZ6oF", "tmCUrPRgE7mum4Ug"};
    public long A01;
    public ZP A02;
    public C1656co A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final C1663cv A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean[] A0E = new boolean[3];
    public final C1658cq A0A = new C1658cq(7, 128);
    public final C1658cq A08 = new C1658cq(8, 128);
    public final C1658cq A09 = new C1658cq(6, 128);
    public long A00 = C.TIME_UNSET;
    public final C1153Mk A07 = new C1153Mk();

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0G;
            if (strArr[1].charAt(18) != strArr[5].charAt(18)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[4] = "uL";
            strArr2[3] = "GM";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 8);
            i5++;
        }
    }

    public static void A02() {
        A0F = new byte[]{-26, -39, -44, -43, -33, -97, -47, -26, -45};
    }

    static {
        A02();
    }

    public O8(C1663cv c1663cv, boolean z, boolean z2) {
        this.A0B = c1663cv;
        this.A0C = z;
        this.A0D = z2;
    }

    @EnsuresNonNull
    private void A01() {
        AbstractC1131Ln.A02(this.A02);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:27:0x0143  */
    /* JADX WARN: Code duplicated, block: B:30:0x017e  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @RequiresNonNull
    private void A03(long j, int i2, int i3, long j2) {
        boolean sampleIsKeyFrame;
        C1658cq c1658cq;
        String[] strArr;
        if (!this.A05 || this.A03.A06()) {
            this.A0A.A04(i3);
            this.A08.A04(i3);
            if (!this.A05) {
                if (this.A0A.A03()) {
                    C1658cq c1658cq2 = this.A08;
                    String[] strArr2 = A0G;
                    if (strArr2[2].charAt(16) != strArr2[6].charAt(16)) {
                        String[] strArr3 = A0G;
                        strArr3[4] = "6Y";
                        strArr3[3] = "7O";
                        if (c1658cq2.A03()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Arrays.copyOf(this.A0A.A01, this.A0A.A00));
                            arrayList.add(Arrays.copyOf(this.A08.A01, this.A08.A00));
                            ZD zdA09 = ZE.A09(this.A0A.A01, 3, this.A0A.A00);
                            ZC zcA07 = ZE.A07(this.A08.A01, 3, this.A08.A00);
                            this.A02.A7E(new C1098Ke().A0y(this.A04).A11(A00(0, 9, 104)).A0w(Lv.A01(zdA09.A08, zdA09.A01, zdA09.A04)).A0r(zdA09.A0A).A0f(zdA09.A03).A0Y(zdA09.A00).A12(arrayList).A14());
                            this.A05 = true;
                            this.A03.A04(zdA09);
                            this.A03.A03(zcA07);
                            this.A0A.A00();
                            this.A08.A00();
                        }
                    }
                }
            } else if (this.A0A.A03()) {
                this.A03.A04(ZE.A09(this.A0A.A01, 3, this.A0A.A00));
                this.A0A.A00();
            } else if (this.A08.A03()) {
                this.A03.A03(ZE.A07(this.A08.A01, 3, this.A08.A00));
                this.A08.A00();
            }
            if (this.A09.A04(i3)) {
                c1658cq = this.A09;
                strArr = A0G;
                if (strArr[4].length() == strArr[3].length()) {
                    String[] strArr4 = A0G;
                    strArr4[4] = "yn";
                    strArr4[3] = "8M";
                    this.A07.A0j(this.A09.A01, ZE.A02(c1658cq.A01, this.A09.A00));
                    this.A07.A0f(4);
                    this.A0B.A02(j2, this.A07);
                }
            }
            sampleIsKeyFrame = this.A03.A07(j, i2, this.A05, this.A06);
            if (sampleIsKeyFrame) {
                this.A06 = false;
                return;
            }
            return;
        }
        if (this.A09.A04(i3)) {
            c1658cq = this.A09;
            strArr = A0G;
            if (strArr[4].length() == strArr[3].length()) {
                String[] strArr5 = A0G;
                strArr5[4] = "yn";
                strArr5[3] = "8M";
                this.A07.A0j(this.A09.A01, ZE.A02(c1658cq.A01, this.A09.A00));
                this.A07.A0f(4);
                this.A0B.A02(j2, this.A07);
            }
        }
        sampleIsKeyFrame = this.A03.A07(j, i2, this.A05, this.A06);
        if (sampleIsKeyFrame) {
            this.A06 = false;
            return;
        }
        return;
        throw new RuntimeException();
    }

    @RequiresNonNull
    private void A04(long j, int i2, long j2) {
        if (!this.A05 || this.A03.A06()) {
            this.A0A.A01(i2);
            this.A08.A01(i2);
        }
        this.A09.A01(i2);
        this.A03.A02(j, i2, j2);
    }

    @RequiresNonNull
    private void A05(byte[] bArr, int i2, int i3) {
        if (!this.A05 || this.A03.A06()) {
            this.A0A.A02(bArr, i2, i3);
            this.A08.A02(bArr, i2, i3);
        }
        this.A09.A02(bArr, i2, i3);
        this.A03.A05(bArr, i2, i3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void A5j(C1153Mk c1153Mk) {
        int i2;
        A01();
        int limit = c1153Mk.A09();
        int iA0A = c1153Mk.A0A();
        byte[] bArrA0l = c1153Mk.A0l();
        long j = this.A01;
        int offset = c1153Mk.A07();
        this.A01 = j + ((long) offset);
        ZP zp = this.A02;
        int offset2 = c1153Mk.A07();
        zp.AK9(c1153Mk, offset2);
        while (true) {
            int iA04 = ZE.A04(bArrA0l, limit, iA0A, this.A0E);
            if (iA04 == iA0A) {
                A05(bArrA0l, limit, iA0A);
                return;
            }
            int nalUnitType = ZE.A01(bArrA0l, iA04);
            int i3 = iA04 - limit;
            if (i3 > 0) {
                A05(bArrA0l, limit, iA04);
            }
            int i4 = iA0A - iA04;
            long j2 = this.A01 - ((long) i4);
            if (i3 < 0) {
                i2 = -i3;
                String[] strArr = A0G;
                if (strArr[1].charAt(18) != strArr[5].charAt(18)) {
                    throw new RuntimeException();
                }
                A0G[7] = "QwZGDBNPEFP2lUdc";
            } else {
                i2 = 0;
            }
            A03(j2, i4, i2, this.A00);
            A04(j2, nalUnitType, this.A00);
            limit = iA04 + 3;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void A6B(InterfaceC1453Yw interfaceC1453Yw, C1670d2 c1670d2) {
        c1670d2.A05();
        this.A04 = c1670d2.A04();
        this.A02 = interfaceC1453Yw.ALm(c1670d2.A03(), 2);
        this.A03 = new C1656co(this.A02, this.A0C, this.A0D);
        this.A0B.A03(interfaceC1453Yw, c1670d2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void AI2() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void AI3(long j, int i2) {
        if (j != C.TIME_UNSET) {
            this.A00 = j;
        }
        this.A06 |= (i2 & 2) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void AKN() {
        this.A01 = 0L;
        this.A06 = false;
        this.A00 = C.TIME_UNSET;
        ZE.A0H(this.A0E);
        this.A0A.A00();
        this.A08.A00();
        this.A09.A00();
        if (this.A03 != null) {
            this.A03.A01();
        }
    }
}
