package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2546rR implements View.OnClickListener {
    public final /* synthetic */ C07756y A00;

    public ViewOnClickListenerC2546rR(C07756y c07756y) {
        this.A00 = c07756y;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.onClick(v);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
