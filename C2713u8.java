package com.facebook.ads.redexgen.X;

import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.util.Log;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.u8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2713u8 {
    public static long A0F;
    public static byte[] A0G;
    public static String[] A0H = {"Dlx9HUQ", "3SJpPR4POSYtfyo20zogCoACzZ0TFz6K", "kjKhSI2oz7rhTngoHOUaCo24OHJZbpIQ", "a4Zk7jMDxn", "WU0c1Yk7xIFA3rTFxMg", "", "SjppttcIPjZ3F", "aZkh9z8pdJw1o0Uivju"};
    public InterfaceC1768ed A00;
    public AbstractC1770ef A01;
    public LA A02;
    public InterfaceC2465q8 A03;
    public InterfaceC2712u7 A04;
    public boolean A05;
    public final C1819fT A06;
    public final C1027Hi A07;
    public final InterfaceC2293nG A08;
    public final C2486qT A09;
    public final InterfaceC2528r9 A0A;
    public final C1608c2 A0B;
    public final String A0C;
    public final List<InterfaceC2712u7> A0D;
    public final boolean A0E;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0G = new byte[]{31, 8, 29, 30, 41, 40, 40, 51, 50, 31, 48, 53, Utf8.REPLACEMENT_BYTE, 55, 16, 53, 47, 40, 57, 50, 57, 46, 114, 69, 69, 88, 69, 23, 82, 79, 82, 84, 66, 67, 94, 89, 80, 23, 86, 84, 67, 94, 88, 89, 73, 126, 126, 99, 126, 44, 123, 100, 101, 96, 105, 44, 99, 124, 105, 98, 101, 98, 107, 44, Utf8.REPLACEMENT_BYTE, 48, 53, Utf8.REPLACEMENT_BYTE, 55, 3, 47, 51, 41, 46, Utf8.REPLACEMENT_BYTE, 57, 6, 4, 25, 27, 25, 41, 21, 25, 18, 19, 26, 24, 5, 7, 5, 53, 9, 5, 14, 15, 53, 8, 24, 11, 4, 14, 53, 3, 9, 5, 4, 53, 31, 24, 6, 105, 107, 118, 116, 118, 70, 122, 118, 125, 124, 70, 123, 107, 120, 119, 125, 70, 119, 120, 116, 124, 61, Utf8.REPLACEMENT_BYTE, 34, 32, 34, 18, 46, 34, 41, 40, 18, 33, 44, 47, 40, 33, 18, 62, 56, 47, 57, 36, 57, 33, 40, 3, 1, 28, 30, 28, 44, 16, 28, 23, 22, 44, 31, 18, 17, 22, 31, 44, 7, 26, 7, 31, 22};
    }

    static {
        A03();
        A0F = 0L;
    }

    public C2713u8(C1027Hi c1027Hi, String str, C1608c2 c1608c2, C2486qT c2486qT, InterfaceC2293nG interfaceC2293nG, C1819fT c1819fT) {
        this(c1027Hi, str, c1608c2, c2486qT, interfaceC2293nG, c1819fT, new C0954Em());
    }

    public C2713u8(C1027Hi c1027Hi, String str, C1608c2 c1608c2, C2486qT c2486qT, InterfaceC2293nG interfaceC2293nG, C1819fT c1819fT, InterfaceC2528r9 interfaceC2528r9) {
        this.A0D = new ArrayList();
        this.A0E = true;
        this.A07 = c1027Hi;
        this.A0C = str;
        this.A0B = c1608c2;
        this.A09 = c2486qT;
        this.A08 = interfaceC2293nG;
        this.A06 = c1819fT;
        this.A0A = interfaceC2528r9;
    }

    public C2713u8(C1027Hi c1027Hi, String str, C1608c2 c1608c2, C2486qT c2486qT, InterfaceC2293nG interfaceC2293nG, C1819fT c1819fT, InterfaceC2528r9 interfaceC2528r9, InterfaceC2465q8 interfaceC2465q8) {
        this.A0D = new ArrayList();
        this.A0E = true;
        this.A07 = c1027Hi;
        this.A0C = str;
        this.A0B = c1608c2;
        this.A09 = c2486qT;
        this.A08 = interfaceC2293nG;
        this.A06 = c1819fT;
        this.A0A = interfaceC2528r9;
        this.A03 = interfaceC2465q8;
    }

    private EnumC1767ec A00(String str, String str2, Map<String, String> map) {
        String strA01 = A01(0, 22, 52);
        EnumC1767ec actionOutcome = EnumC1767ec.A08;
        try {
            AbstractC2495qc.A0d(map, this.A02);
            A04(map, str);
            Uri uriA00 = AbstractC2420pP.A00(str2);
            if (this.A01 == null) {
                this.A01 = C1771eg.A01(this.A07, this.A08, str, uriA00, new C2687ti(map).A05(this.A0B).A04(this.A09).A07(), true, this.A05, this.A06);
                A02();
            }
            if (this.A01 != null) {
                actionOutcome = this.A01.A0G(map.get(A01(64, 12, 52)));
                if (this.A05 && (this.A01 instanceof C07987v)) {
                    actionOutcome = EnumC1767ec.A07;
                }
            }
            if (!(((this.A01 instanceof C07977u) || (this.A01 instanceof C07997w)) && AbstractC2495qc.A0j(this.A07, actionOutcome, map)) && actionOutcome != EnumC1767ec.A05) {
                if (this.A04 != null) {
                    this.A04.AEZ();
                }
                Iterator<InterfaceC2712u7> it = this.A0D.iterator();
                while (it.hasNext()) {
                    it.next().AEZ();
                }
                this.A0A.A5C(this.A0C);
            }
        } catch (ActivityNotFoundException e) {
            Log.e(strA01, A01(44, 20, 100) + str2, e);
        } catch (Exception e2) {
            Log.e(strA01, A01(22, 22, 95), e2);
        }
        return actionOutcome;
    }

    private void A02() {
        if (this.A01 != null && this.A01.A0H() == null && this.A00 != null) {
            this.A01.A0I(this.A00);
        }
    }

    public static void A04(Map<String, String> map, String str) {
        C1829fd c1829fdA00 = AbstractC1831ff.A00(str);
        if (c1829fdA00 == null) {
            return;
        }
        map.put(A01(76, 10, 30), c1829fdA00.A02);
        if (c1829fdA00.A04 != null) {
            map.put(A01(157, 22, 27), c1829fdA00.A04);
        }
        if (c1829fdA00.A03 != null) {
            map.put(A01(Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 25, 37), c1829fdA00.A03);
        }
        if (c1829fdA00.A01 != null) {
            map.put(A01(111, 21, 113), c1829fdA00.A01);
        }
        if (c1829fdA00.A00 != null) {
            String strA01 = A01(86, 25, 2);
            String str2 = c1829fdA00.A00;
            String[] strArr = A0H;
            if (strArr[0].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0H;
            strArr2[1] = "GqoLu3o3sXi8viHYAO3w9oClZx42bFoF";
            strArr2[2] = "rAgvrz7IapEceMHcMdzPAofx66HshLkN";
            map.put(strA01, str2);
        }
    }

    public static boolean A05(C1027Hi c1027Hi) {
        boolean zA2z = C2272mv.A2z(c1027Hi);
        int iA05 = C2272mv.A05(c1027Hi);
        long jCurrentTimeMillis = System.currentTimeMillis() - A0F;
        if (zA2z) {
            long j = A0F;
            String[] strArr = A0H;
            String str = strArr[0];
            String str2 = strArr[6];
            int clickguardTime = str.length();
            if (clickguardTime == str2.length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0H;
            strArr2[7] = "iHhMWVvnkjnFrqYtRUL";
            strArr2[4] = "26cGs68neeVahMKc5kl";
            if (j > 0 && jCurrentTimeMillis < iA05) {
                return true;
            }
        }
        A0F = System.currentTimeMillis();
        return false;
    }

    public final EnumC1767ec A06(String str, String str2, Map<String, String> extraData) {
        EnumC1767ec enumC1767ecA00 = EnumC1767ec.A08;
        new C2301nO(str, this.A08).A04(EnumC2300nN.A0J, extraData);
        if (this.A09.A09(this.A07)) {
            this.A08.ABr(str, extraData);
        } else {
            enumC1767ecA00 = A00(str, str2, extraData);
            if (this.A02 != null && this.A02.A32().A0M() != null && this.A03 != null) {
                AbstractC2427pW.A07(this.A07.A02(), this.A02.A32().A0M(), this.A03);
            }
        }
        return enumC1767ecA00;
    }

    public final InterfaceC1768ed A07() {
        if (this.A01 != null) {
            return this.A01.A0H();
        }
        return null;
    }

    public final void A08() {
        if (this.A01 != null) {
            this.A01 = null;
        }
    }

    public final void A09(InterfaceC1768ed interfaceC1768ed) {
        this.A00 = interfaceC1768ed;
        A02();
    }

    public final void A0A(LA la) {
        this.A02 = la;
    }

    public final void A0B(InterfaceC2465q8 interfaceC2465q8) {
        this.A03 = interfaceC2465q8;
    }

    public final void A0C(InterfaceC2712u7 interfaceC2712u7) {
        this.A0D.add(interfaceC2712u7);
    }

    public final void A0D(InterfaceC2712u7 interfaceC2712u7) {
        this.A04 = interfaceC2712u7;
    }

    public final void A0E(boolean z) {
        this.A05 = z;
    }
}
