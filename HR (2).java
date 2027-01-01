package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class HR implements InterfaceC2394ow {
    public static byte[] A01;
    public final /* synthetic */ C1026Hh A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{68, 64, 67, 119, 102, 107, 103, 108, 97, 103, 76, 103, 118, 117, 109, 112, 105, 15, 52, Utf8.REPLACEMENT_BYTE, 34, 42, Utf8.REPLACEMENT_BYTE, 57, 46, Utf8.REPLACEMENT_BYTE, 62, 122, Utf8.REPLACEMENT_BYTE, 40, 40, 53, 40, 116, 121, 104, 123, 105, 114, 69, 105, 114, 115, 127, 118, 126};
    }

    public HR(C1026Hh c1026Hh) {
        this.A00 = c1026Hh;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2394ow
    public final void ABf(int i2, Throwable th) {
        Log.e(A00(0, 17, 13), A00(17, 17, 85), th);
        this.A00.A08().ABz(A00(34, 12, 21), i2, new C2196lg(th));
    }
}
