package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fi7 implements gi7, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
    public final DecelerateInterpolator a = new DecelerateInterpolator();
    public final float b = -2.0f;
    public final float c = -4.0f;
    public final sk4 d;
    public final /* synthetic */ uk4 e;

    public fi7(uk4 uk4Var) {
        this.e = uk4Var;
        sk4 sk4Var = new sk4();
        sk4Var.c = View.TRANSLATION_X;
        this.d = sk4Var;
    }

    public final ObjectAnimator a(float f) {
        uk4 uk4Var = this.e;
        RecyclerView recyclerView = (RecyclerView) uk4Var.b.b;
        float fAbs = Math.abs(f);
        sk4 sk4Var = this.d;
        float f2 = (fAbs / sk4Var.b) * 800.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView, (Property<RecyclerView, Float>) sk4Var.c, uk4Var.a.b);
        objectAnimatorOfFloat.setDuration(Math.max((int) f2, 200));
        objectAnimatorOfFloat.setInterpolator(this.a);
        objectAnimatorOfFloat.addUpdateListener(this);
        return objectAnimatorOfFloat;
    }

    public final void b(gi7 gi7Var) {
        Animator animatorA;
        uk4 uk4Var = this.e;
        uk4Var.g.k(uk4Var, gi7Var.f(), 3);
        ee6 ee6Var = uk4Var.b;
        hi7 hi7Var = uk4Var.a;
        RecyclerView recyclerView = (RecyclerView) ee6Var.b;
        sk4 sk4Var = this.d;
        sk4Var.getClass();
        sk4Var.a = recyclerView.getTranslationX();
        sk4Var.b = recyclerView.getWidth();
        float f = uk4Var.f4297h;
        if (f == 0.0f || ((f < 0.0f && hi7Var.c) || (f > 0.0f && !hi7Var.c))) {
            animatorA = a(sk4Var.a);
        } else {
            float f2 = -f;
            float f3 = f2 / this.b;
            float f4 = f3 >= 0.0f ? f3 : 0.0f;
            float f5 = sk4Var.a + ((f2 * f) / this.c);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView, (Property<RecyclerView, Float>) sk4Var.c, f5);
            objectAnimatorOfFloat.setDuration((int) f4);
            objectAnimatorOfFloat.setInterpolator(this.a);
            objectAnimatorOfFloat.addUpdateListener(this);
            ObjectAnimator objectAnimatorA = a(f5);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorA);
            animatorA = animatorSet;
        }
        animatorA.addListener(this);
        animatorA.start();
    }

    @Override // defpackage.gi7
    public final int f() {
        return 3;
    }

    @Override // defpackage.gi7
    public final boolean g() {
        return true;
    }

    @Override // defpackage.gi7
    public final boolean l(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        uk4 uk4Var = this.e;
        ah6 ah6Var = uk4Var.c;
        gi7 gi7Var = uk4Var.f;
        uk4Var.f = ah6Var;
        ah6Var.A(gi7Var);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
