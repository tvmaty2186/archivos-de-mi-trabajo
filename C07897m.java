package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07897m extends LG {
    public static C2155kz A0D;
    public static byte[] A0E;
    public static String[] A0F = {"YJVWhBFSVFKs7NrWmWULGh", "0GvTyPfIpVaCupDTXIuhVv", "vKmpQ0k2zgunQxdAFsx7Wlk6dmYtSCUc", "dqRYVPDeGy45RCRFCWIUPRHRtp9NBigI", "NSweCua6lZ8ChPFZ3cKnaOBscLcsrWLc", "HenZyTRrHhMHTWT00jKprDJGPW9d4C4V", "lvvcgtkpn6JHhS0LrJ19j3FN0lJsZZOv", "GmBDkEWrzwPugE8SLtTHysECIxUFQGpg"};
    public long A00;
    public InterfaceC1796f6 A01;
    public C1797f7 A02;
    public AbstractC1803fD A03;
    public C1027Hi A04;
    public EnumC2364oR A05;
    public C1314Tb A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public final String A0B = UUID.randomUUID().toString();
    public final AtomicBoolean A0C = new AtomicBoolean();

    public static String A05(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0E = new byte[]{56, 52, 54, 54, 48, 57, 48, 39, 58, 56, 48, 33, 48, 39, 10, 39, 58, 33, 52, 33, 60, 58, 59, 108, 99, 82, 108, 110, 121, 100, 123, 100, 121, 116, 9, 2, 11, 3, 4, 15, 14, 43, 14, 46, 11, 30, 11, 40, 31, 4, 14, 6, 15, 68, 76, 77, 64, 72, 93, 64, 70, 71, 109, 72, 93, 72, 12, 16, 29, 31, 25, 17, 25, 18, 8, 53, 24, 87, 85, 66, 67, 66, 65, 78, 73, 66, 67, 104, 85, 78, 66, 73, 83, 70, 83, 78, 72, 73, 108, 66, 94, 4, 19, 7, 3, 19, 5, 2, 34, 31, 27, 19, 104, 127, 109, 123, 104, 126, 73, 127, 104, 108, 127, 104, 79, 72, 86, 25, 14, 28, 10, 25, 15, 14, 15, 61, 2, 15, 14, 4, 42, 15, 47, 10, 31, 10, 41, 30, 5, 15, 7, 14, 87, 64, 82, 68, 87, 65, 64, 65, 122, 83, 76, 65, 64, 74, 124, 103, 96, 120, 124, 108, 64, 109, 83, 76, 64, 82, 113, 92, 85, 64};
    }

    static {
        A09();
    }

    private void A07() {
        C1909gw.A00(this.A04).A06(this.A02, this.A02.A00());
    }

    private void A08() {
        if (this.A02 != null) {
            try {
                C1909gw.A00(this.A04).A05(this.A02);
            } catch (Exception unused) {
            }
        }
    }

    private void A0A(Intent intent) {
        int i2 = super.A00;
        String strA05 = A05(77, 24, 89);
        if (i2 != -1) {
            ContentResolver contentResolver = this.A04.getContentResolver();
            if (A0F[3].charAt(29) != 'i') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[7] = "ryaiaZaF8EzuUPZd67FeoIG9jUALGHZG";
            strArr[6] = "XITZtpYy2wf6QHmOozCOnY6Xlkm3ca51";
            if (Settings.System.getInt(contentResolver, A05(1, 22, 43), 0) != 1) {
                int i3 = super.A00;
                if (A0F[2].charAt(2) != 'm') {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0F;
                strArr2[1] = "mo2n49jFbf8CHvb7nubztA";
                strArr2[0] = "3h0LYrxRFByrgEG7Z48zJG";
                intent.putExtra(strA05, i3);
                return;
            }
        }
        if (!C2272mv.A0f(this.A04)) {
            intent.putExtra(strA05, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(final C1027Hi c1027Hi, final C1117Kz c1117Kz, final int i2) {
        if (i2 >= c1117Kz.A2v()) {
            return;
        }
        final C07837g c07837g = (C07837g) c1117Kz.A2z(i2);
        A0D = new C2155kz(c1027Hi);
        A0D.A0e(new C2301nO(c07837g.A37(), c1027Hi.A0A()));
        if (c07837g.A39().size() > 1) {
            AbstractC1849fx.A03(c1027Hi, A0D, c07837g);
        } else {
            AbstractC1849fx.A02(c1027Hi, A0D, c07837g);
        }
        final boolean z = i2 == 0;
        A0D.A0X(new KM(z) { // from class: com.facebook.ads.redexgen.X.7n
            @Override // com.facebook.ads.redexgen.X.KM
            public final void A00() {
                this.A01.A01.AGw(this.A01, AdError.CACHE_ERROR);
            }

            @Override // com.facebook.ads.redexgen.X.KM
            public final void A01(boolean z2) {
                C07897m.A0D = null;
                if (z2) {
                    c1027Hi.A01().AKW(c07837g.A37(), c1117Kz.A30());
                }
                if (i2 == c1117Kz.A2x()) {
                    this.A01.A0C.set(true);
                    this.A01.A01.AGt(this.A01);
                }
                this.A01.A0C(c1027Hi, c1117Kz, i2 + 1);
            }
        }, new C2148ks(c07837g.A1r(), A05(152, 14, 91), i2));
    }

    private void A0D(boolean z) {
        if (this.A05 == EnumC2364oR.A0H) {
            A0F(z);
            return;
        }
        EnumC2364oR enumC2364oR = this.A05;
        String[] strArr = A0F;
        if (strArr[1].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[4] = "1yOiFacRiwJanRzqDJ6A5hJ77lYfziAe";
        strArr2[5] = "McEelBumOV7dKb1zb6BdvUT5HG6VvrgI";
        if (enumC2364oR == EnumC2364oR.A0I) {
            C1027Hi c1027Hi = this.A04;
            C07837g c07837g = (C07837g) this.A03;
            InterfaceC1796f6 interfaceC1796f6 = this.A01;
            if (A0F[2].charAt(2) != 'm') {
                String[] strArr3 = A0F;
                strArr3[4] = "iuhCbiYTMBJ6bSiVa8laVFn7PspsTGXh";
                strArr3[5] = "G6DDtB1lS5Mkt2kKUdjWlkRFPy2AJN8W";
                AbstractC1795f5.A02(c1027Hi, c07837g, interfaceC1796f6, this.A0C, this);
                return;
            }
            A0F[3] = "ILTFu289iGTDK30YJZ974PSb1jdVwigU";
            AbstractC1795f5.A02(c1027Hi, c07837g, interfaceC1796f6, this.A0C, this);
            return;
        }
        if (this.A05 == EnumC2364oR.A0K) {
            A0G(z);
        } else if (this.A05 == EnumC2364oR.A0J) {
            A0E(z);
        } else {
            A0G(z);
        }
    }

    private void A0E(boolean z) {
        C2155kz c2155kz = new C2155kz(this.A04);
        boolean z2 = C2272mv.A2H(this.A04) && C2120kP.A0A(this.A03.A1x());
        if (z2) {
            C2120kP c2120kP = new C2120kP(c2155kz, this.A03.A1x(), this.A03.A1c(), this.A03.A1r(), z2, new LT(this));
            c2155kz.A0e(new C2301nO(((LA) this.A03).A37(), this.A04.A0A()));
            c2120kP.A0B();
            return;
        }
        AbstractC1848fw.A02(this.A04, (LA) this.A03, z, new LR(this));
    }

    private void A0F(boolean z) {
        C2155kz c2155kz = new C2155kz(this.A04);
        c2155kz.A0e(new C2301nO(((LA) this.A03).A37(), this.A04.A0A()));
        AbstractC1849fx.A03(this.A04, c2155kz, (C07837g) this.A03);
        c2155kz.A0X(new C1124Lg(this), new C2148ks(this.A03.A1r(), A05(152, 14, 91)));
    }

    private void A0G(boolean z) {
        boolean z2 = false;
        if (this.A03.A2L()) {
            C1117Kz c1117Kz = (C1117Kz) this.A03;
            for (int i2 = 0; i2 < c1117Kz.A2v(); i2++) {
                if (!A0H(c1117Kz.A2z(i2))) {
                    this.A01.AGw(this, AdError.INTERNAL_ERROR);
                    return;
                }
            }
            A0C(this.A04, c1117Kz, 0);
            return;
        }
        C2155kz c2155kz = new C2155kz(this.A04);
        c2155kz.A0e(new C2301nO(((LA) this.A03).A37(), this.A04.A0A()));
        if (C2272mv.A2H(this.A04) && C2120kP.A0A(this.A03.A1x())) {
            z2 = true;
        }
        boolean zA2Q = this.A03.A2Q();
        if (z2) {
            C2120kP unifiedAssetsLoader = new C2120kP(c2155kz, this.A03.A1x(), this.A03.A1c(), this.A03.A1r(), z2, new C1122Le(this, zA2Q));
            unifiedAssetsLoader.A0B();
            return;
        }
        C07837g c07837g = (C07837g) this.A03;
        if (TextUtils.isEmpty(c07837g.A32().A0I().A09())) {
            if (this.A05 == EnumC2364oR.A0L) {
                this.A04.A0F().AFT();
            }
            this.A01.AGw(this, AdError.INTERNAL_ERROR);
        } else {
            AbstractC1849fx.A02(this.A04, c2155kz, c07837g);
            c2155kz.A0X(new C07917o(this, z, zA2Q, c07837g, this), new C2148ks(c07837g.A1r(), A05(152, 14, 91)));
        }
    }

    private boolean A0H(LA la) {
        boolean isCarouselAd = la.A39().size() > 1;
        if (isCarouselAd) {
            return true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(la.A32().A0I().A09());
        if (A0F[3].charAt(29) != 'i') {
            throw new RuntimeException();
        }
        A0F[3] = "kjF6g6ww3qDDyel7svnLAojonSzXQi6O";
        if (zIsEmpty) {
            boolean isCarouselAd2 = TextUtils.isEmpty(la.A32().A0I().A08());
            if (isCarouselAd2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.LG
    public final int A0I() {
        if (this.A03 != null) {
            return this.A03.A1M();
        }
        String[] strArr = A0F;
        if (strArr[4].charAt(5) == strArr[5].charAt(5)) {
            throw new RuntimeException();
        }
        A0F[3] = "zy8kAWNFspHhc9OUOOhBHMIK4AaCMilm";
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.LG
    public final AbstractC1803fD A0J() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.LG
    public final boolean A0K() {
        if (!this.A0C.get()) {
            return false;
        }
        this.A03.A1z(super.A01);
        String strA04 = C1883gV.A04(super.A02, this.A0B, this.A07);
        this.A03.A20(super.A02);
        this.A03.A24(strA04);
        AdActivityIntent adActivityIntentA06 = C2406p8.A06(this.A04);
        adActivityIntentA06.putExtra(A05(174, 8, 91), this.A05);
        if (this.A05 == EnumC2364oR.A0H && this.A03.A2k()) {
            AbstractC2080jl.A02(this.A0B, (LA) this.A03);
        } else {
            EnumC2364oR enumC2364oR = this.A05;
            EnumC2364oR enumC2364oR2 = EnumC2364oR.A06;
            String[] strArr = A0F;
            if (strArr[1].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[1] = "L0ou65zbaEHIK9W1EiRqjH";
            strArr2[0] = "MlzKsAmmQguOmiSj0COpPP";
            if (enumC2364oR == enumC2364oR2 && this.A03.A2l()) {
                AbstractC2081jm.A02(this.A0B, (C1117Kz) this.A03);
            } else {
                adActivityIntentA06.putExtra(A05(127, 25, 21), this.A03);
                adActivityIntentA06.putExtra(A05(34, 19, 20), this.A03);
            }
        }
        adActivityIntentA06.putExtra(A05(166, 8, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), this.A0B);
        if (strA04 != null) {
            adActivityIntentA06.putExtra(A05(112, 15, 100), strA04);
        }
        adActivityIntentA06.putExtra(A05(66, 11, 2), this.A0A);
        adActivityIntentA06.putExtra(A05(101, 11, 8), this.A00);
        if (this.A09 != null) {
            adActivityIntentA06.putExtra(A05(53, 13, 87), this.A09);
        }
        A0A(adActivityIntentA06);
        if (!ProcessUtils.isRemoteRenderingProcess()) {
            adActivityIntentA06.setFlags(adActivityIntentA06.getFlags() | 268435456);
        }
        ActivityUtils.A03(this.A04);
        try {
            if (ProcessUtils.isRemoteRenderingProcess()) {
                if (!C2406p8.A0K(this.A04, adActivityIntentA06)) {
                    this.A04.A0F().AJQ();
                    if (this.A01 != null) {
                        this.A01.AGw(this, AdError.AD_PRESENTATION_ERROR);
                    }
                    return false;
                }
                return true;
            }
            C2406p8.A0D(this.A04, adActivityIntentA06);
            return true;
        } catch (C2404p6 e) {
            if (this.A05 == EnumC2364oR.A0H && this.A03.A2k()) {
                AbstractC2080jl.A01(this.A0B);
            }
            if (this.A05 == EnumC2364oR.A06 && this.A03.A2l()) {
                AbstractC2081jm.A01(this.A0B);
            }
            Throwable cause = e.getCause();
            C2404p6 cause2 = e;
            if (cause != null) {
                cause2 = e.getCause();
            }
            this.A04.A08().ABz(A05(23, 11, 115), AbstractC2195lf.A01, new C2196lg(cause2));
            return true;
        }
    }

    public final void A0L(C1027Hi c1027Hi, InterfaceC1796f6 interfaceC1796f6, C1851fz c1851fz, boolean z, String str, String str2) {
        this.A0C.set(false);
        this.A04 = c1027Hi;
        this.A01 = interfaceC1796f6;
        this.A0A = c1851fz.A02();
        this.A00 = c1851fz.A00();
        this.A09 = str2;
        this.A07 = this.A0A != null ? this.A0A.split(A05(0, 1, 25))[0] : A05(0, 0, 20);
        this.A03 = AbstractC1803fD.A0H(c1851fz.A03(), this.A04);
        this.A03.A22(str);
        this.A03.A1y(c1851fz.A01().A06());
        if (this.A03.A2L()) {
            this.A08 = ((C1117Kz) this.A03).A32();
        } else {
            this.A08 = ((LA) this.A03).A37();
        }
        boolean zA2Q = this.A03.A2Q();
        String[] strArr = A0F;
        if (strArr[7].charAt(31) == strArr[6].charAt(31)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[7] = "T6UzDEu82kzY1KsvV3iHB7OkWnIxnMBs";
        strArr2[6] = "PWXGgNcAlDXPEXP1mMx0dPQCA8p68UI5";
        if (zA2Q) {
            this.A05 = EnumC2364oR.A09;
            if (this.A03.A2B()) {
                this.A04.A0F().ALB(EnumC1720dr.A08);
            } else {
                this.A04.A0F().ALB(EnumC1720dr.A0A);
            }
        } else {
            switch (this.A03.A1L()) {
                case 0:
                    this.A05 = EnumC2364oR.A0K;
                    this.A04.A0F().ALB(EnumC1720dr.A0D);
                    break;
                case 1:
                    this.A05 = EnumC2364oR.A0J;
                    this.A04.A0F().ALB(EnumC1720dr.A0C);
                    break;
                case 2:
                    this.A05 = EnumC2364oR.A06;
                    this.A04.A0F().ALB(EnumC1720dr.A04);
                    break;
                case 3:
                    this.A05 = EnumC2364oR.A0H;
                    this.A04.A0F().ALB(EnumC1720dr.A03);
                    break;
                case 4:
                    this.A05 = EnumC2364oR.A0L;
                    C1027Hi c1027Hi2 = this.A04;
                    String[] strArr3 = A0F;
                    String str3 = strArr3[7];
                    String str4 = strArr3[6];
                    int experienceType = str3.charAt(31);
                    if (experienceType != str4.charAt(31)) {
                        String[] strArr4 = A0F;
                        strArr4[7] = "FFkeuuVk1meHqgTyMiNT7tgr8739x7mc";
                        strArr4[6] = "JwuXN3bqyC9CcnquHiHDyzq7R0rb3kLZ";
                        c1027Hi2.A0F().ALB(EnumC1720dr.A0E);
                    } else {
                        String[] strArr5 = A0F;
                        strArr5[7] = "QuYSy7nqZhyT9avsyztjWhd8F7hW1wjU";
                        strArr5[6] = "5b6UXiMlNaCol2aZqv4zpvCfEMtgCuxD";
                        c1027Hi2.A0F().ALB(EnumC1720dr.A0E);
                    }
                    break;
                case 5:
                    if (!C2272mv.A1H(c1027Hi)) {
                        this.A01.AGw(this, AdError.INTERNAL_ERROR);
                        return;
                    }
                    this.A05 = EnumC2364oR.A0I;
                    this.A04.A0F().ALB(EnumC1720dr.A0B);
                    if (this.A03.A2o()) {
                        AbstractC1803fD abstractC1803fD = this.A03;
                        int experienceType2 = A0F[3].charAt(29);
                        if (experienceType2 != 105) {
                            A0F[3] = "i1vVIMuEE2CogviWDEosGc55NgD83ibP";
                            abstractC1803fD.A26(true);
                        } else {
                            A0F[2] = "e7mQJdX4ST7JevLzoIctPRomcGPYY6Su";
                            abstractC1803fD.A26(true);
                        }
                    }
                    break;
                    break;
            }
        }
        if (C2272mv.A0u(c1027Hi)) {
            if (this.A03.A2L()) {
                C1117Kz c1117Kz = (C1117Kz) this.A03;
                for (int iA2v = c1117Kz.A2v() - 1; iA2v >= 0; iA2v--) {
                    LA laA2z = c1117Kz.A2z(iA2v);
                    if (AbstractC1774ej.A06(this.A04, AbstractC1774ej.A01(c1027Hi, laA2z.A1x(), laA2z.A37()), c1027Hi.A0A())) {
                        this.A04.A0F().A5b();
                        c1117Kz.A34(iA2v);
                        return;
                    }
                }
                if (c1117Kz.A2v() == 0) {
                    this.A01.AGw(this, AdError.NO_FILL);
                    return;
                }
            } else if (AbstractC1774ej.A06(this.A04, AbstractC1774ej.A01(c1027Hi, c1851fz.A03(), ((LA) this.A03).A37()), c1027Hi.A0A())) {
                this.A04.A0F().A5b();
                this.A01.AGw(this, AdError.NO_FILL);
                return;
            }
        }
        this.A02 = new C1797f7(this.A0B, this, interfaceC1796f6);
        A07();
        A0D(z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1777en
    public final String A7z() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1777en
    public final boolean ALe() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1777en
    public final void onDestroy() {
        A08();
    }
}
