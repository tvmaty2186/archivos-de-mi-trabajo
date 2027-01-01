package defpackage;

import android.view.WindowInsets;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class atb extends ctb {
    public final WindowInsets.Builder c;

    public atb(@NonNull ktb ktbVar) {
        super(ktbVar);
        WindowInsets windowInsetsG = ktbVar.g();
        this.c = windowInsetsG != null ? tn0.d(windowInsetsG) : tn0.c();
    }

    @Override // defpackage.ctb
    @NonNull
    public ktb b() {
        a();
        ktb ktbVarH = ktb.h(this.c.build(), null);
        ktbVarH.a.q(this.b);
        return ktbVarH;
    }

    @Override // defpackage.ctb
    public void d(@NonNull wy4 wy4Var) {
        this.c.setMandatorySystemGestureInsets(wy4Var.d());
    }

    @Override // defpackage.ctb
    public void e(@NonNull wy4 wy4Var) {
        this.c.setStableInsets(wy4Var.d());
    }

    @Override // defpackage.ctb
    public void f(@NonNull wy4 wy4Var) {
        this.c.setSystemGestureInsets(wy4Var.d());
    }

    @Override // defpackage.ctb
    public void g(@NonNull wy4 wy4Var) {
        this.c.setSystemWindowInsets(wy4Var.d());
    }

    @Override // defpackage.ctb
    public void h(@NonNull wy4 wy4Var) {
        this.c.setTappableElementInsets(wy4Var.d());
    }

    public atb() {
        this.c = tn0.c();
    }
}
