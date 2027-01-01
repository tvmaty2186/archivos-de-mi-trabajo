package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.ar8;
import defpackage.fr8;
import defpackage.z69;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class RefreshFooterViewV2 extends SimpleComponent implements ar8 {
    public final Context d;
    public final LottieAnimationView e;

    public RefreshFooterViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = context;
        this.e = new LottieAnimationView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(z69.a(24.0f), z69.a(24.0f));
        layoutParams.addRule(14);
        layoutParams.topMargin = z69.a(16.0f);
        layoutParams.bottomMargin = z69.a(20.0f);
        this.e.setVisibility(8);
        this.e.setRepeatCount(-1);
        this.e.setAnimation("novel_loading_night.json");
        addView(this.e, layoutParams);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.yq8
    public final void g(fr8 fr8Var, int i2, int i3) {
        super.g(fr8Var, i2, i3);
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView == null || lottieAnimationView.e.j()) {
            return;
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.i();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.yq8
    public final int h(fr8 fr8Var, boolean z) {
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.d();
        }
        return super.h(fr8Var, z);
    }

    @Override // android.view.View
    public final void onAnimationStart() {
        super.onAnimationStart();
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView == null || lottieAnimationView.e.j()) {
            return;
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
            this.e.d();
        }
    }
}
