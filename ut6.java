package defpackage;

import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ut6 extends x3 {
    public final /* synthetic */ MyListFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut6(MyListFragment myListFragment) {
        super(5, false);
        this.c = myListFragment;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        MyListFragment myListFragment = this.c;
        if (((d) myListFragment.l()).n.isEmpty()) {
            return myListFragment.f2107i;
        }
        us6 us6Var = (us6) CollectionsKt.R(i2, ((d) myListFragment.l()).n);
        if (us6Var instanceof ts6) {
            return myListFragment.f2107i;
        }
        if (us6Var instanceof qs6) {
            return myListFragment.f2107i;
        }
        if ((us6Var instanceof rs6) || (us6Var instanceof ss6)) {
            return 1;
        }
        return myListFragment.f2107i;
    }
}
