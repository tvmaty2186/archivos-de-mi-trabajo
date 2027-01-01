package defpackage;

import android.view.View;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l89 implements afb, ud7 {
    public final /* synthetic */ SearchView a;

    public /* synthetic */ l89(SearchView searchView) {
        this.a = searchView;
    }

    @Override // defpackage.afb
    public ktb r(View view, ktb ktbVar, cw5 cw5Var) {
        MaterialToolbar materialToolbar = this.a.g;
        boolean zY = f94.y(materialToolbar);
        materialToolbar.setPadding(ktbVar.b() + (zY ? cw5Var.c : cw5Var.a), cw5Var.b, ktbVar.c() + (zY ? cw5Var.a : cw5Var.c), cw5Var.d);
        return ktbVar;
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        SearchView.e(this.a, ktbVar);
        return ktbVar;
    }
}
