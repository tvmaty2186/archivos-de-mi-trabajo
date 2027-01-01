package com.newleaf.app.android.victor.view.floatview;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.fo4;
import defpackage.goa;
import defpackage.n8a;
import defpackage.s2b;
import defpackage.si5;
import defpackage.z69;
import defpackage.zy5;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0014B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/Test3WatchTaskFloatView;", "Lcom/newleaf/app/android/victor/view/floatview/BaseFloatView;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "getChildView", "()Landroid/view/View;", "", "getIsCanDrag", "()Z", "getAdsorbType", "()I", "getTopAvoidHeight", "Ln8a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setRetractDragListener", "(Ln8a;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Test3WatchTaskFloatView extends BaseFloatView {
    public boolean A;
    public Test3WatchTaskFloatChildView B;
    public n8a C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Test3WatchTaskFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setMBottomAvoidHeight(e(325.0f));
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float c() {
        return 0.0f;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float d() {
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = this.B;
        return test3WatchTaskFloatChildView != null ? test3WatchTaskFloatChildView.g() : true ? 13.0f : -2.0f;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void g() {
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = this.B;
        if (test3WatchTaskFloatChildView != null) {
            test3WatchTaskFloatChildView.j();
        }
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
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = new Test3WatchTaskFloatChildView(context, null, 0);
        test3WatchTaskFloatChildView.setVisibility(8);
        this.B = test3WatchTaskFloatChildView;
        test3WatchTaskFloatChildView.setCallback(new fo4(this));
        return test3WatchTaskFloatChildView;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public boolean getIsCanDrag() {
        return true;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getTopAvoidHeight() {
        return goa.e(44.0f) + z69.b;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void i(int i2, boolean z) {
        PointF pendantCenterOnScreen;
        n8a n8aVar;
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = this.B;
        if (test3WatchTaskFloatChildView != null) {
            test3WatchTaskFloatChildView.l(i2);
        }
        if (i2 == 1) {
            n8a n8aVar2 = this.C;
            if (n8aVar2 != null) {
                Test3WatchTaskFloatChildView test3WatchTaskFloatChildView2 = this.B;
                pendantCenterOnScreen = test3WatchTaskFloatChildView2 != null ? test3WatchTaskFloatChildView2.getPendantCenterOnScreen() : null;
                WatchTaskFloatContainer watchTaskFloatContainer = ((d) n8aVar2).a;
                RectF rectF = watchTaskFloatContainer.x;
                boolean z2 = z && watchTaskFloatContainer.y == WatchTaskFloatContainer.RetractGuideState.HIT && pendantCenterOnScreen != null && watchTaskFloatContainer.u.f(rectF) && rectF.contains(pendantCenterOnScreen.x, pendantCenterOnScreen.y);
                watchTaskFloatContainer.u(WatchTaskFloatContainer.RetractGuideState.HIDDEN);
                if (z2) {
                    try {
                        Calendar calendar = Calendar.getInstance();
                        calendar.getClass();
                        int i3 = calendar.get(5) + ((calendar.get(2) + 1) * 100) + (calendar.get(1) * 10000);
                        Lazy lazy = s2b.a;
                        s2b.k().h(i3, "watch_task_float_retracted_local_date");
                        zy5.a.f("WatchTaskFloatCollapse", "watch task pendant retracted, localDate=" + i3);
                    } catch (Exception e) {
                        zy5.a.e("WatchTaskFloatCollapse", "save watch task pendant collapse state failed: " + e.getMessage());
                    }
                    watchTaskFloatContainer.t.setVisibility(8);
                    watchTaskFloatContainer.t();
                    return;
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3 && (n8aVar = this.C) != null) {
                ((d) n8aVar).a.u(WatchTaskFloatContainer.RetractGuideState.HIDDEN);
                return;
            }
            return;
        }
        if (z) {
            Test3WatchTaskFloatChildView test3WatchTaskFloatChildView3 = this.B;
            pendantCenterOnScreen = test3WatchTaskFloatChildView3 != null ? test3WatchTaskFloatChildView3.getPendantCenterOnScreen() : null;
            n8a n8aVar3 = this.C;
            if (pendantCenterOnScreen == null) {
                if (n8aVar3 != null) {
                    ((d) n8aVar3).a.u(WatchTaskFloatContainer.RetractGuideState.HIDDEN);
                    return;
                }
                return;
            }
            if (n8aVar3 != null) {
                WatchTaskFloatContainer watchTaskFloatContainer2 = ((d) n8aVar3).a;
                RectF rectF2 = watchTaskFloatContainer2.x;
                int[] iArr = watchTaskFloatContainer2.w;
                if (watchTaskFloatContainer2.t.getVisibility() != 0 || !watchTaskFloatContainer2.isShown() || watchTaskFloatContainer2.getHeight() <= 0) {
                    watchTaskFloatContainer2.u(WatchTaskFloatContainer.RetractGuideState.HIDDEN);
                    return;
                }
                watchTaskFloatContainer2.getLocationOnScreen(iArr);
                if (pendantCenterOnScreen.y - iArr[1] < watchTaskFloatContainer2.getHeight() * 0.6666667f) {
                    watchTaskFloatContainer2.u(WatchTaskFloatContainer.RetractGuideState.HIDDEN);
                    return;
                }
                if (watchTaskFloatContainer2.y == WatchTaskFloatContainer.RetractGuideState.HIDDEN) {
                    watchTaskFloatContainer2.u(WatchTaskFloatContainer.RetractGuideState.NORMAL);
                }
                watchTaskFloatContainer2.u((watchTaskFloatContainer2.u.f(rectF2) && rectF2.contains(pendantCenterOnScreen.x, pendantCenterOnScreen.y)) ? WatchTaskFloatContainer.RetractGuideState.HIT : WatchTaskFloatContainer.RetractGuideState.NORMAL);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final boolean j() {
        return true;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zy5.a.f("Test3WatchTaskFloatView", "=== onAttachedToWindow ===");
        setOnFloatClickListener(new si5(this, 23));
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zy5.a.f("Test3WatchTaskFloatView", "=== onDetachedFromWindow ===");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        setMViewWidth(getMeasuredWidth());
        setMViewHeight(getMeasuredHeight());
    }

    public final void setRetractDragListener(@Nullable n8a listener) {
        this.C = listener;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void f() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Test3WatchTaskFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
