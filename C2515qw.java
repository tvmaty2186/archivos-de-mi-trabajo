package com.facebook.ads.redexgen.X;

import android.os.PowerManager;
import android.util.Log;
import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2515qw {
    public static byte[] A00;
    public static final String A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{100, -105, -126, -124, -113, -109, -120, -114, -115, Utf8.REPLACEMENT_BYTE, -120, -115, Utf8.REPLACEMENT_BYTE, -110, -126, -111, -124, -124, -115, Utf8.REPLACEMENT_BYTE, -120, -115, -109, -124, -111, -128, -126, -109, -120, -107, -124, Utf8.REPLACEMENT_BYTE, -126, -121, -124, -126, -118, 75, Utf8.REPLACEMENT_BYTE, -128, -110, -110, -108, -116, -120, -115, -122, Utf8.REPLACEMENT_BYTE, -120, -115, -109, -124, -111, -128, -126, -109, -120, -107, -124, 77, -103, -104, -96, -114, -101, -46, -55, -45, -53, -39};
    }

    static {
        A01();
        A01 = C2515qw.class.getSimpleName();
    }

    public static boolean A02(C1027Hi c1027Hi) {
        return A03(c1027Hi) && C2516qx.A03(c1027Hi);
    }

    public static boolean A03(C1027Hi c1027Hi) {
        if (c1027Hi == null) {
            return true;
        }
        try {
            return ((PowerManager) c1027Hi.getSystemService(A00(60, 5, 18))).isInteractive();
        } catch (Exception e) {
            Log.e(A01, A00(0, 60, 8), e);
            c1027Hi.A08().ABz(A00(65, 5, 73), AbstractC2195lf.A2S, new C2196lg(e));
            return true;
        }
    }
}
