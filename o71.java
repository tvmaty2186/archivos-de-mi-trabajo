package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class o71 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ t71 b;

    public /* synthetic */ o71(t71 t71Var, int i2) {
        this.a = i2;
        this.b = t71Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        t71 t71Var = this.b;
        switch (i2) {
            case 0:
                t71Var.c();
                break;
            default:
                s71 revealInfo = t71Var.getRevealInfo();
                revealInfo.c = Float.MAX_VALUE;
                t71Var.setRevealInfo(revealInfo);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.g();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
