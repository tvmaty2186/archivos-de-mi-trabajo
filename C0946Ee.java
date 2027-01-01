package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0946Ee extends AbstractC2754un implements InterfaceC2447pq {
    public static byte[] A03;
    public final LA A00;
    public final C2449ps A01;
    public final InterfaceC2528r9 A02;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-22, -18, -30, -24, -26};
    }

    public C0946Ee(C2758ur c2758ur, boolean z) {
        FrameLayout.LayoutParams layoutParams;
        super(c2758ur, true);
        this.A02 = c2758ur.A0C();
        this.A00 = c2758ur.A05();
        RelativeLayout relativeLayout = new RelativeLayout(c2758ur.A06());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        AbstractC2495qc.A0V(relativeLayout, getAdContextWrapper());
        LinearLayout linearLayout = new LinearLayout(c2758ur.A06());
        linearLayout.setOrientation(!z ? 1 : 0);
        linearLayout.setGravity(80);
        AbstractC2495qc.A0L(linearLayout);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(AbstractC2754un.A09, 0, AbstractC2754un.A09, AbstractC2754un.A09);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(z ? -2 : -1, -2);
        layoutParams4.setMargins(z ? AbstractC2754un.A09 : 0, z ? 0 : AbstractC2754un.A09, 0, 0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(z ? 0 : -1, -2);
        layoutParams5.setMargins(0, 0, 0, 0);
        layoutParams5.weight = 1.0f;
        linearLayout.addView(getTitleDescContainer(), layoutParams5);
        this.A01 = C2449ps.A00(c2758ur.A06(), this.A00, this);
        C2448pr c2448prA02 = this.A01.A02(this.A00);
        c2758ur.A06().A0H().A00(c2448prA02.A01);
        if (c2758ur.A0H() && !z) {
            C2398p0 c2398p0 = new C2398p0(c2758ur.A06());
            c2398p0.setPageDetails(c2758ur.A05().A35());
            int iA05 = this.A08.A05().A31().A00().A05(true);
            c2398p0.A02(iA05, iA05);
            AbstractC2495qc.A0H(1007, c2398p0);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams6.setMargins(0, AbstractC2754un.A09, 0, 0);
            linearLayout.addView(c2398p0, layoutParams6);
            if (C2272mv.A17(c2758ur.A06())) {
                c2398p0.setOnClickListener(getCtaButton());
            }
        }
        linearLayout.addView(getCtaButton(), layoutParams4);
        relativeLayout.addView(linearLayout, layoutParams3);
        getCtaButton().A0I(c2758ur.A05(), c2758ur.A0B());
        View viewA02 = c2758ur.A02();
        if (viewA02 != null && (c2448prA02.A00 || C2272mv.A1J(getAdContextWrapper()))) {
            if (z) {
                layoutParams = new FrameLayout.LayoutParams(-2, -1);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-1, -2);
            }
            layoutParams.gravity = 17;
            FrameLayout frameLayout = new FrameLayout(c2758ur.A06());
            frameLayout.addView(viewA02, layoutParams);
            addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
            if (c2448prA02.A00) {
                viewA02.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.ui
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.A00.A1j(view);
                    }
                });
            } else {
                AbstractC2690tl.A00(viewA02, C2272mv.A1K(getAdContextWrapper()), new ViewOnClickListenerC2750uj(this));
            }
        } else if (viewA02 != null) {
            addView(viewA02, new RelativeLayout.LayoutParams(-1, -1));
        }
        addView(relativeLayout, layoutParams2);
        if (C2272mv.A16(c2758ur.A06())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (c2758ur.A0B() != null) {
                c2758ur.A0B().setCTAClickListener(getCtaButton());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1Q() {
        super.A1Q();
        this.A01.A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1X(C1804fE c1804fE, String str, double d, Bundle bundle) {
        super.A1X(c1804fE, str, d, bundle);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A1g() {
        return true;
    }

    public final /* synthetic */ void A1j(View view) {
        getCtaButton().A0E(A00(0, 5, 88));
    }
}
