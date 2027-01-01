package defpackage;

import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f37 implements ve7, ne7 {
    public final /* synthetic */ NewMyListFragment a;

    @Override // defpackage.ve7
    public void a(fr8 fr8Var) {
        NewMyListFragment newMyListFragment = this.a;
        ((e) newMyListFragment.l()).o(true);
        ((e) newMyListFragment.l()).p();
        if (Intrinsics.b(newMyListFragment.k, "200")) {
            ((e) newMyListFragment.l()).q(true);
        } else if (NewMyListFragment.C(newMyListFragment.k)) {
            newMyListFragment.D(true);
        }
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        NewMyListFragment newMyListFragment = this.a;
        if (NewMyListFragment.C(newMyListFragment.k)) {
            newMyListFragment.D(false);
        } else if (Intrinsics.b(newMyListFragment.k, "200")) {
            ((e) newMyListFragment.l()).q(false);
        } else {
            ((e) newMyListFragment.l()).o(false);
        }
    }
}
