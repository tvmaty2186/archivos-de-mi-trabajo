package defpackage;

import android.view.View;
import com.google.android.material.navigation.NavigationView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class iy6 implements k13 {
    public final /* synthetic */ NavigationView a;

    public iy6(NavigationView navigationView) {
        this.a = navigationView;
    }

    @Override // defpackage.k13
    public final void a(View view) {
        NavigationView navigationView = this.a;
        if (view == navigationView) {
            i93 i93Var = navigationView.u;
            Objects.requireNonNull(i93Var);
            view.post(new zo6(i93Var, 6));
        }
    }

    @Override // defpackage.k13
    public final void b(View view) {
        NavigationView navigationView = this.a;
        if (view == navigationView) {
            i93 i93Var = navigationView.u;
            p86 p86Var = (p86) i93Var.b;
            if (p86Var != null) {
                p86Var.c((View) i93Var.d);
            }
            if (!navigationView.q || navigationView.p == 0) {
                return;
            }
            navigationView.p = 0;
            navigationView.h(navigationView.getWidth(), navigationView.getHeight());
        }
    }

    @Override // defpackage.k13
    public final void c(int i2) {
    }

    @Override // defpackage.k13
    public final void d(View view, float f) {
    }
}
