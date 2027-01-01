package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class yi3 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public yi3(Function1 function1, View view) {
        view.getClass();
        this.c = function1;
        this.d = new WeakReference(view);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                animator.getClass();
                this.b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                View view = (View) obj;
                if (!this.b) {
                    ((View) obj2).setVisibility(4);
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
                break;
            case 1:
                cr3 cr3Var = (cr3) obj;
                cr3Var.q = 0;
                cr3Var.l = null;
                b72 b72Var = (b72) obj2;
                if (b72Var != null) {
                    ((lb0) b72Var.b).P();
                }
                break;
            default:
                animator.getClass();
                if (!this.b) {
                    ((Function1) obj2).invoke(((WeakReference) obj).get());
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.a;
        Object obj = this.d;
        switch (i2) {
            case 0:
                View view = (View) obj;
                if (this.b) {
                    ((View) this.c).setVisibility(0);
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
                break;
            case 1:
                cr3 cr3Var = (cr3) obj;
                cr3Var.u.a(0, this.b);
                cr3Var.q = 2;
                cr3Var.l = animator;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public yi3(boolean z, View view, View view2) {
        this.b = z;
        this.c = view;
        this.d = view2;
    }

    public yi3(cr3 cr3Var, boolean z, b72 b72Var) {
        this.d = cr3Var;
        this.b = z;
        this.c = b72Var;
    }
}
