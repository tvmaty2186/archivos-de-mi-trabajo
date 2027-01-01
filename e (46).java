package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import defpackage.fb0;
import defpackage.hr9;
import defpackage.j72;
import defpackage.va2;
import defpackage.wa2;
import defpackage.xa2;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends hr9 {
    public final d c;
    public AnimatorSet d;

    public e(d dVar) {
        this.c = dVar;
    }

    @Override // defpackage.hr9
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        AnimatorSet animatorSet = this.d;
        d0 d0Var = this.c.a;
        if (animatorSet == null) {
            d0Var.c(this);
            return;
        }
        if (!d0Var.g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            xa2.a.a(animatorSet);
        }
        if (w.J(2)) {
            d0Var.toString();
        }
    }

    @Override // defpackage.hr9
    public final void d(ViewGroup viewGroup) {
        viewGroup.getClass();
        d0 d0Var = this.c.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            d0Var.c(this);
            return;
        }
        animatorSet.start();
        if (w.J(2)) {
            Objects.toString(d0Var);
        }
    }

    @Override // defpackage.hr9
    public final void e(fb0 fb0Var, ViewGroup viewGroup) {
        fb0Var.getClass();
        viewGroup.getClass();
        d0 d0Var = this.c.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            d0Var.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !d0Var.c.mTransitioning) {
            return;
        }
        if (w.J(2)) {
            d0Var.toString();
        }
        long jA = wa2.a.a(animatorSet);
        long j = (long) (fb0Var.c * jA);
        if (j == 0) {
            j = 1;
        }
        if (j == jA) {
            j = jA - 1;
        }
        if (w.J(2)) {
            animatorSet.toString();
            d0Var.toString();
        }
        xa2.a.b(animatorSet, j);
    }

    @Override // defpackage.hr9
    public final void f(ViewGroup viewGroup) {
        e eVar;
        viewGroup.getClass();
        d dVar = this.c;
        if (dVar.b()) {
            return;
        }
        Context context = viewGroup.getContext();
        context.getClass();
        j72 j72VarC = dVar.c(context);
        this.d = j72VarC != null ? (AnimatorSet) j72VarC.c : null;
        d0 d0Var = dVar.a;
        Fragment fragment = d0Var.c;
        boolean z = d0Var.a == SpecialEffectsController$Operation$State.GONE;
        View view = fragment.mView;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            eVar = this;
            animatorSet.addListener(new va2(viewGroup, view, z, d0Var, eVar));
        } else {
            eVar = this;
        }
        AnimatorSet animatorSet2 = eVar.d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
