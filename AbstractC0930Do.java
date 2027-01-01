package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.widget.RelativeLayout;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Do, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC0930Do extends RelativeLayout implements InterfaceC2447pq {
    public static byte[] A0G;
    public static String[] A0H = {"GLI61c", "Gbf2n", "7bd7TV7pMbRIF38Nborxv5epDmSsEj2C", "cQLaEEMMEiimfofb8zDJfbgqVtv3fmi7", "aVi4o9E6lLTFPv8kc2NfhQTkHmvWHalD", "NCa69VsR", "Lfh54ChHEBOQerOMfcW", "6zIvkyWJ8mnF"};
    public static final int A0I;
    public String A00;
    public boolean A01;
    public boolean A02;
    public final AbstractC1609c3 A03;
    public final boolean A04;
    public final boolean A05;
    public final int A06;
    public final int A07;
    public final LA A08;
    public final C1027Hi A09;
    public final InterfaceC2293nG A0A;
    public final C2449ps A0B;
    public final C2486qT A0C;
    public final InterfaceC2528r9 A0D;
    public final InterfaceC2584s3 A0E;
    public final C1608c2 A0F;

    public static String A1W(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A1X() {
        byte[] bArr = {124, 51, 58, 124, 85, 112, 52};
        String[] strArr = A0H;
        if (strArr[3].charAt(23) == strArr[2].charAt(23)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0H;
        strArr2[3] = "h3qn7WLUBJgp6gvgJ4ymnM7ynHZRVVWd";
        strArr2[2] = "JzPss5ZdN0xJNYiAE3LRHVWltNu3eEAA";
        A0G = bArr;
    }

    public abstract EnumC1767ec A1a(String str);

    public abstract void A1g();

    public abstract void A1h();

    public abstract void A1j(boolean z);

    public abstract void A1k(boolean z);

    public abstract boolean A1o();

    public abstract boolean A1p();

    public abstract boolean A1q();

    public abstract C2666tN getFullScreenAdStyle();

    static {
        A1X();
        A0I = (int) (AbstractC2454px.A02 * 80.0f);
    }

    public AbstractC0930Do(C1027Hi c1027Hi, InterfaceC2584s3 interfaceC2584s3, InterfaceC2293nG interfaceC2293nG, LA la, int i2, boolean z, boolean z2, InterfaceC2528r9 interfaceC2528r9, int i3) {
        super(c1027Hi);
        this.A0C = new C2486qT();
        this.A02 = false;
        this.A01 = true;
        this.A00 = A1W(0, 0, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        this.A03 = new C0931Dp(this);
        this.A07 = i2;
        this.A06 = i3;
        this.A09 = c1027Hi;
        this.A05 = z;
        this.A04 = z2;
        this.A0D = interfaceC2528r9;
        this.A0E = interfaceC2584s3;
        this.A08 = la;
        this.A0A = interfaceC2293nG;
        this.A0F = new C1608c2(this, 1, new WeakReference(this.A03), c1027Hi);
        this.A0F.A0W(la.A1J());
        this.A0F.A0X(la.A1K());
        this.A0B = C2449ps.A00(this.A09, this.A08, this);
        if (this.A08.A2M()) {
            this.A00 = A1V(this.A07, i3);
        }
    }

    public static String A1V(int i2, int i3) {
        return A1W(4, 3, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) + (i2 + 1) + A1W(0, 4, 51) + i3;
    }

    public void A1b() {
        this.A0B.A03();
    }

    public void A1c() {
    }

    public void A1d() {
    }

    public void A1e() {
    }

    public final void A1f() {
        if (!this.A02) {
            this.A0F.A0U();
            this.A02 = true;
        }
    }

    public void A1i(boolean z) {
    }

    public boolean A1l() {
        return false;
    }

    public boolean A1m() {
        return false;
    }

    public boolean A1n() {
        return false;
    }

    public boolean A1r(int i2, int i3, Intent intent) {
        return false;
    }

    public LA getAdDataBundle() {
        return this.A08;
    }

    public C1608c2 getAdViewabilityChecker() {
        return this.A0F;
    }

    public int getCurrentPlayCount() {
        return 0;
    }

    public C2486qT getTouchDataRecorder() {
        return this.A0C;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
