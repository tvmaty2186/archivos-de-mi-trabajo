package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2158l2 {
    public static int A00;
    public static int A01;
    public static int A02;
    public static int A03;
    public static int A04;
    public static int A05;
    public static int A06;
    public static int A07;
    public static byte[] A08;
    public static final String A09;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 62);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{-120, -90, -88, -83, -86, 101, -87, -82, -72, -80, 101, -85, -90, -82, -79, -70, -73, -86, 115, -63, -33, -31, -26, -29, -98, -30, -25, -15, -23, -98, -15, -13, -31, -31, -29, -15, -15, -84, -63, -33, -31, -26, -29, -98, -30, -19, -11, -20, -22, -19, -33, -30, -98, -28, -33, -25, -22, -13, -16, -29, -84, -127, -97, -95, -90, -93, 94, -90, -89, -78, 108, -72, -42, -40, -35, -38, -107, -30, -34, -24, -24, -93, -83, -80, -85, -81, -66, -79, -83, -64, -75, -62, -79, -85, -65, -75, -58, -79, -85, -82, -59, -64, -79, -65, -55, -52, -57, -53, -38, -51, -55, -36, -47, -34, -51, -57, -36, -31, -40, -51, -95, -92, -97, -90, -81, -78, -83, -95, -76, -97, -76, -71, -80, -91, 21, 24, 19, 38, 25, 37, 41, 25, 39, 40, 19, 29, 24, -79, -60, -60, -75, -67, -64, -60, -78, -80, -78, -73, -76, 24, 22, 24, 29, 26, 20, 24, 36, 35, 41, 26, 45, 41, -50, -55, -47, -44, -35, -38, -51, -57, -38, -51, -55, -37, -41, -42, 22, 26, 14, 20, 18, 11, 14, 0, 3, -2, 19, 8, 12, 4, 5, 2, -4};
    }

    static {
        A01();
        A09 = C2158l2.class.getSimpleName();
        A05 = AbstractC2195lf.A0o;
        A06 = AbstractC2195lf.A0s;
        A02 = AbstractC2195lf.A0l;
        A01 = AbstractC2195lf.A0k;
        A03 = AbstractC2195lf.A0m;
        A00 = AbstractC2195lf.A0i;
        A04 = AbstractC2195lf.A0n;
        A07 = AbstractC2195lf.A0t;
    }

    public static void A02(C2164lA c2164lA, C2148ks c2148ks, int i2, String str, long j) {
        if (!A06(c2164lA)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), c2148ks.A01);
            jSONObject.put(A00(134, 13, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), c2148ks.A02);
            if (j > 0) {
                jSONObject.put(A00(191, 9, 97), C2485qS.A07(System.currentTimeMillis() - j));
            }
            C2196lg c2196lg = new C2196lg(str);
            c2196lg.A07(jSONObject);
            c2196lg.A05(1);
            c2164lA.A08().AC0(A00(154, 5, 17), i2, c2196lg);
        } catch (Throwable deLogException) {
            c2164lA.A08().A4j(deLogException);
        }
    }

    public static void A03(C2164lA c2164lA, C2153kx c2153kx, String str, int i2, String str2, Long l, Long l2) {
        if (A06(c2164lA)) {
            A05(c2164lA, c2153kx.A06, c2153kx.A07, c2153kx.A08, A00(186, 5, 111), str, i2, str2, l, l2, null);
        }
    }

    public static void A04(C2164lA c2164lA, C2157l1 c2157l1, boolean z) {
        if (!A06(c2164lA)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), c2157l1.A01);
            jSONObject.put(A00(134, 13, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), c2157l1.A03);
            jSONObject.put(A00(104, 16, 42), c2157l1.A02);
            jSONObject.put(A00(159, 13, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), c2157l1.A00);
            if (C2272mv.A2U(c2164lA)) {
                jSONObject.put(A00(200, 3, 82), c2157l1.A04);
            }
            String strA00 = z ? A00(61, 10, 0) : A00(71, 11, 55);
            int i2 = z ? A05 : A06;
            C2196lg c2196lg = new C2196lg(strA00);
            c2196lg.A07(jSONObject);
            c2196lg.A05(1);
            c2164lA.A08().AC0(A00(154, 5, 17), i2, c2196lg);
        } catch (Throwable th) {
            c2164lA.A08().A4j(th);
        }
    }

    public static void A05(C2164lA c2164lA, String str, String str2, String str3, String str4, String str5, int i2, String str6, Long l, Long l2, Integer num) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), str);
            jSONObject.put(A00(134, 13, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), str2);
            jSONObject.put(A00(104, 16, 42), str4);
            if (str6 != null) {
                jSONObject.put(A00(172, 14, 42), str6);
            }
            if (l != null) {
                jSONObject.put(A00(82, 22, 14), String.valueOf(l));
            }
            if (l2 != null) {
                jSONObject.put(A00(191, 9, 97), String.valueOf(l2));
            }
            if (num != null) {
                jSONObject.put(A00(147, 7, 18), String.valueOf(num));
            }
            jSONObject.put(A00(159, 13, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), str5);
            if (C2272mv.A2U(c2164lA)) {
                jSONObject.put(A00(200, 3, 82), str3);
            }
            String strA00 = A00(19, 19, 64);
            if (i2 == A03) {
                strA00 = A00(38, 23, 64);
            } else if (i2 == A01) {
                strA00 = A00(0, 19, 7);
            }
            C2196lg c2196lg = new C2196lg(strA00);
            c2196lg.A07(jSONObject);
            c2196lg.A05(1);
            c2164lA.A08().AC0(A00(154, 5, 17), i2, c2196lg);
        } catch (Throwable th) {
            c2164lA.A08().A4j(th);
        }
    }

    public static boolean A06(C2164lA c2164lA) {
        int iA06;
        if (c2164lA.A05().AB6()) {
            iA06 = 1;
        } else {
            iA06 = AbstractC2274mx.A06(c2164lA);
        }
        if (iA06 == 0) {
            return false;
        }
        return iA06 <= 0 || c2164lA.A09().A00() <= 1.0d / ((double) iA06);
    }
}
