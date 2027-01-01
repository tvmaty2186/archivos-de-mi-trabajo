package com.newleaf.app.android.victor.view.floatview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.goa;
import defpackage.gz6;
import defpackage.ip2;
import defpackage.ji1;
import defpackage.jx1;
import defpackage.u8b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0011R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/EarnRewardGuideFloatView;", "Lcom/newleaf/app/android/victor/view/floatview/BaseFloatView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "getChildView", "()Landroid/view/View;", "", "getIsCanDrag", "()Z", "getTopAvoidHeight", "()I", "getAdsorbType", "Lkotlin/Function0;", "", "B", "Lkotlin/jvm/functions/Function0;", "getJumpClick", "()Lkotlin/jvm/functions/Function0;", "setJumpClick", "(Lkotlin/jvm/functions/Function0;)V", "jumpClick", "C", "getCloseClick", "setCloseClick", "closeClick", "EarnRewardGuideFloatChildView", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EarnRewardGuideFloatView extends BaseFloatView {
    public static boolean D;
    public EarnRewardGuideFloatChildView A;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Function0 jumpClick;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Function0 closeClick;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/EarnRewardGuideFloatView$EarnRewardGuideFloatChildView;", "Landroid/widget/FrameLayout;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EarnRewardGuideFloatChildView extends FrameLayout {
        public static final /* synthetic */ int d = 0;
        public final View a;
        public final View b;
        public final View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EarnRewardGuideFloatChildView(Context context) {
            super(context);
            context.getClass();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_earn_reward_guide_float_layout, (ViewGroup) this, true);
            viewInflate.getClass();
            this.a = viewInflate;
            View viewFindViewById = viewInflate.findViewById(R.id.view_close);
            viewFindViewById.getClass();
            this.b = viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id.tv_earn_coins);
            viewFindViewById2.getClass();
            this.c = viewFindViewById2;
            u8b.r(goa.e(4.0f), viewFindViewById2);
        }

        public final void a(jx1 jx1Var) {
            goa.n(new jx1(jx1Var, 10), this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarnRewardGuideFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setMBottomAvoidHeight(e(61.0f));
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
    public final void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
        int iH = com.newleaf.app.android.victor.hall.discover.viewmodel.a.h();
        if (ji1.x()) {
            layoutParams.topMargin = iH;
            layoutParams.leftMargin = e(2.0f);
            layoutParams.gravity = 51;
        } else {
            layoutParams.topMargin = iH;
            layoutParams.rightMargin = e(2.0f);
            layoutParams.gravity = 53;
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
        Context context = getContext();
        context.getClass();
        EarnRewardGuideFloatChildView earnRewardGuideFloatChildView = new EarnRewardGuideFloatChildView(context);
        this.A = earnRewardGuideFloatChildView;
        return earnRewardGuideFloatChildView;
    }

    @Nullable
    public final Function0<Unit> getCloseClick() {
        return this.closeClick;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public boolean getIsCanDrag() {
        return true;
    }

    @Nullable
    public final Function0<Unit> getJumpClick() {
        return this.jumpClick;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getTopAvoidHeight() {
        com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
        return com.newleaf.app.android.victor.hall.discover.viewmodel.a.h();
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EarnRewardGuideFloatChildView earnRewardGuideFloatChildView = this.A;
        if (earnRewardGuideFloatChildView != null) {
            earnRewardGuideFloatChildView.a(new jx1(this, 9));
        }
        setOnFloatClickListener(new gz6(this, 20));
    }

    public final void setCloseClick(@Nullable Function0<Unit> function0) {
        this.closeClick = function0;
    }

    public final void setJumpClick(@Nullable Function0<Unit> function0) {
        this.jumpClick = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EarnRewardGuideFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ EarnRewardGuideFloatView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }
}
