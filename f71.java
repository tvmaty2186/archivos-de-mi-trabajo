package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class f71 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ g71 b;

    public /* synthetic */ f71(g71 g71Var, int i2) {
        this.a = i2;
        this.b = g71Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationEnd(animator);
                g71 g71Var = this.b;
                g71Var.c();
                rg0 rg0Var = g71Var.j;
                if (rg0Var != null) {
                    rg0Var.a((ax4) g71Var.a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationRepeat(animator);
                g71 g71Var = this.b;
                g71Var.g = (g71Var.g + 4) % g71Var.f.c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
