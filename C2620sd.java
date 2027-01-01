package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2620sd extends LinearLayout {
    public final Handler A00;
    public final ImageView A01;
    public final ImageView A02;
    public final C1825fZ A03;
    public final C1888ga A04;
    public final C1027Hi A05;
    public final C2301nO A06;
    public final InterfaceC2528r9 A07;
    public final Runnable A08;
    public final String A09;

    public C2620sd(C1027Hi c1027Hi, LA la, C2301nO c2301nO, InterfaceC2528r9 interfaceC2528r9) {
        super(c1027Hi);
        this.A00 = new Handler(Looper.getMainLooper());
        this.A08 = new RunnableC2618sb(this);
        this.A05 = c1027Hi;
        this.A09 = la.A37();
        this.A03 = la.A35();
        this.A07 = interfaceC2528r9;
        this.A06 = c2301nO;
        this.A04 = AbstractC1889gb.A00(c1027Hi.A02());
        this.A01 = A01(EnumC2506qn.AD_CHOICE_V2_COLLAPSE, 1104);
        addView(this.A01);
        this.A02 = A01(EnumC2506qn.AD_CHOICE_V2_EXPAND, 1105);
        addView(this.A02);
        A07(8);
        setOnClickListener(new ViewOnClickListenerC2619sc(this));
    }

    private final ImageView A01(EnumC2506qn enumC2506qn, int i2) {
        ImageView imageView = new ImageView(this.A05);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        imageView.setImageBitmap(AbstractC2507qo.A01(enumC2506qn));
        AbstractC2495qc.A0H(i2, imageView);
        return imageView;
    }

    public final void A04() {
        this.A00.removeCallbacksAndMessages(null);
    }

    public final void A05() {
        this.A00.removeCallbacks(this.A08);
        A07(8);
    }

    public final void A06() {
        if (this.A06 != null) {
            this.A06.A04(EnumC2300nN.A0A, null);
        }
        if (this.A04.A0O(this.A05.A02(), true)) {
            this.A07.ABW(this.A09, this.A03);
        } else {
            if (TextUtils.isEmpty(this.A03.A00())) {
                return;
            }
            C2416pK.A0P(new C2416pK(), this.A05, AbstractC2420pP.A00(this.A03.A00()), this.A09);
        }
    }

    public final void A07(int i2) {
        if (i2 == 0) {
            this.A02.setVisibility(0);
            this.A01.setVisibility(8);
        } else {
            this.A02.setVisibility(8);
            this.A01.setVisibility(0);
        }
    }
}
