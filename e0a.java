package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.ui.DefaultTimeBar;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e0a extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ nx7 b;

    public /* synthetic */ e0a(nx7 nx7Var, int i2) {
        this.a = i2;
        this.b = nx7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        nx7 nx7Var = this.b;
        switch (i2) {
            case 0:
                View view = nx7Var.b;
                if (view != null) {
                    view.setVisibility(4);
                }
                ViewGroup viewGroup = nx7Var.c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
                ViewGroup viewGroup2 = nx7Var.e;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(4);
                }
                break;
            case 1:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                nx7Var.k(0);
                break;
            case 3:
                nx7Var.k(0);
                break;
            case 4:
                ViewGroup viewGroup3 = nx7Var.f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(4);
                }
                break;
            case 5:
                ViewGroup viewGroup4 = nx7Var.f3764h;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(4);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
        nx7 nx7Var = this.b;
        switch (i2) {
            case 0:
                View view = nx7Var.j;
                if ((view instanceof DefaultTimeBar) && !nx7Var.u) {
                    DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                    ValueAnimator valueAnimator = defaultTimeBar.E;
                    if (valueAnimator.isStarted()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator.setFloatValues(defaultTimeBar.F, 0.0f);
                    valueAnimator.setDuration(250L);
                    valueAnimator.start();
                    break;
                }
                break;
            case 1:
                View view2 = nx7Var.b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ViewGroup viewGroup = nx7Var.c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = nx7Var.e;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(nx7Var.u ? 0 : 4);
                }
                View view3 = nx7Var.j;
                if ((view3 instanceof DefaultTimeBar) && !nx7Var.u) {
                    DefaultTimeBar defaultTimeBar2 = (DefaultTimeBar) view3;
                    ValueAnimator valueAnimator2 = defaultTimeBar2.E;
                    if (valueAnimator2.isStarted()) {
                        valueAnimator2.cancel();
                    }
                    defaultTimeBar2.G = false;
                    valueAnimator2.setFloatValues(defaultTimeBar2.F, 1.0f);
                    valueAnimator2.setDuration(250L);
                    valueAnimator2.start();
                    break;
                }
                break;
            case 2:
                nx7Var.k(4);
                break;
            case 3:
                nx7Var.k(4);
                break;
            case 4:
                ViewGroup viewGroup3 = nx7Var.f3764h;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                    viewGroup3.setTranslationX(viewGroup3.getWidth());
                    viewGroup3.scrollTo(viewGroup3.getWidth(), 0);
                }
                break;
            default:
                ViewGroup viewGroup4 = nx7Var.f;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
                break;
        }
    }
}
