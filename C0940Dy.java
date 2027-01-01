package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0940Dy extends AbstractRunnableC2388oq {
    public static byte[] A02;
    public final /* synthetic */ C2833w4 A00;
    public final /* synthetic */ C5V A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 46);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{93, 106, 121, 121, 122, 109, 118, 113, 120, Utf8.REPLACEMENT_BYTE, 118, 113, 123, 122, 121, 118, 113, 118, 107, 122, 115, 102};
    }

    public C0940Dy(C2833w4 c2833w4, C5V c5v) {
        this.A00 = c2833w4;
        this.A01 = c5v;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        if (this.A00.A0D.getState() != EnumC1618cC.A02 || this.A00.A0D.getCurrentPositionInMillis() != A00()) {
            return;
        }
        this.A00.A0I(A00(0, 22, 49));
    }
}
