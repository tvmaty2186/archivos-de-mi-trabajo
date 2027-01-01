package com.facebook.ads.redexgen.X;

import android.view.View;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class H2 extends C2j implements View.OnAttachStateChangeListener {
    public static byte[] A02;
    public final View A00;
    public final C1026Hh A01;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{8, 55, 59, 41, 46, 49, 55, 48, 42, 126, 8, 55, 59, 41, 126, 50, 55, 56, 59, 61, 39, 61, 50, 59, 126, 61, 44, Utf8.REPLACEMENT_BYTE, 45, 54, 55, 48, 57, 126, 45, 42, Utf8.REPLACEMENT_BYTE, 44, 42, 13, 61, Utf8.REPLACEMENT_BYTE, 48, 126, 126, 113, 78, 66, 80, 87, 72, 78, 73, 83, 7, 113, 78, 66, 80, 7, 75, 78, 65, 66, 68, 94, 68, 75, 66, 7, 68, 85, 70, 84, 79, 78, 73, 64, 7, 84, 83, 70, 85, 83, 116, 68, 70, 73, 105, 72, 80, 7, 7, 113, 78, 66, 80, 87, 72, 78, 73, 83, 7, 113, 78, 66, 80, 7, 75, 78, 65, 66, 68, 94, 68, 75, 66, 7, 68, 85, 70, 84, 79, 78, 73, 64, 7, 84, 83, 72, 87, 116, 68, 70, 73, 7, 7, 80, 70, 64, 76, 77, 71, 124, 64, 75, 66, 77, 77, 70, 79};
    }

    public H2(View view, C1026Hh c1026Hh) {
        this.A00 = view;
        this.A01 = c1026Hh;
        this.A00.addOnAttachStateChangeListener(this);
        if (A07()) {
            try {
                A03();
            } catch (Throwable th) {
                this.A01.A08().ABz(A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 14, 82), 3600, new C2196lg(A01(0, 45, 47) + th.getMessage()));
            }
        }
    }

    public final void A06() {
        try {
            A03();
        } catch (Throwable th) {
            this.A01.A08().ABz(A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 14, 82), 3600, new C2196lg(A01(45, 48, 86) + th.getMessage()));
        }
    }

    public final boolean A07() {
        return AbstractC1949hb.A0H(this.A00);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        try {
            A03();
        } catch (Throwable th) {
            this.A01.A08().ABz(A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 14, 82), 3600, new C2196lg(A01(0, 45, 47) + th.getMessage()));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        try {
            A04();
        } catch (Throwable th) {
            this.A01.A08().ABz(A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 14, 82), 3600, new C2196lg(A01(93, 44, 86) + th.getMessage()));
        }
    }
}
