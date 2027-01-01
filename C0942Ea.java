package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0942Ea extends AbstractC2754un implements InterfaceC2447pq {
    public static byte[] A05;
    public static final int A06;
    public final LA A00;
    public final C2449ps A01;
    public final InterfaceC2528r9 A02;
    public final C2781vE A03;
    public final C2398p0 A04;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 22);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{52, 48, 60, 58, 56};
    }

    static {
        A01();
        A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public C0942Ea(C2758ur c2758ur, boolean z) {
        int id;
        int iA01;
        super(c2758ur, z);
        this.A02 = c2758ur.A0C();
        this.A00 = c2758ur.A05();
        this.A03 = new C2781vE(c2758ur.A06(), c2758ur.A02());
        this.A03.A01(getTitleDescContainer(), z);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(AbstractC2754un.A09, AbstractC2754un.A09, AbstractC2754un.A09, AbstractC2754un.A09);
        getCtaButton().setLayoutParams(layoutParams);
        if (c2758ur.A0H()) {
            this.A04 = new C2398p0(c2758ur.A06());
            this.A04.setPageDetails(c2758ur.A05().A35());
            AbstractC2495qc.A0H(1007, this.A04);
            RelativeLayout.LayoutParams pageDetailsParams = new RelativeLayout.LayoutParams(-2, -2);
            pageDetailsParams.addRule(2, getCtaButton().getId());
            pageDetailsParams.setMargins(AbstractC2754un.A09, AbstractC2754un.A09 - (AbstractC2754un.A09 / 2), AbstractC2754un.A09, 0);
            this.A04.setLayoutParams(pageDetailsParams);
            id = this.A04.getId();
            iA01 = c2758ur.A01() - (AbstractC2754un.A09 / 2);
        } else {
            id = getCtaButton().getId();
            iA01 = c2758ur.A01();
            this.A04 = null;
        }
        FrameLayout insideContainerLayout = new FrameLayout(c2758ur.A06());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(10);
        layoutParams2.addRule(2, id);
        layoutParams2.setMargins(0, iA01, 0, 0);
        insideContainerLayout.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(AbstractC2754un.A09, 0, AbstractC2754un.A09, 0);
        insideContainerLayout.addView(this.A03, layoutParams3);
        addView(insideContainerLayout);
        if (this.A04 != null) {
            addView(this.A04);
        }
        addView(getCtaButton());
        getCtaButton().A0I(c2758ur.A05(), c2758ur.A0B());
        View viewA02 = c2758ur.A02();
        this.A01 = C2449ps.A00(c2758ur.A06(), this.A00, this);
        C2448pr c2448prA02 = this.A01.A02(this.A00);
        c2758ur.A06().A0H().A00(c2448prA02.A01);
        if (viewA02 != null && c2448prA02.A00) {
            viewA02.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.ux
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A1j(view);
                }
            });
        } else if (viewA02 != null && C2272mv.A1J(getAdContextWrapper())) {
            AbstractC2690tl.A00(viewA02, C2272mv.A1K(getAdContextWrapper()), new ViewOnClickListenerC2765uy(this));
        }
        if (C2272mv.A16(c2758ur.A06())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (c2758ur.A0B() != null) {
                c2758ur.A0B().setCTAClickListener(getCtaButton());
            }
        }
        if (this.A04 != null && C2272mv.A17(c2758ur.A06())) {
            this.A04.setOnClickListener(getCtaButton());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A0A() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A0H() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1Q() {
        super.A1Q();
        this.A01.A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1X(C1804fE c1804fE, String str, double d, Bundle bundle) {
        super.A1X(c1804fE, str, d, bundle);
        if (d > 0.0d) {
            int mediaHeight = (int) (((double) (A06 - (AbstractC2754un.A09 * 2))) / d);
            this.A03.A00(mediaHeight);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A1g() {
        return false;
    }

    public final /* synthetic */ void A1j(View view) {
        getCtaButton().A0E(A00(0, 5, 75));
    }
}
