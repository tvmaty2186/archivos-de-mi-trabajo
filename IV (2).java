package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class IV implements InterfaceC2528r9 {
    public final WeakReference<C2067jY> A00;

    public IV(C2067jY c2067jY) {
        this.A00 = new WeakReference<>(c2067jY);
    }

    private void A00(C2067jY c2067jY) {
        C1977i4 c1977i4A07 = c2067jY.A07();
        if (c1977i4A07 != null && c2067jY.A04() != null) {
            c2067jY.A04().bringChildToFront(c1977i4A07);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2528r9
    public void A4U(View view, int i2, RelativeLayout.LayoutParams layoutParams) {
        C2067jY c2067jY = this.A00.get();
        if (c2067jY != null && c2067jY.A04() != null) {
            c2067jY.A04().addView(view, i2, layoutParams);
            A00(c2067jY);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2528r9
    public void A4V(View view, RelativeLayout.LayoutParams layoutParams) {
        C2067jY c2067jY = this.A00.get();
        if (c2067jY != null && c2067jY.A04() != null) {
            c2067jY.A04().addView(view, layoutParams);
            A00(c2067jY);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2528r9
    public void A5C(String str) {
        if (this.A00.get() != null) {
            this.A00.get().A0C(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2528r9
    public void A5D(String str, C2239mO c2239mO) {
        if (this.A00.get() != null) {
            this.A00.get().A0E(str, c2239mO);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2528r9
    public void ABW(String str, C1825fZ c1825fZ) {
        if (this.A00.get() != null) {
            this.A00.get().A0D(str, c1825fZ);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2528r9
    public void AEH(int i2) {
        C2067jY activityApi = this.A00.get();
        if (activityApi != null) {
            activityApi.finish(i2);
        }
    }
}
