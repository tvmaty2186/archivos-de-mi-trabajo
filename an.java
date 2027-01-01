package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.view.AnimatablePillProgressView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class an implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ AnimatablePillProgressView b;

    public /* synthetic */ an(AnimatablePillProgressView animatablePillProgressView, int i2) {
        this.a = i2;
        this.b = animatablePillProgressView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        AnimatablePillProgressView animatablePillProgressView = this.b;
        switch (i2) {
            case 0:
                int i3 = AnimatablePillProgressView.r;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams = animatablePillProgressView.getLayoutParams();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                layoutParams.height = ((Integer) animatedValue).intValue();
                animatablePillProgressView.requestLayout();
                break;
            default:
                int i4 = AnimatablePillProgressView.r;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams2 = animatablePillProgressView.getLayoutParams();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                layoutParams2.width = ((Integer) animatedValue2).intValue();
                animatablePillProgressView.requestLayout();
                break;
        }
    }
}
