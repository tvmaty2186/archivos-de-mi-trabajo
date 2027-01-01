package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class K6 implements InterfaceC1878gQ {
    public static byte[] A06;
    public final InterfaceC1857g5 A00;
    public final HandlerC1864gC A01;
    public final C1027Hi A02;
    public final Handler A03;
    public final String A04;
    public final InterfaceC1872gK A05;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{-65, -46, -53, -63, -55, -62, -36, -62, -43, -47, -49, -66, -48, -36, -56, -62, -42, -46, -41, -35, -24, -50, -37, -37, -40, -37, -24, -52, -40, -51, -50, -24, -44, -50, -30, -83, -82, -84, -71, -101, -98, -71, -93, -98, -71, -91, -97, -77, -24, -23, -25, -12, -38, -25, -25, -28, -25, -12, -30, -38, -24, -24, -42, -36, -38, -12, -32, -38, -18};
    }

    public abstract void A08();

    public abstract void A09();

    public abstract void A0A();

    public abstract void A0E(boolean z);

    public K6(C1027Hi c1027Hi, String str, InterfaceC1873gL interfaceC1873gL) {
        this.A02 = c1027Hi;
        this.A04 = str;
        DynamicLoaderFactory.makeLoader(this.A02).getInitApi().onAdLoadInvoked(this.A02);
        this.A00 = new K9(c1027Hi, this);
        this.A01 = new HandlerC1864gC(c1027Hi, this);
        this.A03 = new Handler(Looper.getMainLooper());
        this.A05 = interfaceC1873gL.A61(this.A00, this, this.A01);
    }

    public final InterfaceC1857g5 A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A04;
    }

    public final void A05() {
        if (this.A01.A01) {
            this.A02.A0F().AJE();
            A06();
        } else {
            this.A02.A0F().AJ6();
            this.A01.A02 = true;
            this.A01.A0E(AbstractC2275my.A01.get());
        }
    }

    public final void A06() {
        this.A02.A0F().AJK();
        if (!this.A01.A0F(this.A05.A91(), this.A05.A60(this.A04))) {
            A0A();
            A09();
            this.A02.A0F().AJC();
        }
    }

    public final void A07() {
        if (!C2272mv.A0t(this.A02)) {
            return;
        }
        ExecutorC2488qV.A00(new K7(this));
    }

    public final void A0B(int i2) {
        this.A01.A0D(this.A02, i2);
    }

    public final void A0C(int i2, AdErrorType adErrorType, String str) {
        Bundle bundle = new Bundle();
        String strA01 = A01(48, 21, 113);
        if (str != null) {
            bundle.putString(strA01, str);
        } else {
            bundle.putString(strA01, adErrorType.getDefaultErrorMessage());
        }
        bundle.putInt(A01(17, 18, 101), adErrorType.getErrorCode());
        AFw(i2, this.A04, bundle);
    }

    public final void A0D(Message message) {
        this.A05.AAN(message);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1878gQ
    public final void AFw(int i2, String str, Bundle bundle) {
        Message messageObtain = Message.obtain((Handler) null, i2);
        messageObtain.getData().putString(A01(35, 13, 54), str);
        if (bundle != null) {
            messageObtain.getData().putBundle(A01(0, 17, 89), bundle);
        }
        Runnable callbackApiRunnable = new K8(this, messageObtain);
        this.A03.post(callbackApiRunnable);
    }
}
