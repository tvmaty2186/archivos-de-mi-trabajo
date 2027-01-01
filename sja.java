package defpackage;

import androidx.transition.Transition;
import androidx.transition.TransitionSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sja extends pja {
    public final /* synthetic */ int a;
    public Transition b;

    public /* synthetic */ sja(Transition transition, int i2) {
        this.a = i2;
        this.b = transition;
    }

    @Override // defpackage.pja, defpackage.mja
    public void e(Transition transition) {
        switch (this.a) {
            case 1:
                TransitionSet transitionSet = (TransitionSet) this.b;
                if (!transitionSet.I) {
                    transitionSet.L();
                    transitionSet.I = true;
                }
                break;
        }
    }

    @Override // defpackage.pja, defpackage.mja
    public void f(Transition transition) {
        switch (this.a) {
            case 1:
                TransitionSet transitionSet = (TransitionSet) this.b;
                int i2 = transitionSet.H - 1;
                transitionSet.H = i2;
                if (i2 == 0) {
                    transitionSet.I = false;
                    transitionSet.m();
                }
                transition.A(this);
                break;
            case 2:
                this.b.D();
                transition.A(this);
                break;
        }
    }

    @Override // defpackage.pja, defpackage.mja
    public void g(Transition transition) {
        switch (this.a) {
            case 0:
                TransitionSet transitionSet = (TransitionSet) this.b;
                transitionSet.F.remove(transition);
                if (!transitionSet.s()) {
                    transitionSet.x(transitionSet, gha.d, false);
                    transitionSet.r = true;
                    transitionSet.x(transitionSet, gha.c, false);
                }
                break;
        }
    }

    public /* synthetic */ sja() {
        this.a = 1;
    }
}
