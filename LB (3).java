package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class LB extends AbstractC2017ik<C0984Fr> {
    public static final int A05 = (int) (AbstractC2454px.A02 * 4.0f);
    public InterfaceC1799f9 A00;
    public final List<GT> A01;
    public final int A02;
    public final C1027Hi A03;
    public final AbstractC1609c3 A04 = new LF(this);

    public LB(C3U c3u, List<GT> list, C1027Hi c1027Hi) {
        this.A03 = c1027Hi;
        this.A02 = c3u.getChildSpacing();
        this.A01 = list;
    }

    private ViewGroup.MarginLayoutParams A01(int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int i3 = this.A02;
        if (i2 == 0) {
            i3 *= 2;
        }
        marginLayoutParams.setMargins(i3, 0, i2 >= this.A01.size() + (-1) ? this.A02 * 2 : this.A02, 0);
        return marginLayoutParams;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    public final int A0B() {
        return this.A01.size();
    }

    public final void A0Q(ImageView imageView, int i2) {
        GT gt = this.A01.get(i2);
        C2321ni adCoverImage = gt.getAdCoverImage();
        if (adCoverImage != null) {
            AsyncTaskC0961Et asyncTaskC0961EtA04 = new AsyncTaskC0961Et(imageView, this.A03).A04();
            asyncTaskC0961EtA04.A06(new LD(this, i2, gt));
            asyncTaskC0961EtA04.A07(adCoverImage.getUrl());
        }
    }

    public final void A0R(InterfaceC1799f9 interfaceC1799f9) {
        this.A00 = interfaceC1799f9;
    }

    public void A0S(C0984Fr c0984Fr, int i2) {
        c0984Fr.A0w().setLayoutParams(A01(i2));
    }
}
