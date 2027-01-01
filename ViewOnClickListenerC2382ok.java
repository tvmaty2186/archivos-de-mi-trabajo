package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2382ok implements View.OnClickListener {
    public final /* synthetic */ C2381oj A00;

    public ViewOnClickListenerC2382ok(C2381oj c2381oj) {
        this.A00 = c2381oj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A05.performClick();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
