package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.s8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2589s8 implements View.OnClickListener {
    public final /* synthetic */ C2591sA A00;

    public ViewOnClickListenerC2589s8(C2591sA c2591sA) {
        this.A00 = c2591sA;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A04.ABX();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
