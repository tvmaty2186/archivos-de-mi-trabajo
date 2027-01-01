package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2610sT implements View.OnClickListener {
    public final /* synthetic */ C1892ge A00;
    public final /* synthetic */ C2597sG A01;
    public final /* synthetic */ C2611sU A02;

    public ViewOnClickListenerC2610sT(C2611sU c2611sU, C2597sG c2597sG, C1892ge c1892ge) {
        this.A02 = c2611sU;
        this.A01 = c2597sG;
        this.A00 = c1892ge;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A01.A01();
            this.A02.A02.AG9(this.A00);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
