package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class HG implements InterfaceC2166lC {
    public static HG A07;
    public static byte[] A08;
    public static String[] A09 = {"kZNWMB05A80rolZkZr5gINRkemJedumA", "PGnlsDLswmZGHAGkHnqyou4j", "CQczeQcoxNMNqPeDO5UPH4delPie3CF6", "Ozs7AQnIuhnl4TF488yhCLnc3lqg3Tqv", "QUMQF15y8F49TOv2Mbtf3pi6YRJU7tsl", "iRM3Hx3PCEqf", "8yEJzjy1AvS4vnL", "zEXAgd0MZ6iopjt"};
    public InterfaceC1713dj A00;
    public InterfaceC2159l3 A01;
    public InterfaceC2165lB A02;
    public InterfaceC2181lR A03;
    public C2225mA A04;
    public InterfaceC2305nS A05;
    public AH A06;

    public static String A06(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A09;
            if (strArr[6].length() != strArr[7].length()) {
                break;
            }
            String[] strArr2 = A09;
            strArr2[6] = "Hv2WK1fJh7GnXaP";
            strArr2[7] = "jwUFRNkRPBL5IaL";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            int i6 = bArrCopyOfRange[i5] - i4;
            String[] strArr3 = A09;
            if (strArr3[4].charAt(26) != strArr3[0].charAt(26)) {
                break;
            }
            String[] strArr4 = A09;
            strArr4[2] = "3jbuj6iR6sIerVLqEJ9xAsC0KuP7QrbG";
            strArr4[3] = "qsuffxm3RCjhy50iWQEl04Txy4tWGAPw";
            bArrCopyOfRange[i5] = (byte) (i6 - 98);
            i5++;
        }
        throw new RuntimeException();
    }

    public static void A07() {
        A08 = new byte[]{-57, -55, -10, -58, -57, -13, -64, -13, -16, 2, 16, 16, 6, 12, 11, -67, 1, -2, 17, -2, -67, 6, 11, 6, 17, 6, -2, 9, 6, 23, 2, 1, 33, 20, 31, 30, 33, 35, 2, 20, 34, 34, 24, 30, 29, -13, 16, 35, 16, -8, 29, 24, 35, 24, 16, 27, 24, 41, 20, 19};
        if (A09[1].length() == 32) {
            throw new RuntimeException();
        }
        String[] strArr = A09;
        strArr[2] = "XQj6tBQR93KUWcmqG7acynHpkyXbPHo4";
        strArr[3] = "0fPU7ngiro1m2vFzwgFa3cBnolZ3o5pA";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0C(C1026Hh c1026Hh) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c1026Hh);
        this.A06 = A05(c1026Hh, this.A03, A03(c1026Hh));
        A09(c1026Hh, A00(c1026Hh, this.A06));
        A0A(c1026Hh, this.A06);
        A0B(c1026Hh, this.A06);
        if (this.A06 != null) {
            this.A06.A7D();
        }
    }

    static {
        A07();
    }

    public static InterfaceC2124kT A00(C1026Hh c1026Hh, AH ah) {
        if (!C2272mv.A1r(c1026Hh) || ah == null) {
            return null;
        }
        return AbstractC2125kU.A00().A00(ah);
    }

    public static InterfaceC2181lR A01(C1026Hh c1026Hh) {
        return AbstractC2182lS.A00().A00(c1026Hh, new HN());
    }

    public static synchronized HG A02() {
        if (A07 == null) {
            A07 = new HG();
        }
        return A07;
    }

    public static InterfaceC1598bs A03(C1026Hh c1026Hh) {
        if (!C2272mv.A1n(c1026Hh)) {
            return null;
        }
        return C1523af.A01(c1026Hh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized AH A9s() {
        return this.A06;
    }

    public static AH A05(C1026Hh c1026Hh, InterfaceC2181lR interfaceC2181lR, InterfaceC1598bs interfaceC1598bs) {
        if (!C2272mv.A2p(c1026Hh) || interfaceC1598bs == null || ProcessUtils.isRemoteRenderingProcess()) {
            return null;
        }
        return AbstractC1451Yu.A00().A00(c1026Hh, interfaceC2181lR, interfaceC1598bs, AbstractC2362oP.A04(c1026Hh), new HH(new C2354oH(c1026Hh, A06(0, 0, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE), null, EnumC2334nx.A07, 0, new C2338o1(), AbstractC2477qK.A01(C2272mv.A0L(c1026Hh)), null, null, new K5()), c1026Hh), ZO.A00().A00());
    }

    public static void A08() {
        String strA06 = A06(8, 24, 59);
        if (A09[5].length() == 20) {
            throw new RuntimeException();
        }
        A09[5] = "4ii3kc4oT9MJsiDOLfNQb5ib2";
        AbstractC2342o5.A05(A06(32, 28, 77), strA06, A06(0, 8, 46));
    }

    public static void A09(C1026Hh c1026Hh, InterfaceC2124kT interfaceC2124kT) {
        if (!C2272mv.A1r(c1026Hh) || interfaceC2124kT == null) {
            return;
        }
        AbstractC2122kR.A00().A00(interfaceC2124kT, c1026Hh);
    }

    public static void A0A(C1026Hh c1026Hh, AH ah) {
        if (!C2272mv.A0k(c1026Hh) || ah == null) {
            return;
        }
        new C2144ko(c1026Hh, ah, new C2145kp(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C1026Hh c1026Hh, AH ah) {
        if (ah == null) {
            return;
        }
        AbstractC2276mz.A00(c1026Hh, ah);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final InterfaceC2293nG A7N(C1026Hh c1026Hh) {
        return C1012Gt.A01(c1026Hh);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized InterfaceC2165lB A7e(C2164lA c2164lA) {
        if (this.A02 == null) {
            this.A02 = new HI(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized InterfaceC2159l3 A7r() {
        if (this.A01 == null) {
            this.A01 = new C1028Hj();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized InterfaceC2181lR A8M(C2164lA c2164lA) {
        if (this.A03 == null) {
            this.A03 = A01(c2164lA.A02());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized InterfaceC2194le A8O(C2164lA c2164lA) {
        return new HW(c2164lA);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized InterfaceC2167lD A8Y(final C2164lA c2164lA) {
        return new HM(c2164lA) { // from class: com.facebook.ads.redexgen.X.7B
            @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
            public final boolean AAQ() {
                return TextureViewSurfaceTextureListenerC0840Ac.A09();
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
            public final void ADG() {
                C2219m4.A06(C2082jn.A09(super.A00));
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
            public final void ADj() {
                C2219m4.A07(C2082jn.A09(super.A00));
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
            public final void AEE(C1026Hh c1026Hh) {
                AbstractC1871gJ.A01(c1026Hh);
            }
        };
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized InterfaceC1713dj A8n(C2164lA c2164lA) {
        if (!C2272mv.A12(c2164lA)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = AbstractC1714dk.A00().A00(new HL(c2164lA));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized InterfaceC2169lF A9b(C2164lA c2164lA) {
        return new HJ(c2164lA);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final C1026Hh A9c(Context context) {
        C1026Hh sdkContext = AbstractC2163l9.A00();
        if (sdkContext == null) {
            C1026Hh sdkContext2 = new C1026Hh(context, this);
            AbstractC2163l9.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized InterfaceC2305nS A9d(C1026Hh c1026Hh) {
        if (this.A05 == null) {
            this.A05 = new H1(c1026Hh);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2166lC
    public final synchronized C2225mA A9j() {
        if (this.A04 == null) {
            this.A04 = new C2225mA();
            A08();
        }
        return this.A04;
    }
}
