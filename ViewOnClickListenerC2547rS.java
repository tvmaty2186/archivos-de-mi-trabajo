package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2547rS implements View.OnClickListener {
    public final /* synthetic */ C2550rV A00;

    public ViewOnClickListenerC2547rS(C2550rV c2550rV) {
        this.A00 = c2550rV;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A0D();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
