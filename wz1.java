package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import com.opensource.svgaplayer.SVGAImageView;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wz1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a = 0;
    public final WeakReference b;

    public wz1(View view) {
        view.getClass();
        this.b = new WeakReference(view);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        WeakReference weakReference = this.b;
        switch (i2) {
            case 0:
                valueAnimator.getClass();
                View view = (View) weakReference.get();
                if (view != null) {
                    Object animatedValue = valueAnimator.getAnimatedValue(TJAdUnitConstants.String.WIDTH);
                    animatedValue.getClass();
                    int iIntValue = ((Integer) animatedValue).intValue();
                    Object animatedValue2 = valueAnimator.getAnimatedValue(TJAdUnitConstants.String.HEIGHT);
                    animatedValue2.getClass();
                    int iIntValue2 = ((Integer) animatedValue2).intValue();
                    view.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824), View.MeasureSpec.makeMeasureSpec(iIntValue2, 1073741824));
                    view.layout(view.getLeft(), view.getTop(), view.getLeft() + iIntValue, view.getTop() + iIntValue2);
                    break;
                }
                break;
            default:
                SVGAImageView sVGAImageView = (SVGAImageView) weakReference.get();
                if (sVGAImageView != null) {
                    SVGAImageView.c(sVGAImageView, valueAnimator);
                }
                break;
        }
    }

    public wz1(SVGAImageView sVGAImageView) {
        this.b = new WeakReference(sVGAImageView);
    }
}
