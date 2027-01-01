package defpackage;

import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.library.fragment.MyListBooksFragment;
import com.newleaf.app.android.victor.library.viewmodel.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class at6 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MyListBooksFragment b;

    public /* synthetic */ at6(MyListBooksFragment myListBooksFragment, int i2) {
        this.a = i2;
        this.b = myListBooksFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        MyListBooksFragment myListBooksFragment = this.b;
        switch (i2) {
            case 0:
                ((c) myListBooksFragment.g.getValue()).k(myListBooksFragment.v(), true);
                return Unit.a;
            case 1:
                Fragment fragmentRequireParentFragment = myListBooksFragment.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            default:
                if (myListBooksFragment.isAdded()) {
                    ((c) myListBooksFragment.g.getValue()).k(myListBooksFragment.v(), true);
                }
                return Unit.a;
        }
    }
}
