package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07586h extends AbstractC0947Ef {
    public static byte[] A0B;
    public static String[] A0C = {"c", "LY5VuE3sw40uvda5OQZKW3PreLDG4CCi", "yaY62hLg0KEERGlLeoDmNcSPx1UKbNmJ", "WMYiLBtSpNLwztzNEHWBwM41h9X6LETc", "lJgdaiAQrorx7RR6v7Nk", "1EyOY2JXCtksXat6kEe1b6rdzOUJKqwg", "ezcXNiMPWsqFOxerBn6KS8GabMq", "kdyJCeyQxSdwIYyLBskZ6hZJRVJxcaw"};
    public float A00;
    public C2742ub A01;
    public C2797vU A02;
    public C1930hI A03;
    public boolean A04;
    public final Handler A05;
    public final View A06;
    public final RelativeLayout A07;
    public final RelativeLayout A08;
    public final AbstractC2521r2 A09;
    public final InterfaceC2528r9 A0A;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0B = new byte[]{127, 123, 119, 113, 115, 107, 124, 110, 120, 107, 125, 124, 125, 70, 111, 112, 125, 124, 118};
    }

    static {
        A06();
    }

    public C07586h(C2758ur c2758ur) {
        super(c2758ur, true);
        this.A05 = new Handler(Looper.getMainLooper());
        this.A04 = false;
        this.A0A = c2758ur.A0C();
        this.A09 = c2758ur.A0B();
        this.A08 = new RelativeLayout(c2758ur.A06());
        this.A07 = new RelativeLayout(c2758ur.A06());
        AbstractC2495qc.A0L(this.A07);
        AbstractC2495qc.A0L(this.A08);
        this.A06 = c2758ur.A02();
        A04();
        this.A08.addView(this.A07, new RelativeLayout.LayoutParams(-2, -2));
        addView(this.A08, new RelativeLayout.LayoutParams(-1, -1));
        String strA08 = getAdInfo().A0I().A08();
        if (strA08 != null) {
            AbstractC2737uW.A00(c2758ur.A06(), this.A08, strA08);
        }
        A03();
        ((AbstractC2754un) this).A08.A06().A0F().AM1(AbstractC2430pZ.A00(this.A00), getResources().getConfiguration().orientation, false, false, AbstractC1770ef.A0E(((AbstractC2754un) this).A08.A04()));
    }

    private void A02() {
        EnumC2344o7 enumC2344o7A00 = EnumC2344o7.A00(getAdDataBundle().A1a());
        if (enumC2344o7A00 == EnumC2344o7.A08) {
            if (this.A02 != null) {
                return;
            }
            AbstractC2495qc.A0e(getAdDetailsView(), getCtaButton());
            this.A02 = new C2797vU(((AbstractC2754un) this).A08.A06(), getAdDataBundle(), ((AbstractC2754un) this).A08.A08(), this.A05, this.A0A, this.A09);
            addView(this.A02.A0K(getCtaButton()), new RelativeLayout.LayoutParams(-1, -1));
            return;
        }
        EnumC2344o7 enumC2344o7 = EnumC2344o7.A05;
        if (A0C[6].length() == 8) {
            throw new RuntimeException();
        }
        A0C[4] = "YRtDzV4ZcHqRVqrZ3ByQ";
        if (enumC2344o7A00 == enumC2344o7) {
            if (this.A01 != null) {
                return;
            }
            AbstractC2495qc.A0e(getAdDetailsView(), getCtaButton());
            this.A01 = new C2742ub(((AbstractC2754un) this).A08.A06(), getAdDataBundle(), ((AbstractC2754un) this).A08.A08(), this.A05, this.A0A);
            addView(this.A01.A0D(getCtaButton()), new RelativeLayout.LayoutParams(-1, -1));
            return;
        }
        AbstractC2495qc.A0e(this.A09, getAdDetailsView(), getCtaButton());
        this.A03 = new C1930hI(((AbstractC2754un) this).A08.A06(), getAdDataBundle(), this.A0A, getCtaButton(), this.A05, ((AbstractC2754un) this).A08.A08());
        RelativeLayout.LayoutParams infoParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A03.A0W(), infoParams);
    }

    private void A03() {
        AbstractC2495qc.A0K(getAdDetailsView());
        addView(getAdDetailsView(), new RelativeLayout.LayoutParams(-1, -1));
        getAdDetailsView().setVisibility(0);
        A07(getResources().getConfiguration().orientation);
        if (getAdDetailsView() instanceof AbstractC0960Es) {
            ((AbstractC0960Es) getAdDetailsView()).A0u(getResources().getConfiguration().orientation);
        }
    }

    private void A04() {
        if (this.A06 == null) {
            return;
        }
        this.A07.addView(this.A06, new RelativeLayout.LayoutParams(-2, -2));
        AbstractC2495qc.A0L(this.A06);
        C2448pr c2448prA02 = ((AbstractC0947Ef) this).A08.A02(getAdDataBundle());
        ((AbstractC2754un) this).A08.A06().A0H().A00(c2448prA02.A01);
        if (c2448prA02.A00) {
            this.A06.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.uk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A1q(view);
                }
            });
        } else {
            if (!C2272mv.A1J(getAdContextWrapper())) {
                return;
            }
            AbstractC2690tl.A00(this.A06, C2272mv.A1K(getAdContextWrapper()), new ViewOnClickListenerC2752ul(this));
        }
    }

    private void A05() {
        super.A09.set(true);
        AbstractC2495qc.A0X(this);
        int i2 = 2;
        AbstractC2495qc.A0e(this.A07, getAdDetailsView());
        AbstractC2495qc.A0M(this.A09);
        A02();
        if (getAdInfo().A0L().A00() >= 0) {
            this.A04 = true;
            if (this.A09 != null) {
                AbstractC2521r2 abstractC2521r2 = this.A09;
                if (getAdDataBundle().A3N()) {
                    i2 = 8;
                }
                abstractC2521r2.setToolbarActionMode(i2);
                if (A0C[1].charAt(23) != 'r') {
                    throw new RuntimeException();
                }
                A0C[5] = "n8wm5IXYbLpzt1LS3L0lDS1mFaYnkNcJ";
                this.A09.setProgressImmediate(0.0f);
            }
            new C2439pi((int) getAdInfo().A0L().A00(), 20.0f, 20L, new Handler(Looper.getMainLooper()), new C0945Ed(this)).A07();
        }
    }

    private void A07(int i2) {
        A08(i2);
        A1o(i2, this.A08, this.A07);
    }

    private void A08(int i2) {
        if (this.A06 == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A06.getLayoutParams();
        layoutParams.removeRule(13);
        layoutParams.removeRule(10);
        layoutParams.removeRule(9);
        if (i2 == 1) {
            layoutParams.width = -1;
            layoutParams.height = -2;
            layoutParams.addRule(10);
        } else {
            layoutParams.width = -2;
            layoutParams.height = -1;
            if (AbstractC2430pZ.A05(this.A00)) {
                layoutParams.addRule(13);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.A07.getLayoutParams();
                layoutParams2.addRule(14);
                RelativeLayout relativeLayout = this.A07;
                if (A0C[3].charAt(7) == 'Q') {
                    throw new RuntimeException();
                }
                A0C[0] = "b3l6zVr9i";
                relativeLayout.setLayoutParams(layoutParams2);
            } else {
                layoutParams.addRule(9);
            }
        }
        this.A06.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A0A() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A0H() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0947Ef, com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1Q() {
        super.A1Q();
        this.A05.removeCallbacksAndMessages(null);
        getAdDetailsView().A0j();
        if (this.A02 != null) {
            this.A02.A0L();
        }
        if (this.A01 != null) {
            this.A01.A0E();
        }
        if (this.A03 != null) {
            this.A03.A0Y();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1W(int i2) {
        if (getAdDataBundle().A1c().equals(A01(5, 14, 27)) && (getAdDetailsView() instanceof AbstractC0960Es)) {
            ((AbstractC0960Es) getAdDetailsView()).A0s(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0947Ef, com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1X(C1804fE c1804fE, String str, double d, Bundle bundle) {
        super.A1X(c1804fE, str, d, bundle);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1b(boolean z) {
        super.A1b(z);
        getAdDetailsView().A0m(z);
        if (this.A02 != null) {
            this.A02.A0N(z);
        }
        if (this.A01 != null) {
            this.A01.A0G(z);
        }
        if (this.A03 != null) {
            this.A03.A0e(z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A1d() {
        return getAdInfo().A0W();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A1g() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A1i(boolean z) {
        if (getAdInfo().A0W() && !super.A09.get()) {
            A05();
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0947Ef
    public final AbstractC2693to A1k(C2758ur c2758ur, C1804fE c1804fE, String str) {
        float fA0M;
        String strA08 = c1804fE.A0I().A08();
        if (strA08 != null) {
            fA0M = new C2155kz(c2758ur.A06()).A0M(strA08);
        } else {
            fA0M = -1.0f;
        }
        this.A00 = fA0M;
        return new C2738uX(this.A00, str, c2758ur.A06(), getColors(), c2758ur.A05(), c2758ur.A0C(), getCtaButton(), AbstractC0947Ef.A0H, false, c2758ur.A07(), c2758ur.A0F(), c2758ur.A0A(), c2758ur.A0E(), c2758ur.A08(), false).A03();
    }

    public final /* synthetic */ void A1q(View view) {
        getCtaButton().A0E(A01(0, 5, 20));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public int getCloseButtonStyle() {
        if (this.A04) {
            if (getAdDataBundle().A3N()) {
                return 8;
            }
            return 2;
        }
        if (A1d()) {
            AtomicBoolean atomicBoolean = super.A09;
            if (A0C[5].charAt(24) == 'n') {
                throw new RuntimeException();
            }
            A0C[4] = "FHXgWFqMeBDfmBjqlqLD";
            if (!atomicBoolean.get()) {
                return 1;
            }
        }
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0947Ef, com.facebook.ads.redexgen.X.AbstractC2754un, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A02 != null && super.A09.get()) {
            this.A02.A0M(configuration.orientation);
            return;
        }
        if (this.A01 != null && super.A09.get()) {
            this.A01.A0F(configuration.orientation);
        } else if (this.A03 != null && super.A09.get()) {
            this.A03.A0a(configuration.orientation);
        } else {
            A07(configuration.orientation);
        }
    }
}
