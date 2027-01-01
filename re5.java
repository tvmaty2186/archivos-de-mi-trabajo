package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.c0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class re5 implements Animator.AnimatorListener {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final c0 e;
    public final int f;
    public final ValueAnimator g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4041i;
    public float j;
    public boolean k = false;
    public boolean l = false;
    public float m;
    public final /* synthetic */ int n;
    public final /* synthetic */ c0 o;
    public final /* synthetic */ we5 p;

    public re5(we5 we5Var, c0 c0Var, int i2, float f, float f2, float f3, float f4, int i3, c0 c0Var2) {
        this.p = we5Var;
        this.n = i3;
        this.o = c0Var2;
        this.f = i2;
        this.e = c0Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new cr0(this, 4));
        valueAnimatorOfFloat.setTarget(c0Var.itemView);
        valueAnimatorOfFloat.addListener(this);
        this.m = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.l) {
            this.e.setIsRecyclable(true);
        }
        this.l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.k) {
            return;
        }
        int i2 = this.n;
        c0 c0Var = this.o;
        we5 we5Var = this.p;
        if (i2 <= 0) {
            we5Var.m.e(we5Var.q, c0Var);
        } else {
            we5Var.a.add(c0Var.itemView);
            this.f4040h = true;
            if (i2 > 0) {
                we5Var.q.post(new s5(we5Var, this, i2));
            }
        }
        View view = we5Var.v;
        View view2 = c0Var.itemView;
        if (view == view2 && view2 == view) {
            we5Var.v = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
