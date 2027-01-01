package com.facebook.ads.redexgen.X;

import android.provider.Settings;
import android.text.TextUtils;
import com.applovin.shadow.okio.Utf8;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1523af {
    public static InterfaceC1603bx A00;
    public static byte[] A01;
    public static String[] A02 = {"b", "jWWIi2TrnHAAyoG5itvaKpzBpE6rwsKb", "4piz2zd6PBPCOA5LKuru6huyc0Gk9hmI", "ThWxRwfxtMClt6xxWNEGrvPqHoOGiBgN", "VC0ltrZe3ujZ5yBmE9F34w5pTHRf8GMT", "g0Z7XyqsbnnTrD4DkPgr08gcmreNHhpx", "VVYGWntGozQ2sTcwE1XxLnyTeGzWkyyX", "XVqTwdXEkxL4UUDwn3dakWK60VTsxJd5"};
    public static final Set<String> A03;
    public static final Set<String> A04;
    public static final AtomicBoolean A05;

    public static String A05(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A01 = new byte[]{36, 101, 110, 8, 85, 68, 11, 77, 77, 2, 127, 10, 123, 99, 73, 104, 8, 85, 98, 15, 86, 84, 94, 81, 8, 82, 77, 74, 8, 111, 85, 73, 81, 7, 48, 127, 32, 7, 58, 38, 2, Utf8.REPLACEMENT_BYTE, 42, 33, 62, 34, 103, 27, 33, 42, 8, 36, 58, 62, 126, 37, 26, 36, 99, 53, 30, Utf8.REPLACEMENT_BYTE, 113, 70, 13, 127, 119, 30, 59, 10, 123, 54, 3, 12, 43, 35, 38, 123, 61, Utf8.REPLACEMENT_BYTE, 59, 54, 62, 14, 10, 44, 53, 23, 0, 42, 14, 114, 69, 107, 64, 81, 82, 74, 87, 78, 76, 75, 66, 5, 71, 64, 67, 74, 87, 64, 5, 76, 75, 76, 81, 4, 113, 115, 113, 96, 31, 72, 71, 115, 75, 77, 98, 79, 2, 93, 72, 124, 123, 77, 71, 80, 124, 97, 28, 64, 89, 78, 100, 20, 35, 54, 62, 37, 39, 59, 54, 57, 50, 8, 58, 56, 51, 50, 8, 56, 57, 7, 12, 29, 30, 6, 27, 2, 19, 8, 61, 85, 32, 53, 9, 53, 13, 36, 94, 55, 82, 49, 49, 50, 3, 36, 23, 40, 21, 33, 47, 95, 11, 1, 54, 90, 109};
    }

    static {
        A07();
        A03 = new HashSet();
        A04 = new HashSet();
        A03.add(A05(6, 29, 2));
        A04.add(A05(168, 29, 95));
        A04.add(A05(35, 29, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE));
        A04.add(A05(64, 29, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        A04.add(A05(Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 29, 17));
        A05 = new AtomicBoolean();
    }

    public static InterfaceC1598bs A00(C2164lA c2164lA) {
        return A03(true, c2164lA);
    }

    public static InterfaceC1598bs A01(C2164lA c2164lA) {
        return A02(true, c2164lA);
    }

    public static InterfaceC1598bs A02(boolean z, C2164lA c2164lA) {
        C1576bW c1576bW = new C1576bW();
        C1571bR c1571bRA04 = A04(c2164lA);
        if (A0B(c2164lA)) {
            c1576bW.A05(true);
        } else {
            c1576bW.A02(A04);
            c1576bW.A01(A03);
        }
        if (C2422pR.A04()) {
            Map<String, String> mapA02 = C2422pR.A02();
            String[] strArr = A02;
            if (strArr[2].charAt(7) == strArr[1].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "6CjO7LbqJIONUadrRHmx0RuGBypxStir";
            strArr2[3] = "VKsjD9ddp6JrHwn0FL0Df9QGs7RhJ4JT";
            c1571bRA04.A08(mapA02);
        }
        C0838Aa c0838AaA00 = AbstractC1595bp.A00();
        C1576bW networkModuleConfigurationBuilder = c1576bW.A00(c1571bRA04.A09());
        return c0838AaA00.A00(networkModuleConfigurationBuilder.A03(z).A04(c2164lA.A05().AB6()).A06(), c2164lA.A08(), ExecutorC2500qh.A01());
    }

    public static InterfaceC1598bs A03(boolean z, C2164lA c2164lA) {
        return AbstractC1595bp.A00().A00(new C1576bW().A03(z).A00(A04(c2164lA).A09()).A04(c2164lA.A05().AB6()).A06(), c2164lA.A08(), ExecutorC2500qh.A01());
    }

    public static C1571bR A04(C2164lA c2164lA) {
        A08(c2164lA);
        C1571bR c1571bR = new C1571bR();
        if (A0B(c2164lA) || C2422pR.A04()) {
            c1571bR.A02(360000).A04(UnityAdsConstants.RequestPolicy.RETRY_MAX_DURATION);
        } else {
            c1571bR.A02(C2272mv.A07(c2164lA)).A04(C2272mv.A09(c2164lA));
        }
        c1571bR.A03(C2272mv.A08(c2164lA)).A05(C2272mv.A0A(c2164lA)).A06(C2272mv.A0B(c2164lA));
        synchronized (C1523af.class) {
            if (A00 != null && (A00 instanceof InterfaceC1603bx)) {
                c1571bR.A07(A00);
            }
        }
        return c1571bR;
    }

    public static void A06() {
        A05.set(true);
    }

    public static void A08(C2164lA c2164lA) {
        if (!A05.get()) {
            c2164lA.A08().ABz(A05(161, 7, 81), AbstractC2195lf.A21, new C2196lg(A05(93, 23, 29)));
        }
    }

    public static synchronized void A09(InterfaceC1603bx interfaceC1603bx) {
        A00 = interfaceC1603bx;
    }

    public static boolean A0A(C2164lA c2164lA) {
        return Settings.Global.getInt(c2164lA.getContentResolver(), A05(145, 16, 111), 0) != 0;
    }

    public static boolean A0B(C2164lA c2164lA) {
        String strAA3 = c2164lA.A05().AA3();
        if (!TextUtils.isEmpty(strAA3)) {
            String urlPrefix = A05(3, 3, 30);
            if (!strAA3.endsWith(urlPrefix)) {
                String urlPrefix2 = A05(0, 3, 50);
                if (strAA3.endsWith(urlPrefix2)) {
                }
            }
            return true;
        }
        return false;
    }
}
