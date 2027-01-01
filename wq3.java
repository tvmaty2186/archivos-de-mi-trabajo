package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wq3 extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ b72 c;
    public final /* synthetic */ cr3 d;

    public wq3(cr3 cr3Var, boolean z, b72 b72Var) {
        this.d = cr3Var;
        this.b = z;
        this.c = b72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cr3 cr3Var = this.d;
        cr3Var.q = 0;
        cr3Var.l = null;
        if (this.a) {
            return;
        }
        FloatingActionButton floatingActionButton = cr3Var.u;
        boolean z = this.b;
        floatingActionButton.a(z ? 8 : 4, z);
        b72 b72Var = this.c;
        if (b72Var != null) {
            ((lb0) b72Var.b).O((FloatingActionButton) b72Var.c);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        cr3 cr3Var = this.d;
        cr3Var.u.a(0, this.b);
        cr3Var.q = 1;
        cr3Var.l = animator;
        this.a = false;
    }
}
