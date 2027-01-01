package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.br8;
import defpackage.fr8;
import defpackage.vf4;
import defpackage.z69;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class HallRefreshHeaderView extends SimpleComponent implements br8 {
    public final Context d;
    public final LottieAnimationView e;

    public HallRefreshHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int iA = z69.a(70.0f);
        this.d = context;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(81);
        this.e = new LottieAnimationView(context);
        linearLayout.addView(this.e, new LinearLayout.LayoutParams(z69.a(60.0f), z69.a(30.0f)));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, iA);
        layoutParams.addRule(14);
        this.e.setRepeatCount(-1);
        this.e.setAnimation("loading_v24.json");
        addView(linearLayout, layoutParams);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.ze7
    public final void b(SmartRefreshLayout smartRefreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        super.b(smartRefreshLayout, refreshState, refreshState2);
        RefreshState refreshState3 = RefreshState.ReleaseToRefresh;
        LottieAnimationView lottieAnimationView = this.e;
        if (refreshState2 == refreshState3) {
            if (lottieAnimationView == null || lottieAnimationView.e.j()) {
                return;
            }
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.i();
            return;
        }
        if ((refreshState2 == RefreshState.RefreshFinish || refreshState2 == RefreshState.None || refreshState2 == RefreshState.PullDownCanceled || refreshState2 == RefreshState.PullDownToRefresh) && lottieAnimationView != null) {
            lottieAnimationView.h();
            lottieAnimationView.setVisibility(8);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.yq8
    public final int h(fr8 fr8Var, boolean z) {
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            lottieAnimationView.h();
            lottieAnimationView.setVisibility(8);
        }
        return super.h(fr8Var, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            lottieAnimationView.d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setStateChangeListener(vf4 vf4Var) {
    }
}
