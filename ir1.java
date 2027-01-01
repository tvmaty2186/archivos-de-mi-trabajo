package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ir1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ContinuousWatchView2 b;

    public /* synthetic */ ir1(ContinuousWatchView2 continuousWatchView2, int i2) {
        this.a = i2;
        this.b = continuousWatchView2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2 = this.a;
        ContinuousWatchView2 continuousWatchView2 = this.b;
        switch (i2) {
            case 0:
                int i3 = ContinuousWatchView2.M;
                valueAnimator.getClass();
                CardView cardView = continuousWatchView2.s.q;
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                cardView.setRadius(((Float) animatedValue).floatValue());
                break;
            case 1:
                int i4 = ContinuousWatchView2.M;
                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                continuousWatchView2.s.x.setAlpha(fFloatValue);
                continuousWatchView2.s.y.setAlpha(fFloatValue);
                continuousWatchView2.s.u.setAlpha(fFloatValue);
                break;
            case 2:
                int i5 = ContinuousWatchView2.M;
                float[] fArr = (float[]) ij6.g(valueAnimator);
                ViewGroup.LayoutParams layoutParams = continuousWatchView2.s.s.getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd((int) fArr[0]);
                    marginLayoutParams.bottomMargin = (int) fArr[1];
                    continuousWatchView2.s.s.setLayoutParams(marginLayoutParams);
                    break;
                }
                break;
            case 3:
                int i6 = ContinuousWatchView2.M;
                valueAnimator.getClass();
                FrameLayout frameLayout = continuousWatchView2.s.s;
                frameLayout.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                goa.p(((Integer) animatedValue2).intValue(), frameLayout);
                break;
            case 4:
                int i7 = ContinuousWatchView2.M;
                int iIntValue = ((Integer) ij6.g(valueAnimator)).intValue();
                continuousWatchView2.s.q.setCardBackgroundColor(iIntValue);
                continuousWatchView2.s.r.setBackgroundColor(iIntValue);
                break;
            default:
                int i8 = ContinuousWatchView2.M;
                float[] fArr2 = (float[]) ij6.g(valueAnimator);
                ViewGroup.LayoutParams layoutParams2 = continuousWatchView2.s.q.getLayoutParams();
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.width = (int) fArr2[0];
                    marginLayoutParams.height = (int) fArr2[1];
                    marginLayoutParams.setMarginStart((int) fArr2[2]);
                    marginLayoutParams.bottomMargin = (int) fArr2[3];
                    continuousWatchView2.s.z.setAlpha(fArr2[4]);
                    continuousWatchView2.s.t.setAlpha(fArr2[4]);
                    continuousWatchView2.s.q.setLayoutParams(marginLayoutParams);
                    break;
                }
                break;
        }
    }
}
