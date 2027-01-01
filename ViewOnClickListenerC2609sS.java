package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2609sS implements View.OnClickListener {
    public final /* synthetic */ C2611sU A00;

    public ViewOnClickListenerC2609sS(C2611sU c2611sU) {
        this.A00 = c2611sU;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A02.AAG();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
