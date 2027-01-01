package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2577rw implements View.OnClickListener {
    public final /* synthetic */ FI A00;

    public ViewOnClickListenerC2577rw(FI fi) {
        this.A00 = fi;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A07.AEx();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
