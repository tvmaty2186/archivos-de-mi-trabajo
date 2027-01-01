package defpackage;

import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.search.e;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w79 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SearchActivity b;

    public /* synthetic */ w79(SearchActivity searchActivity, int i2) {
        this.a = i2;
        this.b = searchActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        SearchActivity searchActivity = this.b;
        switch (i2) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int i3 = SearchActivity.J;
                if (((SearchViewModel) searchActivity.D()).p.length() > 0 && !String.valueOf(charSequence).equals(((SearchViewModel) searchActivity.D()).p)) {
                    ((SearchViewModel) searchActivity.D()).p = "";
                    ((ja) searchActivity.C()).q.setHint(ji1.o(R.string.search_page_input_default));
                }
                return Unit.a;
            case 1:
                vd7 vd7Var = (vd7) obj;
                int i4 = SearchActivity.J;
                vd7Var.getClass();
                if (((SearchViewModel) searchActivity.D()).l.getValue() != SearchViewModel.PageType.DEFAULT) {
                    ((SearchViewModel) searchActivity.D()).q(SearchViewModel.SearchAction.CANCEL_INPUT);
                    ((ja) searchActivity.C()).q.setText("");
                } else {
                    vd7Var.f(false);
                    searchActivity.getOnBackPressedDispatcher().d();
                    vd7Var.f(true);
                }
                return Unit.a;
            case 2:
                String str = (String) obj;
                int i5 = SearchActivity.J;
                str.getClass();
                if (str.length() == 0) {
                    ImageView imageView = ((ja) searchActivity.C()).r;
                    imageView.getClass();
                    imageView.setVisibility(4);
                    searchActivity.I = true;
                    ((SearchViewModel) searchActivity.D()).n();
                    ((ja) searchActivity.C()).u.stopScroll();
                    ((ja) searchActivity.C()).u.scrollToPosition(0);
                } else {
                    SearchViewModel searchViewModel = (SearchViewModel) searchActivity.D();
                    CopyOnWriteArrayList copyOnWriteArrayList = SearchViewModel.A;
                    searchViewModel.o(str, true, false);
                    ImageView imageView2 = ((ja) searchActivity.C()).r;
                    imageView2.getClass();
                    imageView2.setVisibility(0);
                }
                return Unit.a;
            case 3:
                if (searchActivity.I) {
                    searchActivity.I = false;
                    ((ja) searchActivity.C()).u.stopScroll();
                    ((ja) searchActivity.C()).u.scrollToPosition(0);
                }
                return Unit.a;
            case 4:
                UIStatus uIStatus = (UIStatus) obj;
                int i6 = SearchActivity.J;
                int i7 = uIStatus != null ? e.$EnumSwitchMapping$1[uIStatus.ordinal()] : -1;
                if (i7 == 1) {
                    ((ja) searchActivity.C()).v.A(true);
                } else if (i7 == 2) {
                    ((ja) searchActivity.C()).v.r(true);
                } else if (i7 != 3) {
                    Unit unit = Unit.a;
                } else {
                    ((ja) searchActivity.C()).v.r(true);
                    ((ja) searchActivity.C()).v.A(false);
                }
                return Unit.a;
            default:
                SearchViewModel.PageType pageType = (SearchViewModel.PageType) obj;
                int i8 = SearchActivity.J;
                int i9 = pageType == null ? -1 : e.$EnumSwitchMapping$0[pageType.ordinal()];
                if (i9 == -1 || i9 == 1 || i9 == 2) {
                    ((ja) searchActivity.C()).v.A(false);
                } else {
                    if (i9 != 3 && i9 != 4 && i9 != 5) {
                        l2c.g();
                        return null;
                    }
                    ((ja) searchActivity.C()).v.A(true);
                }
                return Unit.a;
        }
    }
}
