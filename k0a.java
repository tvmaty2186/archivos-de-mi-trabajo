package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class k0a extends hh6 implements SubMenu {
    public final qh6 A;
    public final hh6 z;

    public k0a(Context context, hh6 hh6Var, qh6 qh6Var) {
        super(context);
        this.z = hh6Var;
        this.A = qh6Var;
    }

    @Override // defpackage.hh6
    public final boolean e(qh6 qh6Var) {
        return this.z.e(qh6Var);
    }

    @Override // defpackage.hh6
    public final boolean f(hh6 hh6Var, MenuItem menuItem) {
        return super.f(hh6Var, menuItem) || this.z.f(hh6Var, menuItem);
    }

    @Override // defpackage.hh6
    public final boolean g(qh6 qh6Var) {
        return this.z.g(qh6Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.hh6
    public final String k() {
        qh6 qh6Var = this.A;
        int i2 = qh6Var != null ? qh6Var.a : 0;
        if (i2 == 0) {
            return null;
        }
        return dv9.h("android:menu:actionviewstates:", i2);
    }

    @Override // defpackage.hh6
    public final hh6 l() {
        return this.z.l();
    }

    @Override // defpackage.hh6
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.hh6
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.hh6
    public final boolean p() {
        return this.z.p();
    }

    @Override // defpackage.hh6, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        y(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        y(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        y(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.hh6, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // defpackage.hh6
    public final void x(fh6 fh6Var) {
        throw null;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i2) {
        this.A.setIcon(i2);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i2) {
        y(0, null, i2, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i2) {
        y(i2, null, 0, null, null);
        return this;
    }
}
