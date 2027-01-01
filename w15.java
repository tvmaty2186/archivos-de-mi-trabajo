package defpackage;

import android.animation.ValueAnimator;
import com.newleaf.app.android.victor.interackPlayer.view.InteractOptionLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class w15 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractOptionLayout b;

    public /* synthetic */ w15(InteractOptionLayout interactOptionLayout, int i2) {
        this.a = i2;
        this.b = interactOptionLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        InteractOptionLayout interactOptionLayout = this.b;
        switch (i2) {
            case 0:
                int i3 = InteractOptionLayout.v;
                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                interactOptionLayout.setScaleX(fFloatValue);
                interactOptionLayout.setScaleY(fFloatValue);
                break;
            case 1:
                int i4 = InteractOptionLayout.v;
                float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                interactOptionLayout.setScaleX(fFloatValue2);
                interactOptionLayout.setScaleY(fFloatValue2);
                break;
            default:
                int i5 = InteractOptionLayout.v;
                float fFloatValue3 = ((Float) ij6.g(valueAnimator)).floatValue();
                interactOptionLayout.setScaleX(fFloatValue3);
                interactOptionLayout.setScaleY(fFloatValue3);
                break;
        }
    }
}
