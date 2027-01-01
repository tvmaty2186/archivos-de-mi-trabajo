package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jh0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ mh0 b;

    public /* synthetic */ jh0(mh0 mh0Var, int i2) {
        this.a = i2;
        this.b = mh0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        mh0 mh0Var = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout = mh0Var.f3636i;
                if (baseTransientBottomBar$SnackbarBaseLayout != null) {
                    int iHeight = tv.u(mh0Var.f3635h).height();
                    int[] iArr = new int[2];
                    baseTransientBottomBar$SnackbarBaseLayout.getLocationInWindow(iArr);
                    int height = (iHeight - (baseTransientBottomBar$SnackbarBaseLayout.getHeight() + iArr[1])) + ((int) baseTransientBottomBar$SnackbarBaseLayout.getTranslationY());
                    int i4 = mh0Var.q;
                    if (height < i4) {
                        ViewGroup.LayoutParams layoutParams = baseTransientBottomBar$SnackbarBaseLayout.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            gk3 gk3Var = mh0.w;
                        } else {
                            int i5 = mh0Var.q;
                            mh0Var.r = i5;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i5 - height) + marginLayoutParams.bottomMargin;
                            baseTransientBottomBar$SnackbarBaseLayout.requestLayout();
                        }
                    } else {
                        mh0Var.r = i4;
                    }
                }
                break;
            case 1:
                mh0Var.c();
                break;
            default:
                BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout2 = mh0Var.f3636i;
                if (baseTransientBottomBar$SnackbarBaseLayout2 != null) {
                    byte b = 0;
                    if (baseTransientBottomBar$SnackbarBaseLayout2.getParent() != null) {
                        baseTransientBottomBar$SnackbarBaseLayout2.setVisibility(0);
                    }
                    if (baseTransientBottomBar$SnackbarBaseLayout2.getAnimationMode() != 1) {
                        int height2 = baseTransientBottomBar$SnackbarBaseLayout2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = baseTransientBottomBar$SnackbarBaseLayout2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        baseTransientBottomBar$SnackbarBaseLayout2.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(mh0Var.e);
                        valueAnimator.setDuration(mh0Var.c);
                        valueAnimator.addListener(new gh0(mh0Var, i3));
                        valueAnimator.addUpdateListener(new hh0(mh0Var, height2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(mh0Var.d);
                        valueAnimatorOfFloat.addUpdateListener(new hh0(mh0Var, b, b));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(mh0Var.f);
                        valueAnimatorOfFloat2.addUpdateListener(new hh0(mh0Var, i3, b));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(mh0Var.a);
                        animatorSet.addListener(new gh0(mh0Var, 3));
                        animatorSet.start();
                    }
                    break;
                }
                break;
        }
    }
}
