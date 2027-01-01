package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OC implements InterfaceC1649ch {
    public static byte[] A06;
    public static String[] A07 = {"PahcxQEjsm7nWiAGfKA0s9Z8ehxfTyD7", "khchdWyhC3LruOr6lswPp47Tdx1XVi9Q", "PHjUuC9odwRlx209E5wPDT3TYRvN1c2J", "kheAEn4IU3EoVHqb0zIUPlScI42kccyE", "Vnq4DwsxrxxViksnhLlfyKdKnPJfqDp8", "EpM8gpL3PaAF0ukdzfwToTihGon54bgi", "296fAA6HH6ETbj19OFpoPwKNwJQYqoU2", "zODTrbU8fTugRGwwCEVELBReBCv4K7jD"};
    public int A00;
    public int A01;
    public long A02 = C.TIME_UNSET;
    public boolean A03;
    public final List<C1666cy> A04;
    public final ZP[] A05;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            byte b = bArrCopyOfRange[i5];
            String[] strArr = A07;
            if (strArr[2].charAt(29) == strArr[4].charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[3] = "QFs5MHap4BAC0RMiP9GwzAUYPG3tGlSO";
            strArr2[7] = "DSro16b4yiFiIZzzKMdst89KHzJdjiZt";
            bArrCopyOfRange[i5] = (byte) ((b - i4) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{0, 15, 15, 11, 8, 2, 0, 19, 8, 14, 13, -50, 3, 21, 1, 18, 20, 1, 18};
    }

    static {
        A01();
    }

    public OC(List<C1666cy> list) {
        this.A04 = list;
        this.A05 = new ZP[list.size()];
    }

    private boolean A02(C1153Mk c1153Mk, int i2) {
        if (c1153Mk.A07() == 0) {
            return false;
        }
        if (c1153Mk.A0I() != i2) {
            this.A03 = false;
        }
        this.A00--;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void A5j(C1153Mk c1153Mk) {
        if (this.A03) {
            if (this.A00 == 2 && !A02(c1153Mk, 32)) {
                return;
            }
            if (this.A00 == 1 && !A02(c1153Mk, 0)) {
                return;
            }
            int iA09 = c1153Mk.A09();
            int iA07 = c1153Mk.A07();
            for (ZP zp : this.A05) {
                c1153Mk.A0f(iA09);
                zp.AK9(c1153Mk, iA07);
            }
            int dataPosition = this.A01;
            this.A01 = dataPosition + iA07;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void A6B(InterfaceC1453Yw interfaceC1453Yw, C1670d2 c1670d2) {
        for (int i2 = 0; i2 < i; i2++) {
            C1666cy c1666cy = this.A04.get(i2);
            c1670d2.A05();
            ZP zpALm = interfaceC1453Yw.ALm(c1670d2.A03(), 3);
            zpALm.A7E(new C1098Ke().A0y(c1670d2.A04()).A11(A00(0, 19, 75)).A12(Collections.singletonList(c1666cy.A02)).A10(c1666cy.A01).A14());
            this.A05[i2] = zpALm;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void AI2() {
        if (this.A03) {
            if (this.A02 != C.TIME_UNSET) {
                for (ZP zp : this.A05) {
                    zp.AKC(this.A02, 1, this.A01, 0, null);
                }
            }
            this.A03 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void AI3(long j, int i2) {
        if ((i2 & 4) == 0) {
            return;
        }
        this.A03 = true;
        if (j != C.TIME_UNSET) {
            this.A02 = j;
        }
        this.A01 = 0;
        this.A00 = 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1649ch
    public final void AKN() {
        this.A03 = false;
        this.A02 = C.TIME_UNSET;
    }
}
