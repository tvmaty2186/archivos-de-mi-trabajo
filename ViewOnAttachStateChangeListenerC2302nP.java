package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnAttachStateChangeListenerC2302nP implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC2300nN A00;
    public final /* synthetic */ C2301nO A01;

    public ViewOnAttachStateChangeListenerC2302nP(C2301nO c2301nO, EnumC2300nN enumC2300nN) {
        this.A01 = c2301nO;
        this.A00 = enumC2300nN;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
