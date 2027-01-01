package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.c0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w82 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ c0 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ b92 e;

    public w82(b92 b92Var, c0 c0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = b92Var;
        this.b = c0Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        c0 c0Var = this.b;
        b92 b92Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (i2) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                b92Var.c(c0Var);
                b92Var.q.remove(c0Var);
                b92Var.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                b92Var.c(c0Var);
                b92Var.o.remove(c0Var);
                b92Var.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.getClass();
                break;
            default:
                this.e.getClass();
                break;
        }
    }

    public w82(b92 b92Var, c0 c0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = b92Var;
        this.b = c0Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
