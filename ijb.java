package defpackage;

import android.animation.Animator;
import com.newleaf.app.android.victor.common.vote.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ijb implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ ijb(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.f1935i = true;
                break;
            case 2:
                cVar.f1934h = true;
                break;
            case 4:
                cVar.g = true;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                break;
            case 1:
                cVar.f1935i = false;
                break;
            case 2:
                break;
            case 3:
                cVar.f1934h = false;
                break;
            case 4:
                break;
            default:
                cVar.g = false;
                break;
        }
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

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }

    private final void p(Animator animator) {
    }

    private final void q(Animator animator) {
    }

    private final void r(Animator animator) {
    }
}
