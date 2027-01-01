package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0882Bs extends C2731uQ {
    public final ImageView A00;
    public final C1027Hi A01;

    public C0882Bs(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A01 = c1027Hi;
        this.A00 = new ImageView(c1027Hi);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final void A00(String str) {
        AsyncTaskC0961Et downloadImageTask = new AsyncTaskC0961Et(this.A00, this.A01);
        downloadImageTask.A04();
        downloadImageTask.A07(str);
    }
}
