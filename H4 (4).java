package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class H4 implements InterfaceC1473Zq {
    public static byte[] A02;
    public final /* synthetic */ C1026Hh A00;
    public final /* synthetic */ InterfaceC1490a7 A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-120, -121, -125, -106, -105, -108, -121, -127, -123, -111, -112, -120, -117, -119};
    }

    public H4(InterfaceC1490a7 interfaceC1490a7, C1026Hh c1026Hh) {
        this.A01 = interfaceC1490a7;
        this.A00 = c1026Hh;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1473Zq
    public final void A5I() {
        try {
            C2272mv.A0T(this.A00).A3A(this.A01.A8J().optJSONObject(A00(0, 14, 2)));
        } catch (JSONException e) {
            this.A00.A08().A4j(e);
        }
    }
}
