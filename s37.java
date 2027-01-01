package defpackage;

import com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s37 extends x3 {
    public final /* synthetic */ NewMyListSavedFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s37(NewMyListSavedFragment newMyListSavedFragment) {
        super(5, false);
        this.c = newMyListSavedFragment;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        NewMyListSavedFragment newMyListSavedFragment = this.c;
        us6 us6Var = (us6) CollectionsKt.R(i2, ((e) newMyListSavedFragment.g.getValue()).t);
        if ((us6Var instanceof rs6) || (us6Var instanceof ss6)) {
            return 1;
        }
        return newMyListSavedFragment.f2113i;
    }
}
