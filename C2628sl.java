package com.facebook.ads.redexgen.X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2628sl extends ViewOutlineProvider {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C2635ss A01;

    public C2628sl(C2635ss c2635ss, float f) {
        this.A01 = c2635ss;
        this.A00 = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(AbstractC2452pv.A00, AbstractC2452pv.A00, view.getWidth(), view.getHeight(), this.A00);
    }
}
