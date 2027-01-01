package defpackage;

import android.animation.ValueAnimator;
import com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class hh0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ mh0 b;

    public hh0(mh0 mh0Var, int i2) {
        this.a = 2;
        this.b = mh0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        mh0 mh0Var = this.b;
        switch (i2) {
            case 0:
                mh0Var.f3636i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout = mh0Var.f3636i;
                baseTransientBottomBar$SnackbarBaseLayout.setScaleX(fFloatValue);
                baseTransientBottomBar$SnackbarBaseLayout.setScaleY(fFloatValue);
                break;
            case 2:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gk3 gk3Var = mh0.w;
                mh0Var.f3636i.setTranslationY(iIntValue);
                break;
            default:
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gk3 gk3Var2 = mh0.w;
                mh0Var.f3636i.setTranslationY(iIntValue2);
                break;
        }
    }

    public /* synthetic */ hh0(mh0 mh0Var, int i2, byte b) {
        this.a = i2;
        this.b = mh0Var;
    }
}
