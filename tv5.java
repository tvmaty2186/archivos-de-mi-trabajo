package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class tv5 extends uv5 implements LifecycleEventObserver {
    public final ds5 e;
    public final /* synthetic */ vv5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv5(vv5 vv5Var, ds5 ds5Var, jc7 jc7Var) {
        super(vv5Var, jc7Var);
        this.f = vv5Var;
        this.e = ds5Var;
    }

    @Override // defpackage.uv5
    public final void b() {
        this.e.getLifecycle().c(this);
    }

    @Override // defpackage.uv5
    public final boolean c(ds5 ds5Var) {
        return this.e == ds5Var;
    }

    @Override // defpackage.uv5
    public boolean d() {
        return this.e.getLifecycle().b().isAtLeast(Lifecycle$State.STARTED);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5 ds5Var2 = this.e;
        Lifecycle$State lifecycle$StateB = ds5Var2.getLifecycle().b();
        if (lifecycle$StateB == Lifecycle$State.DESTROYED) {
            this.f.removeObserver(this.a);
            return;
        }
        Lifecycle$State lifecycle$State = null;
        while (lifecycle$State != lifecycle$StateB) {
            a(d());
            lifecycle$State = lifecycle$StateB;
            lifecycle$StateB = ds5Var2.getLifecycle().b();
        }
    }
}
