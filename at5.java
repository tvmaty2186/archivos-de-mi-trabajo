package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class at5 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ bt5 b;

    public /* synthetic */ at5(bt5 bt5Var, int i2) {
        this.a = i2;
        this.b = bt5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationEnd(animator);
                bt5 bt5Var = this.b;
                bt5Var.c();
                rg0 rg0Var = bt5Var.j;
                if (rg0Var != null) {
                    rg0Var.a((ax4) bt5Var.a);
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
                bt5 bt5Var = this.b;
                bt5Var.g = (bt5Var.g + 1) % bt5Var.f.c.length;
                bt5Var.f376h = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
