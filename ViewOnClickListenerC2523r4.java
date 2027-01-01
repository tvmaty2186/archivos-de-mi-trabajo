package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2523r4 implements View.OnClickListener {
    public final /* synthetic */ C0991Fy A00;

    public ViewOnClickListenerC2523r4(C0991Fy c0991Fy) {
        this.A00 = c0991Fy;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A0G();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
