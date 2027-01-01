package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07576g extends AbstractC0947Ef {
    public static byte[] A02;
    public static final int A03;
    public final View A00;
    public final boolean A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-24, -20, -32, -26, -28};
    }

    static {
        A01();
        A03 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public C07576g(C2758ur c2758ur, boolean z) {
        super(c2758ur, true);
        this.A01 = z;
        this.A00 = c2758ur.A02();
        if (this.A00 == null) {
            return;
        }
        A1l();
        if (this.A01) {
            addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        } else {
            FrameLayout frameLayout = new FrameLayout(c2758ur.A06());
            RelativeLayout.LayoutParams insideContainerParams = new RelativeLayout.LayoutParams(-1, -1);
            insideContainerParams.addRule(2, getAdDetailsView().getId());
            frameLayout.setLayoutParams(insideContainerParams);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            layoutParams.setMargins(AbstractC2754un.A09, 0, AbstractC2754un.A09, 0);
            frameLayout.addView(this.A00, layoutParams);
            addView(frameLayout);
        }
        C2448pr c2448prA02 = ((AbstractC0947Ef) this).A08.A02(getAdDataBundle());
        c2758ur.A06().A0H().A00(c2448prA02.A01);
        if (this.A00 != null) {
            if (c2448prA02.A00) {
                this.A00.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.us
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.A00.A1q(view);
                    }
                });
            } else if (C2272mv.A1J(getAdContextWrapper())) {
                AbstractC2690tl.A00(this.A00, C2272mv.A1K(getAdContextWrapper()), new ViewOnClickListenerC2760ut(this));
            }
        }
        getAdDetailsView().bringToFront();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A0A() {
        return this.A01 && super.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A0H() {
        return this.A01 && super.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0947Ef, com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1X(C1804fE c1804fE, String str, double d, Bundle bundle) {
        super.A1X(c1804fE, str, d, bundle);
        if (!this.A01 && d > 0.0d && this.A00 != null) {
            int mediaHeight = (int) (((double) (A03 - (AbstractC2754un.A09 * 2))) / d);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, mediaHeight);
            layoutParams.gravity = 17;
            int i2 = AbstractC2754un.A09;
            int mediaHeight2 = AbstractC2754un.A09;
            layoutParams.setMargins(i2, 0, mediaHeight2, 0);
            this.A00.setLayoutParams(layoutParams);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A1g() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0947Ef
    public final AbstractC2693to A1k(C2758ur c2758ur, C1804fE c1804fE, String str) {
        return new C0949Eh(c2758ur.A06(), getCtaButton(), AbstractC0947Ef.A0G, c1804fE.A0J().A00() == EnumC1809fJ.A05, getColors(), c1804fE.A0K().A07(), str, c2758ur.A07(), c2758ur.A0C(), c2758ur.A0F(), c2758ur.A0A(), c2758ur.A05());
    }

    public final /* synthetic */ void A1q(View view) {
        getCtaButton().A0E(A00(0, 5, 26));
    }
}
