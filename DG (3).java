package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class DG implements InterfaceC2686th {
    public final /* synthetic */ C07495y A00;

    public DG(C07495y c07495y) {
        this.A00 = c07495y;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2686th
    public final void AFA(C2685tg c2685tg) {
        if (this.A00.A05 != null && c2685tg.A00() != null) {
            this.A00.A05.setImageBitmap(c2685tg.A00());
            this.A00.A05.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.A00.A05.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }
}
