package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class LN extends AbstractC1779ep {
    public static byte[] A06;
    public static String[] A07 = {"RwkPFHsv9wotgH8PCqYhpIij5lIi", "drIC7gYxypHASOm9CvVJaHIQeep0", "f0dvIXyq27iv5zRXvkJTu2cqkG", "fzusVvXWPget8SSdASQ7tAMFHi8p37he", "Ar6p", "jDkSEm6Ik6fEWWn08WKTicIvFe3Dtksc", "J7vaKr0jTjoObEFZmlhET1S0K8S4ujA7", "2rimL2d5m8eNJCurq2ysJBza56R6EvG7"};
    public LP A00;
    public EnumC2333nw A01;
    public boolean A02;
    public final C1027Hi A03;
    public final InterfaceC2293nG A04;
    public final AbstractC2676tX A05;

    public static String A03(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 110);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A06 = new byte[]{94, 93, 82, 82, 89, 78};
    }

    static {
        A04();
    }

    public LN(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, AbstractC2676tX abstractC2676tX, C1608c2 c1608c2, AbstractC1780eq abstractC1780eq, EnumC2333nw enumC2333nw) {
        super(c1027Hi, abstractC1780eq, c1608c2);
        this.A04 = interfaceC2293nG;
        this.A05 = abstractC2676tX;
        this.A03 = c1027Hi;
        this.A01 = enumC2333nw;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1779ep
    public final void A0A(Map<String, String> map) {
        String string;
        if (this.A00 != null && !TextUtils.isEmpty(this.A00.A7z())) {
            this.A03.A0F().A3h();
            AbstractC1882gU.A02(this.A00.A05(), AbstractC2470qD.A00(A03(0, 6, 82)));
            this.A04.AC7(this.A00.A7z(), map);
            C1027Hi c1027Hi = this.A03;
            String[] strArr = A07;
            if (strArr[7].charAt(31) != strArr[6].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[0] = "Tkg0tGhzpCvpbpNuTPjRHtf4b45H";
            strArr2[1] = "dBPpzaB1YNfwJk5banXGE19c57tB";
            if (C2272mv.A19(c1027Hi)) {
                if (this.A01 == EnumC2333nw.A08) {
                    string = AdPlacementType.MEDIUM_RECTANGLE.toString();
                } else {
                    string = AdPlacementType.BANNER.toString();
                }
                C2397oz c2397ozA00 = C2397oz.A00(this.A03);
                String placementType = this.A00.A7z();
                c2397ozA00.A0E(string, placementType);
            }
        }
    }

    public final synchronized void A0B() {
        if (!this.A02 && this.A00 != null) {
            this.A02 = true;
            if (!TextUtils.isEmpty(this.A00.A03())) {
                ExecutorC2488qV.A00(new LO(this));
            }
        }
    }

    public final void A0C(LP lp) {
        this.A00 = lp;
    }
}
