package com.newleaf.app.android.victor.hall.discover;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.floatview.BaseFloatView;
import defpackage.ip2;
import defpackage.jr1;
import defpackage.opb;
import defpackage.xxa;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/ContinuousWatchFloatView2;", "Lcom/newleaf/app/android/victor/view/floatview/BaseFloatView;", "Landroid/view/View;", "getChildView", "()Landroid/view/View;", "", "getIsCanDrag", "()Z", "", "getAdsorbType", "()I", "getTopAvoidHeight", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContinuousWatchFloatView2 extends BaseFloatView {
    public final ContinuousWatchView2 A;
    public final jr1 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuousWatchFloatView2(Context context, ContinuousWatchView2 continuousWatchView2, jr1 jr1Var) {
        super(context, null);
        context.getClass();
        this.A = continuousWatchView2;
        this.B = jr1Var;
        super.h();
        setOnFloatClickListener(new opb(this, 15));
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float c() {
        return 0.0f;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float d() {
        return 0.0f;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        Context context = getContext();
        context.getClass();
        layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
        layoutParams.gravity = 8388691;
        setLayoutParams(layoutParams);
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getAdsorbType() {
        return 1002;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    @NotNull
    public View getChildView() {
        ContinuousWatchView2 continuousWatchView2 = this.A;
        ViewParent parent = continuousWatchView2.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(continuousWatchView2);
        }
        return continuousWatchView2;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public boolean getIsCanDrag() {
        return true;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getTopAvoidHeight() {
        com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
        return ip2.c;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void h() {
    }
}
