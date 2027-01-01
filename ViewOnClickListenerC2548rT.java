package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2548rT implements View.OnClickListener {
    public static byte[] A01;
    public static String[] A02 = {"dEVAdbQ3JOI9a4c3eafK4uZgCR8", "ymvDf94i2A8vhGA1mUADTbxtPZwSGYI", "TtxEF7730Ef1t", "seYdh1g", "6C30avWoWpOreww", "osFOvjPHrfZLP1x47AbYHhCov2gJpzDB", "N", "suZqvQAlLuViropv8"};
    public final /* synthetic */ C2550rV A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            int i6 = bArrCopyOfRange[i5] ^ i4;
            if (A02[5].charAt(27) != 'J') {
                throw new RuntimeException();
            }
            A02[5] = "0jQT3XclxTbtftDDbHPIfulB6AqJIZPn";
            bArrCopyOfRange[i5] = (byte) (i6 ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{66, 70, 74, 76, 78};
    }

    static {
        A01();
    }

    public ViewOnClickListenerC2548rT(C2550rV c2550rV) {
        this.A00 = c2550rV;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A07.getCTAButton().A0E(A00(0, 5, 112));
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
