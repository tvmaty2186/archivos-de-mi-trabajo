package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2746uf implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C0948Eg A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{56, 60, 48, 54, 52};
    }

    public ViewOnClickListenerC2746uf(C0948Eg c0948Eg) {
        this.A00 = c0948Eg;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.getCtaButton().A0E(A00(0, 5, 47));
            if (((AbstractC2754un) this.A00).A08.A0D() != null) {
                ((AbstractC2754un) this.A00).A08.A0D().ADH();
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
