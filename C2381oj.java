package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2381oj extends FrameLayout {
    public static final int A08 = AbstractC2452pv.A0e;
    public C07736w A00;
    public C0873Bj A01;
    public C5Z A02;
    public C0855Ar A03;
    public C5B A04;
    public AnonymousClass51 A05;
    public final C1027Hi A06;
    public final C2301nO A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A04(InterfaceC2293nG interfaceC2293nG, String str, Map<String, String> map) {
        A02();
        this.A02 = new C5Z(this.A06, interfaceC2293nG, this.A00, str, null, map);
        if (C2272mv.A20(this.A06)) {
            this.A01 = new C0873Bj(this.A06, interfaceC2293nG, this.A00, str, false, this.A02, map);
        } else {
            this.A01 = null;
        }
    }

    public C2381oj(C1027Hi c1027Hi, C2301nO c2301nO) {
        super(c1027Hi);
        this.A07 = c2301nO;
        this.A06 = c1027Hi;
        setUpView(c1027Hi);
    }

    public final void A01() {
        A0j(true, 10);
    }

    public final void A02() {
        if (this.A01 != null) {
            this.A01.A07();
            this.A01 = null;
        }
        if (this.A02 != null) {
            this.A02.A0p();
            this.A02 = null;
        }
    }

    public final void A03(AbstractC2241mQ abstractC2241mQ) {
        getEventBus().A05(abstractC2241mQ);
    }

    public final void A05(EnumC1733e4 enumC1733e4) {
        A0f(enumC1733e4, 13);
    }

    public final boolean A06() {
        return A0q();
    }

    public C0868Be getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(C1027Hi c1027Hi) {
        A0Z();
        this.A04 = new C5B(c1027Hi);
        A0g(this.A04);
        this.A03 = new C0855Ar(c1027Hi, this.A07);
        A0g(new C5M(c1027Hi));
        A0g(this.A03);
        this.A05 = new AnonymousClass51(c1027Hi, true, this.A07);
        A0g(this.A05);
        A0g(new C0857At(this.A05, EnumC1723du.A03, true, true));
        if (!A0l()) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.setMargins(A08, A08, A08, A08);
        this.A03.setLayoutParams(layoutParams);
        addView(this.A03);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.6w] */
    private void setUpVideo(final C1027Hi c1027Hi) {
        this.A00 = new C0868Be(c1027Hi) { // from class: com.facebook.ads.redexgen.X.6w
            @Override // android.widget.RelativeLayout, android.view.View
            public final void onMeasure(int i2, int i3) {
                int newWidthSpec = View.MeasureSpec.getMode(i2);
                if (newWidthSpec == 1073741824) {
                    i3 = i2;
                } else {
                    int newWidthSpec2 = View.MeasureSpec.getMode(i3);
                    if (newWidthSpec2 == 1073741824) {
                        i2 = i3;
                    }
                }
                super.onMeasure(i2, i3);
            }
        };
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        AbstractC2495qc.A0L(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC2382ok(this));
    }

    private void setUpView(C1027Hi c1027Hi) {
        setUpVideo(c1027Hi);
        setUpPlugins(c1027Hi);
    }

    public void setVideoURI(String str) {
        setVideoURI(str);
    }

    public void setVolume(float f) {
        setVolume(f);
        this.A03.A09();
    }
}
