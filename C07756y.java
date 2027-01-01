package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07756y extends AbstractC0971Fd {
    public static String[] A0F = {"Wig1hLPkKRVxVmj3WWn5TJs0oa9CPoof", "nXJy7w8xrBopQigqFpns", "L9zf6W9Mlj7Zg9Gn", "g2eJG", "3uE", "W6oSc", "Ua6HLBUtKyHuD7Z", "bgivUb39KQdrYsEepiJJw5K7MLLYT62o"};
    public C5Z A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public final ViewGroup A04;
    public final C2155kz A05;
    public final InterfaceC2293nG A06;
    public final C0868Be A07;
    public final BM A08;
    public final BK A09;
    public final C0859Av A0A;
    public final ViewOnClickListenerC0856As A0B;
    public final C0855Ar A0C;
    public final AbstractC1609c3 A0D;
    public final C1608c2 A0E;

    public C07756y(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, C2155kz c2155kz, C2301nO c2301nO, View.OnClickListener onClickListener, LA la) {
        super(c1027Hi, onClickListener, c2301nO, la);
        this.A03 = false;
        this.A02 = false;
        this.A08 = new BM() { // from class: com.facebook.ads.redexgen.X.70
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC2241mQ
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C5Y c5y) {
                if (C2272mv.A1T(((AbstractC0971Fd) this.A00).A08)) {
                    this.A00.A07.A0f(EnumC1733e4.A03, 30);
                }
            }
        };
        this.A09 = new C07766z(this);
        this.A06 = interfaceC2293nG;
        this.A05 = c2155kz;
        this.A0D = A00();
        this.A0E = A07();
        this.A04 = new FrameLayout(c1027Hi);
        addView(this.A04, new RelativeLayout.LayoutParams(-1, -1));
        this.A07 = A01(c2301nO);
        this.A0B = A04();
        this.A0A = A03();
        this.A0C = A06(c2301nO);
        AbstractC2495qc.A0L(this.A0C);
        A0G();
    }

    private C0970Fc A00() {
        return new C0970Fc(this);
    }

    private C0868Be A01(C2301nO c2301nO) {
        C0868Be c0868Be = new C0868Be(super.A08);
        AbstractC2495qc.A0L(c0868Be);
        c0868Be.setFunnelLoggingHandler(c2301nO);
        c0868Be.getEventBus().A03(this.A08, this.A09);
        if (C2272mv.A1V(super.A08)) {
            c0868Be.setVolume(0.0f);
        }
        boolean zA1Q = C2272mv.A1Q(super.A08);
        if (A0F[4].length() != 3) {
            throw new RuntimeException();
        }
        A0F[5] = "REocw";
        if (!zA1Q) {
            c0868Be.setOnClickListener(new ViewOnClickListenerC2546rR(this));
        }
        RelativeLayout.LayoutParams videoLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        videoLayoutParams.addRule(13);
        addView(c0868Be, videoLayoutParams);
        return c0868Be;
    }

    private C0859Av A03() {
        C0859Av c0859Av = new C0859Av(super.A08);
        c0859Av.setTextColor(-1);
        AbstractC2495qc.A0b(c0859Av, false, 12);
        c0859Av.setGravity(17);
        this.A07.A0g(c0859Av);
        return c0859Av;
    }

    private ViewOnClickListenerC0856As A04() {
        ViewOnClickListenerC0856As viewOnClickListenerC0856As = new ViewOnClickListenerC0856As(super.A08);
        this.A07.A0g(viewOnClickListenerC0856As);
        return viewOnClickListenerC0856As;
    }

    private C0855Ar A06(C2301nO c2301nO) {
        C0855Ar c0855Ar = new C0855Ar(super.A08, c2301nO, true);
        c0855Ar.setBackgroundPaintColor(855638016);
        this.A07.A0g(c0855Ar);
        return c0855Ar;
    }

    private C1608c2 A07() {
        return new C1608c2(this, 50, true, new WeakReference(this.A0D), super.A08);
    }

    private void A09() {
        if (getVisibility() == 0 && this.A02 && hasWindowFocus()) {
            this.A0E.A0U();
            return;
        }
        if (super.A05 != null) {
            super.A05.A0P();
        }
        this.A0E.A0V();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0971Fd
    public final void A0E() {
        this.A0E.A0V();
        this.A07.getEventBus().A04(this.A08, this.A09);
        this.A07.A0X();
        if (super.A05 != null) {
            super.A05.A0O();
        }
        C0868Be c0868Be = this.A07;
        String[] strArr = A0F;
        if (strArr[3].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        A0F[5] = "m52FM";
        AbstractC2495qc.A0K(c0868Be);
        if (this.A00 != null) {
            this.A00.A0p();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0971Fd
    public final void A0F() {
        super.A0F();
        this.A0C.A09();
        this.A03 = true;
        this.A0E.A0U();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0971Fd
    public final void A0G() {
        super.A0G();
        if (C2272mv.A1W(super.A08)) {
            AbstractC2495qc.A0K(this.A0B);
            this.A0B.setLayoutParams(A0D(true, false));
            addView(this.A0B);
        }
        if (C2272mv.A1S(super.A08)) {
            AbstractC2495qc.A0K(this.A0A);
            this.A0A.setLayoutParams(A0D(true, true));
            addView(this.A0A);
        }
        if (C2272mv.A1U(super.A08)) {
            AbstractC2495qc.A0K(this.A0C);
            this.A0C.setLayoutParams(A0D(false, false));
            addView(this.A0C);
        }
        if (super.A04 != null) {
            AbstractC2495qc.A0K(super.A04);
            if (C2272mv.A1U(super.A08)) {
                super.A04.setLayoutParams(AbstractC0971Fd.A0B(this.A0C));
            } else {
                super.A04.setLayoutParams(AbstractC0971Fd.A0B(null));
            }
            addView(super.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0971Fd
    public final boolean A0H() {
        return this.A07.A0m();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0971Fd
    public final boolean A0I() {
        if (getMeasuredWidth() <= 0 || this.A07.getMeasuredWidth() <= 0) {
            return true;
        }
        int measuredWidth = (int) (((double) (getMeasuredWidth() - this.A07.getMeasuredWidth())) / 2.0d);
        int i2 = AbstractC0971Fd.A0C;
        int widthGap = AbstractC0971Fd.A0B;
        return measuredWidth > i2 + (widthGap * 2);
    }

    public final C07756y A0J(String str, String str2, String str3, String str4, String str5) {
        this.A01 = str2;
        this.A07.setVideoURI(this.A05.A0T(str2));
        this.A00 = new C5Z(super.A08, this.A06, this.A07, str);
        if (str3 != null) {
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            String[] strArr = A0F;
            String str6 = strArr[3];
            String cachedVideoUrl = strArr[1];
            if (str6.length() == cachedVideoUrl.length()) {
                throw new RuntimeException();
            }
            A0F[6] = "ntVhLGQ5bthREmR";
            if (!zIsEmpty) {
                new AsyncTaskC0961Et(this.A04, super.A08).A05(this.A04.getHeight(), this.A04.getWidth()).A06(new C0969Fb(this)).A07(str3);
            }
        }
        if (str5 != null) {
            this.A0B.setPlayAccessibilityLabel(str4);
        }
        if (str5 != null) {
            this.A0B.setPauseAccessibilityLabel(str5);
        }
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0971Fd
    public int getMediaViewId() {
        return this.A07.getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A02 = true;
        A09();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A02 = false;
        A09();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        A09();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        A09();
    }
}
