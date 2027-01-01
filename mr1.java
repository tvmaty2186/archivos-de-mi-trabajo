package defpackage;

import android.animation.Animator;
import android.animation.FloatArrayEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mr1 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ContinuousWatchView2 b;

    public /* synthetic */ mr1(ContinuousWatchView2 continuousWatchView2, int i2) {
        this.a = i2;
        this.b = continuousWatchView2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        ContinuousWatchView2 continuousWatchView2 = this.b;
        switch (i2) {
            case 0:
                int i3 = ContinuousWatchView2.M;
                continuousWatchView2.s();
                break;
            case 1:
                ConstraintLayout constraintLayout = continuousWatchView2.s.r;
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
                break;
            default:
                ValueAnimator valueAnimator = continuousWatchView2.D;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                FloatArrayEvaluator floatArrayEvaluator = continuousWatchView2.x;
                FrameLayout frameLayout = continuousWatchView2.s.s;
                frameLayout.getClass();
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                int i4 = 0;
                float marginEnd = layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd() : 0;
                FrameLayout frameLayout2 = continuousWatchView2.s.s;
                frameLayout2.getClass();
                ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                float[] fArr = {marginEnd, marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0};
                FrameLayout frameLayout3 = continuousWatchView2.s.s;
                frameLayout3.getClass();
                ViewGroup.LayoutParams layoutParams3 = frameLayout3.getLayoutParams();
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(floatArrayEvaluator, fArr, new float[]{(continuousWatchView2.s.s.getMeasuredWidth() / 2.0f) + goa.e(54.0f) + (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams3).getMarginEnd() : 0), z69.b(74.0f)});
                valueAnimatorOfObject.addUpdateListener(new ir1(continuousWatchView2, 2));
                valueAnimatorOfObject.setInterpolator(continuousWatchView2.v);
                valueAnimatorOfObject.setDuration(366L);
                gf8.f(valueAnimatorOfObject, null, 3);
                continuousWatchView2.D = valueAnimatorOfObject;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(continuousWatchView2.s.v, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setInterpolator(continuousWatchView2.w);
                objectAnimatorOfFloat.setDuration(366L);
                objectAnimatorOfFloat.addListener(new mr1(continuousWatchView2, i4));
                gf8.f(objectAnimatorOfFloat, null, 3);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }
}
