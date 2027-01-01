package com.newleaf.app.android.victor.hall.discover.newhall;

import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView;
import defpackage.xxa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/newleaf/app/android/victor/hall/discover/newhall/DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1", "Lcom/newleaf/app/android/victor/view/floatview/SubscribeLimitTimeDiscountFloatView;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 extends SubscribeLimitTimeDiscountFloatView {
    @Override // com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView, com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void f() {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        Context context = getContext();
        context.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = e(45.0f) + context.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
        layoutParams.setMarginEnd(e(8.0f));
        layoutParams.v = 0;
        layoutParams.l = 0;
        setLayoutParams(layoutParams);
    }
}
