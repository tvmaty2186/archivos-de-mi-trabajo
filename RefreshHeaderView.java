package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.br8;
import defpackage.cr8;
import defpackage.fr8;
import defpackage.z69;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class RefreshHeaderView extends SimpleComponent implements br8 {
    public final Context d;
    public final LottieAnimationView e;

    public RefreshHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = context;
        this.e = new LottieAnimationView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(z69.a(120.0f), z69.a(60.0f));
        layoutParams.addRule(14);
        addView(this.e, layoutParams);
        this.e.setRepeatCount(-1);
        this.e.setAnimation("loading_v24.json");
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.ze7
    public final void b(SmartRefreshLayout smartRefreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        boolean z;
        LottieAnimationView lottieAnimationView;
        super.b(smartRefreshLayout, refreshState, refreshState2);
        boolean z2 = refreshState2.isOpening;
        if (z2 || (z = refreshState2.isDragging) || refreshState2.isFinishing || refreshState2.isReleaseToOpening || refreshState.isDragging) {
            j();
        } else {
            if ((z && z2) || (lottieAnimationView = this.e) == null) {
                return;
            }
            lottieAnimationView.h();
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.yq8
    public final int h(fr8 fr8Var, boolean z) {
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            lottieAnimationView.h();
        }
        return super.h(fr8Var, z);
    }

    public final void j() {
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView == null || lottieAnimationView.e.j()) {
            return;
        }
        lottieAnimationView.i();
    }

    @Override // android.view.View
    public final void onAnimationStart() {
        super.onAnimationStart();
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            lottieAnimationView.d();
        }
    }

    public void setStateChangeListener(cr8 cr8Var) {
    }
}
