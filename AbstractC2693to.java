package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.to, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2693to extends LinearLayout {
    public static byte[] A0A;
    public static String[] A0B = {"cmzsI0MqV", "rmZj6bXGr2Mc3k6GGfUNTI8ab", "Oqa2BQOYUIgPEQnUKqUaSgjmS1hAy2aw", "VbR8t651F3u5xAC0yd", "KwIIB1PdAD0xOvkamO3Meu", "6KEr", "QBka00Gf2XeExLF7IYa6e3", ""};
    public static final LinearLayout.LayoutParams A0C;
    public LinearLayout A00;
    public TextView A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final View.OnClickListener A05;
    public final RelativeLayout A06;
    public final C1027Hi A07;
    public final ViewOnClickListenerC0953El A08;
    public final C2730uP A09;

    public static String A0h(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0i() {
        byte[] bArr = {-56, -53, -53, -52, -37, -56, -48, -45, -38};
        if (A0B[1].length() != 25) {
            throw new RuntimeException();
        }
        A0B[2] = "W8PIFEgMaUlhByfzvyeLgAFdtcDk8ZOz";
        A0A = bArr;
    }

    public abstract void A0l(int i2);

    static {
        A0i();
        A0C = new LinearLayout.LayoutParams(-2, -2);
    }

    public AbstractC2693to(C1027Hi c1027Hi, ViewOnClickListenerC0953El viewOnClickListenerC0953El, int i2, C1813fN c1813fN, boolean z, String str, InterfaceC2293nG interfaceC2293nG, InterfaceC2528r9 interfaceC2528r9, C1608c2 c1608c2, C2486qT c2486qT, C1819fT c1819fT, boolean z2, String str2) {
        super(c1027Hi);
        this.A02 = A0h(0, 0, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        AbstractC2495qc.A0L(this);
        this.A07 = c1027Hi;
        this.A04 = i2;
        this.A03 = z2;
        this.A02 = str2;
        this.A09 = new C2730uP(c1027Hi);
        AbstractC2495qc.A0O(this.A09, 0);
        AbstractC2495qc.A0H(1106, this.A09);
        if (z2) {
            this.A00 = new LinearLayout(c1027Hi);
            this.A01 = new TextView(c1027Hi);
            AbstractC2495qc.A0L(this.A01);
        }
        if (viewOnClickListenerC0953El == null) {
            this.A08 = new ViewOnClickListenerC0953El(c1027Hi, str, c1813fN, z, interfaceC2293nG, interfaceC2528r9, c1608c2, c2486qT, c1819fT);
        } else {
            this.A08 = viewOnClickListenerC0953El;
        }
        AbstractC2495qc.A0H(1001, this.A08);
        this.A05 = AbstractC2744ud.A03(this.A08, A0h(0, 9, 54));
        this.A06 = new RelativeLayout(c1027Hi);
        this.A06.setLayoutParams(A0C);
        AbstractC2495qc.A0L(this.A06);
    }

    public void A0j() {
    }

    public void A0k() {
        this.A09.setOnClickListener(this.A05);
    }

    public void A0m(boolean z) {
    }

    public final ViewOnClickListenerC0953El getCTAButton() {
        return this.A08;
    }

    public View getExpandableLayout() {
        return null;
    }

    public final ImageView getIconView() {
        return this.A09;
    }

    public void setInfo(C1811fL c1811fL, C1815fP c1815fP, String str, String str2, InterfaceC2465q8 interfaceC2465q8, InterfaceC2712u7 interfaceC2712u7) {
        this.A08.setCta(c1815fP, str, new HashMap(), interfaceC2465q8, interfaceC2712u7);
        new AsyncTaskC0961Et(this.A09, this.A07).A05(this.A04, this.A04).A07(str2);
    }

    public void setTitleMaxLines(int i2) {
    }
}
