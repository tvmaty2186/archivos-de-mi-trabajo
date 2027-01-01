package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ntb extends rv {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WindowInsetsController f3756i;
    public final qp9 j;
    public final Window k;

    public ntb(Window window, qp9 qp9Var) {
        this(window.getInsetsController(), qp9Var);
        this.k = window;
    }

    @Override // defpackage.rv
    public final void R(int i2) {
        if ((i2 & 8) != 0) {
            ((aa4) this.j.a).i();
        }
        this.f3756i.hide(i2 & (-9));
    }

    @Override // defpackage.rv
    public final boolean T() {
        this.f3756i.setSystemBarsAppearance(0, 0);
        return (this.f3756i.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // defpackage.rv
    public final void j0(boolean z) {
        Window window = this.k;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f3756i.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f3756i.setSystemBarsAppearance(0, 16);
    }

    @Override // defpackage.rv
    public final void k0(boolean z) {
        Window window = this.k;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f3756i.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f3756i.setSystemBarsAppearance(0, 8);
    }

    @Override // defpackage.rv
    public final void m0() {
        this.f3756i.setSystemBarsBehavior(2);
    }

    @Override // defpackage.rv
    public final void n0(int i2) {
        if ((i2 & 8) != 0) {
            ((aa4) this.j.a).p();
        }
        this.f3756i.show(i2 & (-9));
    }

    public ntb(WindowInsetsController windowInsetsController, qp9 qp9Var) {
        this.f3756i = windowInsetsController;
        this.j = qp9Var;
    }
}
