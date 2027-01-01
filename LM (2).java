package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class LM extends AbstractC1779ep {
    public static byte[] A02;

    @Nullable
    public final LK A00;
    public final InterfaceC2293nG A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 20);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-89, -90, -77, -77, -86, -73};
    }

    public LM(C1027Hi c1027Hi, AbstractC1780eq abstractC1780eq, C1608c2 c1608c2, InterfaceC2293nG interfaceC2293nG, LK lk) {
        super(c1027Hi, abstractC1780eq, c1608c2);
        this.A01 = interfaceC2293nG;
        this.A00 = lk;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1779ep
    public final void A0A(Map<String, String> map) {
        if (this.A00 != null && !TextUtils.isEmpty(this.A00.A7z())) {
            this.A02.A0F().A3h();
            AbstractC1882gU.A02(this.A00.A0a(), AbstractC2470qD.A00(A00(0, 6, 49)));
            this.A01.AC7(this.A00.A7z(), map);
            if (C2272mv.A19(this.A02)) {
                String string = AdPlacementType.MEDIUM_RECTANGLE.toString();
                C2397oz c2397ozA00 = C2397oz.A00(this.A02);
                String placementType = this.A00.A7z();
                c2397ozA00.A0E(string, placementType);
            }
        }
    }
}
