package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1142Lz extends AbstractC1609c3 {
    public static byte[] A01;
    public static String[] A02 = {"FgbnvaZAo2zgRtU3CN", "YP", "YkV47bdQ42QlJT1tn1x7cz3pH3dqwNv1", "zb1LbTWGtLRgqKOOaslPxENibZiVmFvx", "sBLEzoq931HN9t2OuzTVSqT9STbao9n2", "e2NZEuwsUivMgVi0HFeccuL47PicSvpI", "KfeuMQLHaU5EbEo6nJYtUmaaW2ijmOwJ", "Sl3KQDCtIIr069NMPBnyPAzljAsiyN2h"};
    public final /* synthetic */ C07947r A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            int i6 = (bArrCopyOfRange[i5] ^ i4) ^ 46;
            String[] strArr = A02;
            if (strArr[6].charAt(25) == strArr[5].charAt(25)) {
                throw new RuntimeException();
            }
            A02[4] = "9SrcrYYNLVmZbA63NmfQBwmMn4zOba1D";
            bArrCopyOfRange[i5] = (byte) i6;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{30, 29, 18, 18, 25, 14};
    }

    static {
        A01();
    }

    public C1142Lz(C07947r c07947r) {
        this.A00 = c07947r;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1609c3
    public final void A03() {
        String strA1b;
        if (!this.A00.A0G.A07()) {
            this.A00.A0G.A05();
            this.A00.A04.A0F().A4r(this.A00.A02 != null);
            this.A00.A04.A0F().A3h();
            if (this.A00.A03 != null) {
                AbstractC1882gU.A02(this.A00.A03.A1Z(), AbstractC2470qD.A00(A00(0, 6, 82)));
            }
            C2687ti c2687tiA04 = new C2687ti().A05(this.A00.A0B).A04(this.A00.A0G);
            if (this.A00.A03 != null) {
                strA1b = this.A00.A03.A1b();
            } else {
                strA1b = null;
            }
            Map<String, String> mapA07 = c2687tiA04.A06(strA1b).A07();
            if (this.A00.A05 != null && this.A00.A03 != null) {
                this.A00.A05.AC7(this.A00.A03.A37(), mapA07);
            }
            if (C2272mv.A19(this.A00.A04)) {
                C07867j c07867j = this.A00.A03;
                if (A02[1].length() == 32) {
                    throw new RuntimeException();
                }
                A02[7] = "SZAtxMR6MMekU9BPahg69f1UGEqO5j5S";
                if (c07867j != null) {
                    C2397oz.A00(this.A00.A04).A0E(AdPlacementType.BANNER.toString(), this.A00.A03.A37());
                }
            }
            C1819fT.A07(this.A00.A03 != null ? this.A00.A03.A33() : null, this.A00.A04);
            if (this.A00.A0B != null) {
                this.A00.A0B.A0V();
            }
        }
    }
}
