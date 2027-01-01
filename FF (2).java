package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class FF implements InterfaceC2595sE {
    public static byte[] A01;
    public static String[] A02 = {"nV", "0i4Wqrqqd8V", "SjjlSsHq4luZ", "UY2G1G5tdkkQRCLDawUW8PMELrtkam", "x8YzSsjyce", "sMLSYBAewXVAxhh2DbXf8YHA5QSbjC", "Z41BjwW", "WlPnbv1jMaDivlCQdRIz8mOz1GWjjHLQ"};
    public final /* synthetic */ AbstractC2593sC A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-29, -17, -19, -82, -26, -31, -29, -27, -30, -17, -17, -21, -82, -31, -28, -13, -82, -31, -28, -14, -27, -16, -17, -14, -12, -23, -18, -25, -82, -58, -55, -50, -55, -45, -56, -33, -63, -60, -33, -46, -59, -48, -49, -46, -44, -55, -50, -57, -33, -58, -52, -49, -41};
        String[] strArr = A02;
        if (strArr[4].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        A02[7] = "41BFLxMtpa8zSeOoPh8lyezFWRN0z1Os";
    }

    static {
        A01();
    }

    public FF(AbstractC2593sC abstractC2593sC) {
        this.A00 = abstractC2593sC;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2595sE
    public final void A5c() {
        if (this.A00.A09 == null) {
            return;
        }
        this.A00.A09.A5C(A00(0, 53, 17));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC2595sE
    public final void A5d() {
        this.A00.A0P();
        if (this.A00.A0A != null) {
            this.A00.A0A.AGp(true);
        }
        if (this.A00.A05 != null) {
            InterfaceC2592sB interfaceC2592sB = this.A00.A05;
            String[] strArr = A02;
            if (strArr[4].length() != strArr[1].length()) {
                A02[2] = "wiJwg3n4JCc";
                interfaceC2592sB.ADn();
                this.A00.A0E();
                if (A02[2].length() != 19) {
                    A02[6] = "OhUE2NP";
                    return;
                }
            }
        } else {
            this.A00.A0E();
            if (A02[2].length() != 19) {
                A02[6] = "OhUE2NP";
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2595sE
    public final void AAG() {
        if (this.A00.A04 == null) {
            A5d();
            return;
        }
        AbstractC2593sC.A03(this.A00);
        if (this.A00.A04.A02() == null) {
            AbstractC2593sC abstractC2593sC = this.A00;
            if (A02[6].length() != 7) {
                throw new RuntimeException();
            }
            A02[7] = "M7aB9yPR9altU9X1FYnvgfaKEANBwcUB";
            abstractC2593sC.A0F();
        } else {
            this.A00.A0H(this.A00.A04.A02());
        }
        if (C2272mv.A2b(this.A00.A07)) {
            this.A00.performAccessibilityAction(128, null);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2595sE
    public final void ABX() {
        if (!TextUtils.isEmpty(this.A00.A06.A0I())) {
            C2416pK.A0P(new C2416pK(), this.A00.A07, AbstractC2420pP.A00(this.A00.A06.A0I()), this.A00.A0B);
        }
        if (this.A00.A03 == null) {
            return;
        }
        this.A00.A03.A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2595sE
    public final void ABY() {
        this.A00.A0P();
        if (this.A00.A0A != null) {
            this.A00.A0A.AGp(true);
        }
        if (!TextUtils.isEmpty(this.A00.A06.A0C())) {
            C2416pK.A0P(new C2416pK(), this.A00.A07, AbstractC2420pP.A00(this.A00.A06.A0C()), this.A00.A0B);
        }
        if (this.A00.A03 != null) {
            this.A00.A03.A06();
        }
        this.A00.A0E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2595sE
    public final void AFv(EnumC1890gc enumC1890gc) {
        AbstractC2593sC.A02(this.A00);
        this.A00.A02 = enumC1890gc;
        this.A00.A0H(this.A00.A02 == EnumC1890gc.A03 ? this.A00.A06.A0A() : this.A00.A06.A0B());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2595sE
    public final void AG9(C1892ge c1892ge) {
        AbstractC2593sC.A02(this.A00);
        if (this.A00.A03 != null) {
            this.A00.A03.A07(c1892ge.A01());
        }
        List<C1892ge> listA05 = c1892ge.A05();
        if (A02[2].length() == 19) {
            throw new RuntimeException();
        }
        A02[7] = "TiWZaQmdYanhhmDQ1Z6mCdwiNcdolR51";
        if (!listA05.isEmpty()) {
            this.A00.A0H(c1892ge);
        } else {
            this.A00.A0G(c1892ge);
        }
    }
}
