package androidx.fragment.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import defpackage.hr9;
import defpackage.j2b;
import defpackage.j72;
import defpackage.ua2;
import defpackage.zy3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends hr9 {
    public final d c;

    public c(d dVar) {
        this.c = dVar;
    }

    @Override // defpackage.hr9
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        d0 d0Var = this.c.a;
        View view = d0Var.c.mView;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        d0Var.c(this);
        if (w.J(2)) {
            d0Var.toString();
        }
    }

    @Override // defpackage.hr9
    public final void d(ViewGroup viewGroup) {
        viewGroup.getClass();
        d dVar = this.c;
        d0 d0Var = dVar.a;
        if (dVar.b()) {
            d0Var.c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = d0Var.c.mView;
        context.getClass();
        j72 j72VarC = dVar.c(context);
        if (j72VarC == null) {
            j2b.h("Required value was null.");
            return;
        }
        Animation animation = (Animation) j72VarC.b;
        if (animation == null) {
            j2b.h("Required value was null.");
            return;
        }
        if (d0Var.a != SpecialEffectsController$Operation$State.REMOVED) {
            view.startAnimation(animation);
            d0Var.c(this);
            return;
        }
        viewGroup.startViewTransition(view);
        zy3 zy3Var = new zy3(animation, viewGroup, view);
        zy3Var.setAnimationListener(new ua2(d0Var, viewGroup, view, this));
        view.startAnimation(zy3Var);
        if (w.J(2)) {
            d0Var.toString();
        }
    }
}
