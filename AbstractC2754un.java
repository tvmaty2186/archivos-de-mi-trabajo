package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.RelativeLayout;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2754un extends RelativeLayout {
    public static final int A09 = AbstractC2452pv.A0e;
    public static final int A0A = (int) (AbstractC2454px.A02 * 28.0f);
    public static final int A0B = (int) (AbstractC2454px.A02 * 32.0f);
    public C1813fN A00;
    public InterfaceC2753um A01;
    public boolean A02;
    public C2635ss A03;
    public final C1027Hi A04;
    public final InterfaceC2293nG A05;
    public final ViewOnClickListenerC0953El A06;
    public final C2736uV A07;
    public final C2758ur A08;

    public abstract boolean A1g();

    public AbstractC2754un(C2758ur c2758ur, boolean z) {
        C1813fN c1813fNA00;
        super(c2758ur.A06());
        this.A08 = c2758ur;
        this.A04 = c2758ur.A06();
        this.A05 = c2758ur.A07();
        if (c2758ur.A00() == 1) {
            c1813fNA00 = c2758ur.A05().A31().A01();
        } else {
            c1813fNA00 = c2758ur.A05().A31().A00();
        }
        this.A00 = c1813fNA00;
        this.A02 = z;
        this.A06 = new ViewOnClickListenerC0953El(c2758ur.A06(), c2758ur.A05(), this.A00, c2758ur.A07(), c2758ur.A0C(), c2758ur.A0F(), c2758ur.A0A(), c2758ur.A09());
        this.A06.setRoundedCornersEnabled(A03());
        this.A06.setViewShowsOverMedia(A0H());
        this.A06.setV2Design(A05());
        AbstractC2495qc.A0H(1001, this.A06);
        this.A07 = new C2736uV(this.A04, this.A00, this.A02, A04(), A0A());
        AbstractC2495qc.A0L(this.A07);
    }

    public final C2635ss A00(C1027Hi c1027Hi, LA la, C2301nO c2301nO, EnumC2638sv enumC2638sv, InterfaceC2528r9 interfaceC2528r9) {
        this.A03 = AbstractC2640sx.A01(c1027Hi, true, la, c2301nO, interfaceC2528r9, enumC2638sv, AbstractC2637su.A00(la));
        AbstractC2495qc.A0L(this.A03);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (la.A3S()) {
            layoutParams.setMargins(AbstractC2452pv.A0e, AbstractC2452pv.A0u, 0, 0);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else {
            layoutParams.setMargins(AbstractC2452pv.A0e, 0, 0, AbstractC2452pv.A0e);
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
        this.A03.setLayoutParams(layoutParams);
        return this.A03;
    }

    public final C2639sw A01(C1027Hi c1027Hi, EnumC2638sv enumC2638sv) {
        C2639sw c2639swA02 = AbstractC2640sx.A02(c1027Hi, enumC2638sv, this.A08.A05());
        AbstractC2495qc.A0L(c2639swA02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(AbstractC2452pv.A0e, 0, 0, AbstractC2452pv.A0e);
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        c2639swA02.setLayoutParams(layoutParams);
        return c2639swA02;
    }

    public final void A02(InterfaceC2712u7 interfaceC2712u7) {
        getCtaButton().A0H(interfaceC2712u7);
    }

    public boolean A03() {
        return true;
    }

    public boolean A04() {
        return true;
    }

    public final boolean A05() {
        if (this.A08.A05().A32().A0I().A07() == null) {
            return this.A08.A05().A2o() || this.A08.A05().A2q();
        }
        return this.A08.A05().A2Z();
    }

    public boolean A0A() {
        return true;
    }

    public boolean A0H() {
        return true;
    }

    public EnumC1767ec A1P(String str) {
        return getCtaButton().A0E(str);
    }

    public void A1Q() {
        if (this.A03 != null) {
            this.A03.A0O();
        }
    }

    public void A1R() {
    }

    public void A1S() {
    }

    public void A1T() {
    }

    public void A1U() {
    }

    public void A1V() {
    }

    public void A1W(int i2) {
    }

    public void A1X(C1804fE c1804fE, String str, double d, Bundle bundle) {
        this.A07.A04(c1804fE.A0J().A0G(), c1804fE.A0J().A04(), null, false, !A1g() && d > 0.0d && d < 1.0d);
        this.A06.setCta(c1804fE.A0K(), str, new HashMap());
    }

    public void A1Y(C5Y c5y) {
    }

    public void A1Z(BD bd) {
    }

    public void A1a(C5V c5v, int i2) {
    }

    public void A1b(boolean z) {
        if (!z && this.A03 != null) {
            this.A03.A0P();
        }
    }

    public void A1c(boolean z) {
    }

    public boolean A1d() {
        return false;
    }

    public boolean A1e() {
        return true;
    }

    public boolean A1f() {
        return false;
    }

    public boolean A1h(int i2, int i3, Intent intent) {
        return false;
    }

    public boolean A1i(boolean z) {
        return false;
    }

    public C1027Hi getAdContextWrapper() {
        return this.A04;
    }

    public InterfaceC2293nG getAdEventManager() {
        return this.A05;
    }

    public int getCloseButtonStyle() {
        return 0;
    }

    public C1813fN getColors() {
        return this.A00;
    }

    public ViewOnClickListenerC0953El getCtaButton() {
        return this.A06;
    }

    public InterfaceC2753um getNtdHideCallback() {
        return this.A01;
    }

    public C2736uV getTitleDescContainer() {
        return this.A07;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C1813fN c1813fNA00;
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 1) {
            c1813fNA00 = this.A08.A05().A31().A01();
        } else {
            c1813fNA00 = this.A08.A05().A31().A00();
        }
        this.A00 = c1813fNA00;
        this.A06.setViewShowsOverMedia(A0H());
        this.A06.setUpButtonColors(this.A00);
        this.A07.A03(this.A00, this.A02);
    }

    public void setAccidentalClickCappingListener(InterfaceC1768ed interfaceC1768ed) {
        getCtaButton().getCtaActionHelper().A09(interfaceC1768ed);
    }

    public void setChainedWatchAndBrowseSkippableStatus(boolean z) {
    }

    public void setNtdHideCallback(InterfaceC2753um interfaceC2753um) {
        this.A01 = interfaceC2753um;
    }
}
