package defpackage;

import com.newleaf.app.android.victor.hall.category.CategoryFilterFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t11 implements ne7, ve7 {
    public final /* synthetic */ CategoryFilterFragment a;

    @Override // defpackage.ve7
    public void a(fr8 fr8Var) {
        this.a.v().n(false);
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        CategoryFilterFragment categoryFilterFragment = this.a;
        yt9 yt9Var = categoryFilterFragment.v().t;
        if (yt9Var == null || !yt9Var.isActive()) {
            categoryFilterFragment.v().m();
        }
    }
}
