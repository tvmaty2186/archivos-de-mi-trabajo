package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2690tl {
    public static void A00(View view, boolean z, View.OnClickListener onClickListener) {
        if (!z) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z) {
                return;
            }
            ViewOnClickListenerC2689tk viewOnClickListenerC2689tk = new ViewOnClickListenerC2689tk(onClickListener);
            view.setOnClickListener(viewOnClickListenerC2689tk);
            view.setOnTouchListener(new ViewOnTouchListenerC2688tj(viewOnClickListenerC2689tk));
        }
    }
}
