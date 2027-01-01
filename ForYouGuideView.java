package com.newleaf.app.android.victor.hall.foryou.view;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import com.newleaf.app.android.victor.view.BezierOvalView;
import defpackage.gf8;
import defpackage.goa;
import defpackage.i5;
import defpackage.jx1;
import defpackage.v8b;
import defpackage.xr2;
import defpackage.xv3;
import defpackage.xxa;
import defpackage.y94;
import defpackage.z69;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0013\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/view/ForYouGuideView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "textId", "", "setSwipeText", "(I)V", "Lv8b;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lv8b;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForYouGuideView extends ConstraintLayout {
    public static final /* synthetic */ int w = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public final Handler t;
    public final xv3 u;
    public final xv3 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = a.b(new xr2(this, 4));
        this.t = new Handler(Looper.getMainLooper());
        this.u = new xv3(this, 0);
        this.v = new xv3(this, 1);
        setElevation(z69.a(1.0f));
        getMBinding();
        goa.n(new jx1(this, 18), this);
    }

    private final v8b getMBinding() {
        return (v8b) this.mBinding.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    public static Unit q(ForYouGuideView forYouGuideView) {
        forYouGuideView.t.removeCallbacks(forYouGuideView.v);
        xxa.a.getClass();
        if (l.e0()) {
            Group group = forYouGuideView.getMBinding().r;
            group.getClass();
            if (group.getVisibility() == 0) {
                forYouGuideView.s();
            } else {
                forYouGuideView.t();
            }
        } else {
            forYouGuideView.t();
        }
        return Unit.a;
    }

    public static void r(ForYouGuideView forYouGuideView) {
        Group group = forYouGuideView.getMBinding().r;
        group.getClass();
        group.setVisibility(0);
        xxa.a.getClass();
        boolean zE0 = l.e0();
        Handler handler = forYouGuideView.t;
        if (zE0) {
            handler.postDelayed(forYouGuideView.v, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } else {
            handler.postDelayed(forYouGuideView.u, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = getMBinding().q.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        xv3 xv3Var = this.u;
        Handler handler = this.t;
        handler.removeCallbacks(xv3Var);
        handler.removeCallbacks(this.v);
    }

    public final void s() {
        Group group = getMBinding().r;
        group.getClass();
        group.setVisibility(8);
        Group group2 = getMBinding().s;
        group2.getClass();
        final int i2 = 0;
        group2.setVisibility(0);
        final BezierOvalView bezierOvalView = getMBinding().q;
        bezierOvalView.setVisibility(0);
        bezierOvalView.setAlpha(0.0f);
        float f = -(bezierOvalView.c / 2.0f);
        float f2 = (12.0f * bezierOvalView.getResources().getDisplayMetrics().density) + f;
        final int i3 = 1;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setRepeatCount(4);
        valueAnimatorOfFloat.setRepeatMode(2);
        DecelerateInterpolator decelerateInterpolator = bezierOvalView.e;
        valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
        valueAnimatorOfFloat.removeAllUpdateListeners();
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gj0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = i2;
                BezierOvalView bezierOvalView2 = bezierOvalView;
                switch (i4) {
                    case 0:
                        int i5 = BezierOvalView.f;
                        bezierOvalView2.b = ((Float) ij6.g(valueAnimator)).floatValue();
                        bezierOvalView2.postInvalidateOnAnimation();
                        break;
                    default:
                        int i6 = BezierOvalView.f;
                        bezierOvalView2.setAlpha(((Float) ij6.g(valueAnimator)).floatValue());
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(1000L);
        valueAnimatorOfFloat2.setRepeatCount(4);
        valueAnimatorOfFloat2.setRepeatMode(2);
        valueAnimatorOfFloat2.setInterpolator(decelerateInterpolator);
        valueAnimatorOfFloat2.removeAllUpdateListeners();
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gj0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = i3;
                BezierOvalView bezierOvalView2 = bezierOvalView;
                switch (i4) {
                    case 0:
                        int i5 = BezierOvalView.f;
                        bezierOvalView2.b = ((Float) ij6.g(valueAnimator)).floatValue();
                        bezierOvalView2.postInvalidateOnAnimation();
                        break;
                    default:
                        int i6 = BezierOvalView.f;
                        bezierOvalView2.setAlpha(((Float) ij6.g(valueAnimator)).floatValue());
                        break;
                }
            }
        });
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.addListener(new i5(bezierOvalView, 2));
            gf8.f(animatorSet, null, 3);
        } else {
            p pVar = new p();
            pVar.a(valueAnimatorOfFloat);
            pVar.a(valueAnimatorOfFloat2);
            pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
            pVar.f2330i = new Function0() { // from class: hj0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i2;
                    BezierOvalView bezierOvalView2 = bezierOvalView;
                    switch (i4) {
                        case 0:
                            int i5 = BezierOvalView.f;
                            bezierOvalView2.getClass();
                            bezierOvalView2.setVisibility(8);
                            break;
                        default:
                            int i6 = BezierOvalView.f;
                            bezierOvalView2.getClass();
                            break;
                    }
                    return Unit.a;
                }
            };
            pVar.j = new Function0() { // from class: hj0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    BezierOvalView bezierOvalView2 = bezierOvalView;
                    switch (i4) {
                        case 0:
                            int i5 = BezierOvalView.f;
                            bezierOvalView2.getClass();
                            bezierOvalView2.setVisibility(8);
                            break;
                        default:
                            int i6 = BezierOvalView.f;
                            bezierOvalView2.getClass();
                            break;
                    }
                    return Unit.a;
                }
            };
            pVar.g();
        }
        this.t.postDelayed(this.u, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public final void setSwipeText(int textId) {
        getMBinding().w.setText(textId);
    }

    public final void t() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    public final void u() {
        if (getMeasuredHeight() <= 0) {
            post(new xv3(this, 2));
            return;
        }
        Group group = getMBinding().r;
        group.getClass();
        group.setVisibility(0);
        xxa.a.getClass();
        boolean zE0 = l.e0();
        Handler handler = this.t;
        if (zE0) {
            handler.postDelayed(this.v, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } else {
            handler.postDelayed(this.u, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }
}
