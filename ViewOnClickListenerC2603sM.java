package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2603sM implements View.OnClickListener {
    public final /* synthetic */ C2597sG A00;
    public final /* synthetic */ FD A01;

    public ViewOnClickListenerC2603sM(FD fd, C2597sG c2597sG) {
        this.A01 = fd;
        this.A00 = c2597sG;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0D.AFv(EnumC1890gc.A03);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
