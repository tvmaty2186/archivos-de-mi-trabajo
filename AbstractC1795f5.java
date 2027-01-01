package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1795f5 {
    public static byte[] A00;
    public static String[] A01 = {"k8frRPm7mgDqxAioixpogczqOVsCxRz8", "VyYaCRL1y3X", "xcDZJmUacSFiJANDAcoJ8UiTqUSchCBm", "q1LjJBebIK3uZB", "OZ3nRZor67qkEvoJ2248OadtkqMar1jr", "9EpE4gWNiaa9VWptaK6T5q1Hhg83q3wa", "tRUyTf0EhWGqzTGUgievnYWyHE", "mWi8o8YvCa"};

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{64, 87, 69, 83, 64, 86, 87, 86, 109, 68, 91, 86, 87, 93};
        String[] strArr = A01;
        if (strArr[6].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        A01[0] = "wdMA9wmxCDvCLZH0HoZEqH4eQGBlUk25";
    }

    static {
        A01();
    }

    public static void A02(C1027Hi c1027Hi, C07837g c07837g, InterfaceC1796f6 interfaceC1796f6, AtomicBoolean atomicBoolean, LG lg) {
        String strA08 = c07837g.A32().A0I().A08();
        if (TextUtils.isEmpty(strA08)) {
            interfaceC1796f6.AGw(lg, AdError.INTERNAL_ERROR);
            return;
        }
        C2155kz c2155kz = new C2155kz(c1027Hi);
        c2155kz.A0e(new C2301nO(c07837g.A37(), c1027Hi.A0A()));
        c2155kz.A0c(new C2153kx(strA08, AbstractC1844fs.A00(c07837g.A32().A0I()), AbstractC1844fs.A01(c07837g.A32().A0I()), c07837g.A1r(), A00(0, 14, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)));
        c2155kz.A0X(new LH(atomicBoolean, interfaceC1796f6, lg), new C2148ks(c07837g.A1r(), A00(0, 14, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)));
    }
}
