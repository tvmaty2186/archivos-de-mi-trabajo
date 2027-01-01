package com.newleaf.app.android.victor.view.bannertextview;

import android.widget.ViewFlipper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class SafeViewFlipper extends ViewFlipper {
    @Override // android.widget.ViewFlipper, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        try {
            stopFlipping();
            clearAnimation();
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException unused) {
            stopFlipping();
            clearAnimation();
        }
    }
}
