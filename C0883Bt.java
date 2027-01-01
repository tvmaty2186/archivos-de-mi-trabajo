package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0883Bt extends AbstractC2017ik<C0881Br> {
    public final int A00;
    public final C1027Hi A01;
    public final ViewOnClickListenerC0953El A02;
    public final List<String> A03;

    public C0883Bt(C1027Hi c1027Hi, List<String> screenshotUrls, int i2, ViewOnClickListenerC0953El viewOnClickListenerC0953El) {
        this.A03 = screenshotUrls;
        this.A00 = i2;
        this.A01 = c1027Hi;
        this.A02 = viewOnClickListenerC0953El;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C0881Br A0F(ViewGroup viewGroup, int i2) {
        C0882Bs c0882Bs = new C0882Bs(this.A01);
        if (C2272mv.A1C(this.A01)) {
            c0882Bs.setOnClickListener(new ViewOnClickListenerC1896gi(this));
        }
        return new C0881Br(c0882Bs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0M(C0881Br c0881Br, int i2) {
        String str = this.A03.get(i2);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int startSpacing = this.A00 * 4;
        if (i2 != 0) {
            startSpacing = this.A00;
        }
        marginLayoutParams.setMargins(startSpacing, 0, i2 >= A0B() + (-1) ? this.A00 * 4 : this.A00, 0);
        c0881Br.A0w().setLayoutParams(marginLayoutParams);
        c0881Br.A0w().A00(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    public final int A0B() {
        return this.A03.size();
    }
}
