package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0878Bo extends C2731uQ {
    public final ImageView A00;
    public final C1027Hi A01;

    public C0878Bo(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A01 = c1027Hi;
        setRadius(30);
        this.A00 = new ImageView(c1027Hi);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final /* synthetic */ void A00(C2685tg c2685tg) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = -2;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.updateViewLayout(this, layoutParams);
        }
    }

    public void setUrl(String str) {
        AsyncTaskC0961Et asyncTaskC0961Et = new AsyncTaskC0961Et(this.A00, this.A01);
        asyncTaskC0961Et.A04();
        asyncTaskC0961Et.A07(str);
        asyncTaskC0961Et.A06(new InterfaceC2686th() { // from class: com.facebook.ads.redexgen.X.Bp
            @Override // com.facebook.ads.redexgen.X.InterfaceC2686th
            public final void AFA(C2685tg c2685tg) {
                this.A00.A00(c2685tg);
            }
        });
    }
}
