package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2726uL implements View.OnClickListener {
    public final /* synthetic */ C2728uN A00;

    public ViewOnClickListenerC2726uL(C2728uN c2728uN) {
        this.A00 = c2728uN;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A05();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
