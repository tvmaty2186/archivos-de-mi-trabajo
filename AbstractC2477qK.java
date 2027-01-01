package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2477qK {
    public static byte[] A00;
    public static final Pattern A01;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{89, 45, 2, 90, 16, 5, 45, 2, 90, 42, 16, 92, 11, 95, 44, 90, 88, 42, 48, 92, 43, 44, 95, 91, 120, 78, 73, 73, 94, 85, 79, 27, 72, 79, 90, 88, 80, 27, 79, 73, 90, 88, 94, 33, 45, 47, 108, 36, 35, 33, 39, 32, 45, 45, 41, 108, 35, 38, 49};
    }

    static {
        A07();
        A01 = Pattern.compile(A02(0, 24, 13));
    }

    public static String A00() {
        return A06(new Exception(A02(24, 19, 71)), -1, -1, false);
    }

    public static String A01(int i2) {
        if (i2 <= 0) {
            return null;
        }
        float rate = new Random().nextFloat();
        if (rate >= 1.0f / i2) {
            return null;
        }
        return A00();
    }

    public static String A03(Context context, Throwable th) {
        int iA0K = C2272mv.A0K(context);
        int maxStacktraceLines = C2272mv.A01(context);
        return A06(th, iA0K, maxStacktraceLines, C2272mv.A1h(context));
    }

    public static String A04(String str) {
        Matcher matcher = A01.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return str;
    }

    public static String A06(Throwable th, int i2, int i3, boolean z) {
        String strA02 = A02(0, 0, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        if (th == null) {
            return strA02;
        }
        try {
            G8 g8 = new G8();
            InterfaceC2475qI g7 = g8;
            if (i3 >= 0) {
                g7 = new G6(g7, i3);
            }
            if (i2 >= 0) {
                g7 = new G5(g7, i2, i2);
            }
            if (z) {
                g7 = new G7(g7);
            }
            G9 g9 = new G9(g8, 1, g7);
            th.printStackTrace(new PrintWriter(new C2476qJ(g9)));
            g9.flush();
            return g8.toString();
        } catch (Exception unused) {
            return strA02;
        }
    }

    public static boolean A08(C2474qH c2474qH) {
        String middle = c2474qH.A02();
        if (middle == null) {
            return false;
        }
        if (A0A(middle)) {
            return true;
        }
        Iterator<String> it = c2474qH.A01().iterator();
        while (it.hasNext()) {
            if (A0A(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = c2474qH.A00().iterator();
        while (it2.hasNext()) {
            if (A0A(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0A(String str) {
        return str.contains(A02(43, 16, 62));
    }
}
