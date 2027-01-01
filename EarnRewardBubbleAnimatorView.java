package com.newleaf.app.android.victor.rewards.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.MsgRedPointBean;
import com.newleaf.app.android.victor.util.c;
import defpackage.cx8;
import defpackage.eq8;
import defpackage.goa;
import defpackage.i8b;
import defpackage.nt2;
import defpackage.u8b;
import defpackage.w34;
import defpackage.w43;
import defpackage.xr2;
import defpackage.yt9;
import defpackage.zl7;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/widget/EarnRewardBubbleAnimatorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "coins", "", "setCoinsNum", "(Ljava/lang/String;)V", "Li8b;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Li8b;", "mBinding", "Landroid/graphics/Path;", "B", "getHidePath", "()Landroid/graphics/Path;", "hidePath", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EarnRewardBubbleAnimatorView extends ConstraintLayout {
    public static final /* synthetic */ int E = 0;
    public final int A;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Lazy hidePath;
    public final w43 C;
    public final a D;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public yt9 t;
    public yt9 u;
    public ViewPropertyAnimator v;
    public ViewPropertyAnimator w;
    public ObjectAnimator x;
    public ObjectAnimator y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarnRewardBubbleAnimatorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        int i3 = 1;
        this.mBinding = kotlin.a.b(new xr2(this, i3));
        this.A = 5;
        this.hidePath = kotlin.a.b(new nt2(11));
        TextView textView = getMBinding().r;
        textView.getClass();
        u8b.r(goa.e(4.0f), textView);
        TextView textView2 = getMBinding().r;
        textView2.getClass();
        w34.N(textView2, null);
        this.C = new w43(this, i3);
        this.D = new a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Path getHidePath() {
        return (Path) this.hidePath.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i8b getMBinding() {
        return (i8b) this.mBinding.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t();
    }

    public final void s(boolean z) {
        int iE = goa.e(z ? 13.0f : 4.0f);
        TextView textView = getMBinding().r;
        textView.getClass();
        u8b.r(iE, textView);
        getMBinding().q.setBubbleCornerRadius(iE);
        if (z) {
            getMBinding().r.setTypeface(cx8.b(R.font.noto_sans_semibold, getContext()));
            return;
        }
        TextView textView2 = getMBinding().r;
        textView2.getClass();
        w34.N(textView2, null);
    }

    public final void setCoinsNum(@NotNull String coins) {
        coins.getClass();
        getMBinding().r.setText(Marker.ANY_NON_NULL_MARKER + coins);
    }

    public final void t() {
        ViewPropertyAnimator listener;
        yt9 yt9Var = this.t;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        yt9 yt9Var2 = this.u;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        try {
            getMBinding().q.d();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        if (viewPropertyAnimatorAnimate != null && (listener = viewPropertyAnimatorAnimate.setListener(null)) != null) {
            listener.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.v;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setListener(null);
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.v;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator3 = this.w;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.setListener(null);
        }
        ViewPropertyAnimator viewPropertyAnimator4 = this.w;
        if (viewPropertyAnimator4 != null) {
            viewPropertyAnimator4.cancel();
        }
        ObjectAnimator objectAnimator = this.x;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            objectAnimator.removeAllUpdateListeners();
            if (objectAnimator.isRunning()) {
                objectAnimator.cancel();
            }
        }
        this.x = null;
        ObjectAnimator objectAnimator2 = this.y;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
            objectAnimator2.removeAllUpdateListeners();
            if (objectAnimator2.isRunning()) {
                objectAnimator2.cancel();
            }
        }
        this.y = null;
    }

    public final void u() {
        if (getVisibility() == 0) {
            return;
        }
        CharSequence text = getMBinding().r.getText();
        if (text == null || text.length() == 0) {
            MsgRedPointBean msgRedPointBean = eq8.k;
            if ((msgRedPointBean != null ? msgRedPointBean.getDailyRemainBonus() : 0) > 0) {
                TextView textView = getMBinding().r;
                MsgRedPointBean msgRedPointBean2 = eq8.k;
                textView.setText(Marker.ANY_NON_NULL_MARKER + (msgRedPointBean2 != null ? msgRedPointBean2.getDailyRemainBonus() : 0));
                setVisibility(0);
            }
        } else {
            setVisibility(0);
        }
        if (getVisibility() == 0) {
            w();
        }
    }

    public final void v() {
        if (getVisibility() == 0) {
            Lazy lazy = c.a;
            this.u = c.c(null, null, null, new EarnRewardBubbleAnimatorView$hideAnimator$1(this, null));
        }
    }

    public final void w() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.translationY(-goa.e(8.0f));
        viewPropertyAnimatorAnimate.setDuration(600L);
        viewPropertyAnimatorAnimate.setInterpolator(zl7.b(0.27f, 0.0f, 0.41f, 1.0f));
        viewPropertyAnimatorAnimate.setListener(this.C);
        viewPropertyAnimatorAnimate.start();
        this.v = viewPropertyAnimatorAnimate;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EarnRewardBubbleAnimatorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EarnRewardBubbleAnimatorView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ EarnRewardBubbleAnimatorView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
