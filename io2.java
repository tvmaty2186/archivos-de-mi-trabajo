package defpackage;

import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryBookListFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class io2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverCategoryBookListFragmentV2 b;

    public /* synthetic */ io2(DiscoverCategoryBookListFragmentV2 discoverCategoryBookListFragmentV2, int i2) {
        this.a = i2;
        this.b = discoverCategoryBookListFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DiscoverCategoryBookListFragmentV2 discoverCategoryBookListFragmentV2 = this.b;
        switch (i2) {
            case 0:
                Fragment fragmentRequireParentFragment = discoverCategoryBookListFragmentV2.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                ebb viewModelStore = fragmentRequireParentFragment.getViewModelStore();
                bbb defaultViewModelProviderFactory = fragmentRequireParentFragment.getDefaultViewModelProviderFactory();
                cw1 defaultViewModelCreationExtras = fragmentRequireParentFragment.getDefaultViewModelCreationExtras();
                viewModelStore.getClass();
                defaultViewModelProviderFactory.getClass();
                defaultViewModelCreationExtras.getClass();
                pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
                c81 c81VarA = wq8.a(b.class);
                String qualifiedName = c81VarA.getQualifiedName();
                if (qualifiedName != null) {
                    return (b) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
                }
                zg0.p("Local and anonymous classes can not be ViewModels");
                return null;
            default:
                fh4 parentFragment = discoverCategoryBookListFragmentV2.getParentFragment();
                jo2 jo2Var = parentFragment instanceof jo2 ? (jo2) parentFragment : null;
                if (jo2Var != null) {
                    DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) jo2Var;
                    List list = (List) ((b) discoverCategoryFragmentV2.l()).E.getValue();
                    if (list == null || !(!list.isEmpty())) {
                        discoverCategoryFragmentV2.s = false;
                        discoverCategoryFragmentV2.u = false;
                        if (discoverCategoryFragmentV2.t) {
                            discoverCategoryFragmentV2.O().x().setVisibility(4);
                        }
                        DiscoverCategoryFragmentV2.Q(discoverCategoryFragmentV2, null, 1);
                    } else {
                        b.H((b) discoverCategoryFragmentV2.l(), null, null, 7);
                    }
                }
                return Unit.a;
        }
    }
}
