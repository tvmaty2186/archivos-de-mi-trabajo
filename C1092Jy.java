package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardedVideoAd;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1092Jy extends AbstractC1778eo {
    public static byte[] A01;
    public static String[] A02 = {"7kSkrPID5YMo1WnvaMIgpKB6WIhQPZTc", "kYnVnFR0h3Yv", "", "4OZGrpocgzJPR2XOpe36kiptmUtlR1IY", "AELVZqmE3v", "ezzX0t3o6v3ClFiCUOYeN27kq8G", "mBbxV2ZqaJcWXY", "eL94qTtIFL"};
    public final /* synthetic */ C1090Jw A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-28, -13, -20, -53, -41, -42, -36, -38, -41, -44, -44, -51, -38, -120, -47, -37, -120, -42, -35, -44, -44};
    }

    static {
        A01();
    }

    public C1092Jy(C1090Jw c1090Jw) {
        this.A00 = c1090Jw;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A06() {
        this.A00.A07.onRewardServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A07() {
        this.A00.A07.onRewardServerSuccess();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A08() {
        if (this.A00.A02 == null) {
            this.A00.A07.onRewardedVideoCompleted();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A09() {
        if (this.A00.A02 == null) {
            this.A00.A07.onRewardedVideoActivityDestroyed();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0A() {
        if (this.A00.A02 != null) {
            C2116kL c2116kL = (C2116kL) this.A00.A02.buildShowAdConfig();
            c2116kL.A02(System.currentTimeMillis() - this.A00.A01);
            this.A00.A02.show(c2116kL.build());
            return;
        }
        this.A00.A07.onRewardedVideoClosed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0C() {
        this.A00.A06.A0F().A3g();
        this.A00.A07.onAdClicked(this.A00.A08.A7K());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0D() {
        this.A00.A07.onLoggingImpression(this.A00.A08.A7K());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0F(InterfaceC1777en interfaceC1777en) {
        if (this.A00.A04 == null) {
            this.A00.A06.A08().ABz(A00(0, 3, 70), AbstractC2195lf.A0N, new C2196lg(A00(3, 18, 43)));
            return;
        }
        LG lg = (LG) interfaceC1777en;
        if (this.A00.A08.A03 != null) {
            lg.A02(this.A00.A08.A03);
        }
        C1072Jc c1072Jc = this.A00.A08;
        int iA0I = lg.A0I();
        String[] strArr = A02;
        if (strArr[4].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[4] = "61YjDYRNNN";
        strArr2[7] = "vT3ubuaNP5";
        c1072Jc.A00 = iA0I;
        this.A00.A05 = true;
        this.A00.A03 = this.A00.A04.A0H();
        if (this.A00.A03 != null) {
            int iA2y = 0;
            if (!this.A00.A03.A2L()) {
                iA2y = ((LA) this.A00.A03).A2y();
            }
            if (iA2y > 0) {
                C2421pQ c2421pQ = new C2421pQ();
                if (c2421pQ.A09(this.A00.A06, this.A00.A08.A06, iA2y)) {
                    c2421pQ.A08(this.A00.A06, true);
                    this.A00.A02 = c2421pQ.A07(this.A00.A06, this.A00.A08.A0D, this.A00.A08.A06);
                } else {
                    C1090Jw c1090Jw = this.A00;
                    String[] strArr3 = A02;
                    if (strArr3[4].length() != strArr3[7].length()) {
                        String[] strArr4 = A02;
                        strArr4[4] = "df15N9yr5s";
                        strArr4[7] = "rrfEFjVt4q";
                        c2421pQ.A08(c1090Jw.A06, false);
                    } else {
                        String[] strArr5 = A02;
                        strArr5[1] = "7AaEv1vCH3bw";
                        strArr5[5] = "Y1uo0lYkjhkOAjcvNvodbhiOq3C";
                        c2421pQ.A08(c1090Jw.A06, false);
                    }
                }
            }
        }
        if (this.A00.A02 != null) {
            ((LA) this.A00.A03).A3C(true);
            RewardedVideoAd.RewardedVideoLoadAdConfig loadAdConfig = this.A00.A02.buildLoadAdConfig().withFailOnCacheFailureEnabled(true).withRewardData(this.A00.A03.A1R()).withAdExperience(this.A00.A08.A02).withAdListener(new C1861g9(this)).build();
            this.A00.A02.loadAd(loadAdConfig);
            return;
        }
        this.A00.A07.onAdLoaded(this.A00.A08.A7K());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0G(C2331nt c2331nt) {
        this.A00.A0D(true);
        this.A00.A08.A0B.A0F().A3j(C2485qS.A01(this.A00.A00), c2331nt.A03().getErrorCode(), c2331nt.A04());
        this.A00.A07.onError(this.A00.A08.A7K(), AbstractC2423pS.A00(c2331nt));
    }
}
