package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2658tF implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ F6 A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-58, -57, -44, -38, -39, -97, -57, -47, -58, -45, -48, 20, 33, 18, 20, 22, 39, 28, 41, 28, 39, 44, -60, -47, -57, -43, -46, -52, -57, -111, -52, -47, -41, -56, -47, -41, -111, -60, -58, -41, -52, -46, -47, -111, -71, -84, -88, -70};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(this.A00.A07) && !A00(0, 11, 35).equals(this.A00.A07)) {
                Intent intent = new Intent(A00(22, 26, 33), AbstractC2420pP.A00(this.A00.A07));
                intent.addFlags(268435456);
                this.A00.A09.A0F().AAc();
                try {
                    C2406p8.A0F(this.A00.A09, intent);
                    if (this.A00.A06 != null) {
                        this.A00.A06.AG4();
                        return;
                    }
                    return;
                } catch (C2404p6 e) {
                    Throwable cause = e.getCause();
                    C2404p6 cause2 = e;
                    if (cause != null) {
                        cause2 = e.getCause();
                    }
                    this.A00.A09.A08().ABz(A00(11, 11, 113), AbstractC2195lf.A00, new C2196lg(cause2));
                    return;
                }
                AbstractC2380oi.A00(th, this);
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }

    public ViewOnClickListenerC2658tF(F6 f6) {
        this.A00 = f6;
    }
}
