package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2144ko {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06;
    public final C2145kp A00;
    public final C2146kq A01;
    public final C1026Hh A02;
    public final InterfaceC1490a7 A03;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{46, 56, 19, 41, 52, 56, 62, 45, Utf8.REPLACEMENT_BYTE};
    }

    static {
        A01();
        A06 = C2144ko.class.getSimpleName();
    }

    public C2144ko(C1026Hh c1026Hh, AH ah, C2145kp c2145kp, C2146kq c2146kq) {
        this.A02 = c1026Hh;
        this.A03 = ah.A63(EnumC1476Zt.A06);
        this.A00 = c2145kp;
        this.A01 = c2146kq;
        this.A03.A4R(new C1035Hq(this));
        A02();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A02() {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            if (!this.A03.ABM()) {
                this.A02.A05().AB6();
                return;
            }
            String btExtras = this.A03.A8J().optString(A00(0, 9, 62));
            if (!TextUtils.isEmpty(btExtras)) {
                this.A00.A04(this.A02, btExtras);
                if (!A04 || C2272mv.A0h(this.A02)) {
                    A04 = true;
                    this.A01.A07();
                }
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
