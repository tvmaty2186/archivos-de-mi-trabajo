package defpackage;

import android.animation.Animator;
import com.newleaf.app.android.victor.interackPlayer.view.InteractOptionLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x15 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractOptionLayout b;

    public /* synthetic */ x15(InteractOptionLayout interactOptionLayout, int i2) {
        this.a = i2;
        this.b = interactOptionLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        InteractOptionLayout interactOptionLayout = this.b;
        switch (i2) {
            case 0:
                interactOptionLayout.t = null;
                break;
            case 1:
                interactOptionLayout.t = null;
                break;
            default:
                interactOptionLayout.t = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }
}
