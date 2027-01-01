package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eo4 implements co4 {
    public final /* synthetic */ go4 a;

    public eo4(go4 go4Var) {
        this.a = go4Var;
    }

    @Override // defpackage.co4
    public final void C() {
        go4 go4Var = this.a;
        if (go4Var.j.getParent() == null) {
            go4Var.b.addView(go4Var.j, 0, new ViewGroup.LayoutParams(-2, -2));
        }
        go4Var.d.C();
    }

    @Override // defpackage.co4
    public final void t() {
        this.a.d.t();
    }

    @Override // defpackage.co4
    public final void x(float f, boolean z) {
        this.a.d.x(f, z);
    }
}
