package defpackage;

import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yg2 implements et {
    public final /* synthetic */ zq8 a;

    public yg2(zq8 zq8Var) {
        this.a = zq8Var;
    }

    @Override // defpackage.et
    public final void a(AppBarLayout appBarLayout, int i2) {
        boolean z = i2 >= 0;
        boolean z2 = appBarLayout.getTotalScrollRange() + i2 <= 0;
        zq8 zq8Var = this.a;
        zq8Var.g = z;
        zq8Var.f4758h = z2;
    }
}
