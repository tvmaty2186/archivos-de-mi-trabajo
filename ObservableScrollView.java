package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.core.widget.NestedScrollView;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import defpackage.fc7;
import defpackage.m6;
import defpackage.z69;
import defpackage.zc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ObservableScrollView extends NestedScrollView {
    public fc7 F;

    public ObservableScrollView(Context context) {
        super(context);
        this.F = null;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final int d(Rect rect) {
        return 0;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        fc7 fc7Var = this.F;
        if (fc7Var != null) {
            AppChannelActivity appChannelActivity = (AppChannelActivity) ((zc) fc7Var).b;
            int i6 = AppChannelActivity.L;
            float f = -(i3 + 0.5f);
            ((m6) appChannelActivity.C()).g0.setTranslationY(f);
            ((m6) appChannelActivity.C()).f0.setTranslationY(f);
            ((m6) appChannelActivity.C()).q.setTranslationY((-i3) / 2.0f);
            if (i3 < z69.a(260.0f)) {
                ((m6) appChannelActivity.C()).h0.setAlpha(0.0f);
                ((m6) appChannelActivity.C()).H.setAlpha(0.0f);
                return;
            }
            float fA = (i3 - z69.a(260.0f)) / z69.a(100.0f);
            if (fA > 1.0f) {
                fA = 1.0f;
            }
            ((m6) appChannelActivity.C()).h0.setAlpha(fA);
            ((m6) appChannelActivity.C()).H.setAlpha(fA);
        }
    }

    public void setScrollViewListener(fc7 fc7Var) {
        this.F = fc7Var;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.F = null;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = null;
    }
}
