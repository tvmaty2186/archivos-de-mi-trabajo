package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2573rs implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C07475w A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{119, 116, 112, 115, 116, -127};
    }

    public ViewOnClickListenerC2573rs(C07475w c07475w) {
        this.A00 = c07475w;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A03 = true;
            if (this.A00.A01 != null) {
                this.A00.A01.A1P(A00(0, 6, 5));
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
