package defpackage;

import android.animation.ValueAnimator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.dialog.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qr2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ qr2(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i3 = c.n;
                cVar.a().v.setAlpha(fFloatValue);
                break;
            case 1:
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                float fFloatValue2 = ((Float) animatedValue2).floatValue();
                int i4 = c.n;
                ConstraintLayout constraintLayout = cVar.a().r;
                constraintLayout.getClass();
                jr0.E(constraintLayout, 0, (int) fFloatValue2, 0, 0);
                break;
            case 2:
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                float fFloatValue3 = ((Float) animatedValue3).floatValue();
                int i5 = c.n;
                cVar.a().r.setAlpha(fFloatValue3);
                break;
            case 3:
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                animatedValue4.getClass();
                float fFloatValue4 = ((Float) animatedValue4).floatValue();
                int i6 = c.n;
                ConstraintLayout constraintLayout2 = cVar.a().r;
                constraintLayout2.getClass();
                jr0.E(constraintLayout2, 0, (int) fFloatValue4, 0, 0);
                break;
            case 4:
                Object animatedValue5 = valueAnimator.getAnimatedValue();
                animatedValue5.getClass();
                float fFloatValue5 = ((Float) animatedValue5).floatValue();
                int i7 = c.n;
                cVar.a().r.setAlpha(fFloatValue5);
                break;
            default:
                Object animatedValue6 = valueAnimator.getAnimatedValue();
                animatedValue6.getClass();
                float fFloatValue6 = ((Float) animatedValue6).floatValue();
                int i8 = c.n;
                cVar.a().v.setAlpha(fFloatValue6);
                break;
        }
    }
}
