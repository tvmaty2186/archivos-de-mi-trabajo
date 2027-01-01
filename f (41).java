package androidx.fragment.app;

import android.view.View;
import defpackage.ir9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public final d0 a;

    public f(d0 d0Var) {
        d0Var.getClass();
        this.a = d0Var;
    }

    public final d0 a() {
        return this.a;
    }

    public final boolean b() {
        SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA;
        d0 d0Var = this.a;
        View view = d0Var.c.mView;
        if (view != null) {
            SpecialEffectsController$Operation$State.Companion.getClass();
            specialEffectsController$Operation$StateA = ir9.a(view);
        } else {
            specialEffectsController$Operation$StateA = null;
        }
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = d0Var.a;
        if (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State) {
            return true;
        }
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
        return (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State2 || specialEffectsController$Operation$State == specialEffectsController$Operation$State2) ? false : true;
    }
}
