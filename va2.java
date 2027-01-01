package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import androidx.fragment.app.d0;
import androidx.fragment.app.e;
import androidx.fragment.app.w;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class va2 extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ d0 d;
    public final /* synthetic */ e e;

    public va2(ViewGroup viewGroup, View view, boolean z, d0 d0Var, e eVar) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = d0Var;
        this.e = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        d0 d0Var = this.d;
        if (z) {
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = d0Var.a;
            view.getClass();
            specialEffectsController$Operation$State.applyState(view, viewGroup);
        }
        e eVar = this.e;
        eVar.c.a.c(eVar);
        if (w.J(2)) {
            Objects.toString(d0Var);
        }
    }
}
