package defpackage;

import android.transition.Transition;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import androidx.fragment.app.d0;
import androidx.fragment.app.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class za2 extends f {
    public final Object b;
    public final boolean c;
    public final Object d;

    public za2(d0 d0Var, boolean z, boolean z2) {
        super(d0Var);
        Fragment fragment = d0Var.c;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = d0Var.a;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
        this.b = specialEffectsController$Operation$State == specialEffectsController$Operation$State2 ? z ? fragment.getReenterTransition() : fragment.getEnterTransition() : z ? fragment.getReturnTransition() : fragment.getExitTransition();
        this.c = d0Var.a == specialEffectsController$Operation$State2 ? z ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() : true;
        this.d = z2 ? z ? fragment.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition() : null;
    }

    public final e24 c() {
        Object obj = this.b;
        e24 e24VarD = d(obj);
        Object obj2 = this.d;
        e24 e24VarD2 = d(obj2);
        if (e24VarD == null || e24VarD2 == null || e24VarD == e24VarD2) {
            return e24VarD == null ? e24VarD2 : e24VarD;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.a.c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }

    public final e24 d(Object obj) {
        if (obj == null) {
            return null;
        }
        d24 d24Var = y14.a;
        if (obj instanceof Transition) {
            return d24Var;
        }
        e24 e24Var = y14.b;
        if (e24Var != null && e24Var.g(obj)) {
            return e24Var;
        }
        StringBuilder sb = new StringBuilder("Transition ");
        sb.append(obj);
        Fragment fragment = this.a.c;
        sb.append(" for fragment ");
        sb.append(fragment);
        sb.append(" is not a valid framework Transition or AndroidX Transition");
        throw new IllegalArgumentException(sb.toString());
    }

    public final Object e() {
        return this.d;
    }

    public final Object f() {
        return this.b;
    }

    public final boolean g() {
        return this.d != null;
    }
}
