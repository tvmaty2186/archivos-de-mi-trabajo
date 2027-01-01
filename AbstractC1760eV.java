package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class AbstractC1760eV {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 4);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{31, 2, 21, 37, 22, 31, 20, 16, 13, 26, 42, 7, 16, 17, 28, 7};
    }

    public static long A00(InterfaceC1761eW interfaceC1761eW) {
        return interfaceC1761eW.A7H(A02(0, 7, 126), -1L);
    }

    public static Uri A01(InterfaceC1761eW interfaceC1761eW) {
        String strA7J = interfaceC1761eW.A7J(A02(7, 9, 113), null);
        if (strA7J == null) {
            return null;
        }
        return Uri.parse(strA7J);
    }
}
