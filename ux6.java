package defpackage;

import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ux6 extends hh6 {
    @Override // defpackage.hh6, android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        qh6 qh6VarA = a(i2, i3, i4, charSequence);
        hy6 hy6Var = new hy6(this.a, this, qh6VarA);
        qh6VarA.o = hy6Var;
        hy6Var.setHeaderTitle(qh6VarA.e);
        return hy6Var;
    }
}
