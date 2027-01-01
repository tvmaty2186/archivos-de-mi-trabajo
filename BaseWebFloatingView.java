package com.newleaf.app.android.victor.hall.discover.floating;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.floatview.BaseFloatView;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import defpackage.gz6;
import defpackage.hb;
import defpackage.ji1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH&¢\u0006\u0004\b\u0012\u0010\fJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/floating/BaseWebFloatingView;", "Lcom/newleaf/app/android/victor/view/floatview/BaseFloatView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "getChildView", "()Landroid/view/View;", "", "getIsCanDrag", "()Z", "getAdsorbType", "()I", "getContentView", "Lcom/newleaf/app/android/victor/webReward/EarnRewardWebView;", "getWebView", "()Lcom/newleaf/app/android/victor/webReward/EarnRewardWebView;", "Lkotlin/Function1;", "", "getParams", "()Lkotlin/jvm/functions/Function1;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseWebFloatingView extends BaseFloatView {
    public static final /* synthetic */ int A = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseWebFloatingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float c() {
        return 2.0f;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float d() {
        return 2.0f;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        Context context = getContext();
        context.getClass();
        int iE = e(42.0f) + context.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
        if (ji1.x()) {
            layoutParams.bottomMargin = iE;
            layoutParams.leftMargin = e(2.0f);
            layoutParams.gravity = 83;
        } else {
            layoutParams.bottomMargin = iE;
            layoutParams.rightMargin = e(2.0f);
            layoutParams.gravity = 85;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getAdsorbType() {
        return 1002;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    @NotNull
    public View getChildView() {
        View contentView = getContentView();
        EarnRewardWebView c = getD();
        if (c != null) {
            c.setBackgroundColor(0);
            c.setDisableTouchEvent(true);
            c.setOnReceiveJsMsg(new hb(4, c, this));
        }
        return contentView;
    }

    @NotNull
    public abstract View getContentView();

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public boolean getIsCanDrag() {
        return true;
    }

    @NotNull
    public abstract Function1<String, String> getParams();

    @Nullable
    /* JADX INFO: renamed from: getWebView */
    public abstract EarnRewardWebView getD();

    public abstract Function1 m();

    public abstract void n(View view);

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setOnFloatClickListener(new gz6(this, 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseWebFloatingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }
}
