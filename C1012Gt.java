package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1012Gt implements InterfaceC2293nG {
    public static InterfaceC2293nG A03;
    public static byte[] A04;
    public static final String A05;
    public static volatile boolean A06;
    public final C1026Hh A00;
    public final InterfaceC2245mU A01;
    public final InterfaceC2292nF A02;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{-90, -21, -4, -21, -12, -6, -76, -88, -37, -37, -52, -44, -41, -37, -48, -43, -50, -121, -37, -42, -121, -45, -42, -50, -121, -56, -43, -121, -48, -43, -35, -56, -45, -48, -53, -121, -43, -13, -30, -28, -26, -24, -26, -17, -26, -13, -22, -28, 46, 51, 42, 31};
    }

    static {
        A03();
        A05 = C1012Gt.class.getSimpleName();
        A06 = false;
    }

    public C1012Gt(C1026Hh c1026Hh) {
        InterfaceC2291nE dispatchCallback;
        this.A00 = c1026Hh;
        if (AbstractC2274mx.A0T(c1026Hh)) {
            this.A01 = AbstractC2243mS.A00(c1026Hh);
            dispatchCallback = AbstractC2298nL.A00(c1026Hh, this.A01);
        } else {
            C7A c7aA01 = AbstractC2243mS.A01(c1026Hh);
            dispatchCallback = AbstractC2298nL.A01(c1026Hh, c7aA01);
            this.A01 = c7aA01;
        }
        this.A02 = new C1015Gw(c1026Hh, dispatchCallback);
        ExecutorC2500qh.A08.execute(new C1014Gv(this));
        A04(c1026Hh);
    }

    public static synchronized InterfaceC2293nG A01(C1026Hh c1026Hh) {
        if (A03 == null) {
            A03 = new C1012Gt(c1026Hh);
        }
        return A03;
    }

    public static synchronized void A04(C1026Hh c1026Hh) {
        if (A06) {
            return;
        }
        c1026Hh.A04().ADj();
        A06 = true;
    }

    private void A05(C2290nD c2290nD) {
        if (!c2290nD.A0A()) {
            Log.e(A05, A02(7, 29, 24) + c2290nD.A06() + A02(0, 7, 55));
        } else {
            A06(c2290nD);
            this.A01.AMQ(c2290nD, new C1013Gu(this, c2290nD));
        }
    }

    private void A06(C2290nD c2290nD) {
        switch (C2294nH.A00[c2290nD.A06().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                C2196lg c2196lg = new C2196lg(new Exception(A02(36, 5, 50)));
                c2196lg.A05(1);
                try {
                    c2196lg.A07(new JSONObject().put(A02(48, 4, 107), c2290nD.A06().toString()));
                    break;
                } catch (JSONException unused) {
                }
                this.A00.A08().AC0(A02(41, 7, 50), AbstractC2195lf.A1H, c2196lg);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ABo(String str, Map<String, String> data) {
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A04).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ABq(String str, Map<String, String> data) {
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A06).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ABr(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A07).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0I)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ABt(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A08).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A06)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ABy(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A0B).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void AC2(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A0C).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void AC7(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0D).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0T)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void AC8(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0E).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void AC9(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0F).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0V)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACA(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0K).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0W)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACb(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0H).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0X)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACd(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A0J).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0a)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACe(String str, Map<String, String> data, String str2, EnumC2295nI enumC2295nI) {
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(enumC2295nI).A02(EnumC2296nJ.A00(str2)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACf(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2290nD adEvent = new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A0L).A07(this.A00);
        A05(adEvent);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACg(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2290nD adEvent = new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A0M).A07(this.A00);
        A05(adEvent);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACn(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0O).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0w)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACo(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0P).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0x)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A0Q).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A0y)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACt(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A04).A02(EnumC2296nJ.A0G).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACy(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0R).A06(AbstractC2303nQ.A0A(str, EnumC2300nN.A12)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void ACz(String str, Map<String, String> data) {
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0W).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void AD1(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C2289nC().A04(str).A00(this.A00.A09().A01()).A03(this.A00.A09().A02()).A05(data).A01(EnumC2295nI.A05).A02(EnumC2296nJ.A0X).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2293nG
    public final void AIC(String str) {
        new C1511aT(this.A00).A0C(str);
    }
}
