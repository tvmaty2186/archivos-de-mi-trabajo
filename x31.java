package defpackage;

import android.view.ViewGroup;
import androidx.transition.Transition;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x31 extends pja {
    public boolean a = false;
    public final ViewGroup b;

    public x31(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // defpackage.pja, defpackage.mja
    public final void a() {
        lu0.z0(this.b, false);
    }

    @Override // defpackage.pja, defpackage.mja
    public final void c() {
        lu0.z0(this.b, true);
    }

    @Override // defpackage.pja, defpackage.mja
    public final void f(Transition transition) {
        if (!this.a) {
            lu0.z0(this.b, false);
        }
        transition.A(this);
    }

    @Override // defpackage.pja, defpackage.mja
    public final void g(Transition transition) {
        lu0.z0(this.b, false);
        this.a = true;
    }
}
