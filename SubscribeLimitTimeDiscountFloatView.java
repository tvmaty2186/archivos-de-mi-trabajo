package com.newleaf.app.android.victor.view.floatview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountFloatInfo;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.manager.p;
import defpackage.ds5;
import defpackage.heb;
import defpackage.ip2;
import defpackage.ji1;
import defpackage.mq5;
import defpackage.ph6;
import defpackage.rz7;
import defpackage.sz9;
import defpackage.xxa;
import defpackage.z02;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0014R2\u0010\u001f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/SubscribeLimitTimeDiscountFloatView;", "Lcom/newleaf/app/android/victor/view/floatview/BaseFloatView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "getChildView", "()Landroid/view/View;", "", "getConfigId", "()Ljava/lang/String;", "", "getIsCanDrag", "()Z", "getTopAvoidHeight", "()I", "getAdsorbType", "Lkotlin/Function1;", "Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountInfo;", "", "D", "Lkotlin/jvm/functions/Function1;", "getViewClick", "()Lkotlin/jvm/functions/Function1;", "setViewClick", "(Lkotlin/jvm/functions/Function1;)V", "viewClick", "Lkotlin/Function0;", "E", "Lkotlin/jvm/functions/Function0;", "getCloseClick", "()Lkotlin/jvm/functions/Function0;", "setCloseClick", "(Lkotlin/jvm/functions/Function0;)V", "closeClick", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SubscribeLimitTimeDiscountFloatView extends BaseFloatView {
    public static final /* synthetic */ int F = 0;
    public heb A;
    public VipLimitTimeDiscountInfo B;
    public ds5 C;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Function1 viewClick;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Function0 closeClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeLimitTimeDiscountFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setMBottomAvoidHeight(e(61.0f));
    }

    public static void n(SubscribeLimitTimeDiscountFloatView subscribeLimitTimeDiscountFloatView, String str) {
        subscribeLimitTimeDiscountFloatView.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new SubscribeLimitTimeDiscountFloatView$reportEvent$1(subscribeLimitTimeDiscountFloatView, str, "", "", -1, null));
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
        int iE = e(45.0f) + context.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
        if (ji1.x()) {
            layoutParams.bottomMargin = iE;
            layoutParams.leftMargin = e(8.0f);
            layoutParams.gravity = 83;
        } else {
            layoutParams.bottomMargin = iE;
            layoutParams.rightMargin = e(8.0f);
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
        heb hebVar = (heb) z02.c(LayoutInflater.from(getContext()), R.layout.view_subscribe_limit_time_discount_float_layout, this, false);
        hebVar.t.setOnClickListener(new sz9(this, 5));
        setOnFloatClickListener(new ph6(this, 20));
        this.A = hebVar;
        View view = hebVar.d;
        return view == null ? new View(getContext()) : view;
    }

    @Nullable
    public final Function0<Unit> getCloseClick() {
        return this.closeClick;
    }

    @Nullable
    public final String getConfigId() {
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.B;
        if (vipLimitTimeDiscountInfo != null) {
            return vipLimitTimeDiscountInfo.getCfgId();
        }
        return null;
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

    @Nullable
    public final Function1<VipLimitTimeDiscountInfo, Unit> getViewClick() {
        return this.viewClick;
    }

    public final void m() {
        if (getParent() instanceof ViewGroup) {
            ViewParent parent = getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(this);
        }
        ds5 ds5Var = this.C;
        if (ds5Var != null) {
            p.a.x(ds5Var);
        }
    }

    public final void o(ds5 ds5Var, VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo) {
        ds5Var.getClass();
        this.C = ds5Var;
        this.B = vipLimitTimeDiscountInfo;
        if (vipLimitTimeDiscountInfo != null) {
            try {
                heb hebVar = this.A;
                if (hebVar != null) {
                    View view = hebVar.t;
                    AppCompatTextView appCompatTextView = hebVar.s;
                    p pVar = p.a;
                    appCompatTextView.setText(mq5.f(pVar.i()));
                    ds5 ds5Var2 = this.C;
                    if (ds5Var2 != null) {
                        pVar.b(appCompatTextView.hashCode(), ds5Var2, new rz7(hebVar, 28));
                    }
                    VipLimitTimeDiscountFloatInfo susConfig = vipLimitTimeDiscountInfo.getSusConfig();
                    if (susConfig == null || susConfig.getShowClose() != 1) {
                        view.getClass();
                        view.setVisibility(8);
                    } else {
                        view.getClass();
                        view.setVisibility(0);
                    }
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.c(null, null, null, new SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2(vipLimitTimeDiscountInfo, hebVar, null));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void setCloseClick(@Nullable Function0<Unit> function0) {
        this.closeClick = function0;
    }

    public final void setViewClick(@Nullable Function1<? super VipLimitTimeDiscountInfo, Unit> function1) {
        this.viewClick = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SubscribeLimitTimeDiscountFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ SubscribeLimitTimeDiscountFloatView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }
}
