package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchTagItem;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.search.e;
import defpackage.b46;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.sr5;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v79 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SearchActivity b;

    public /* synthetic */ v79(SearchActivity searchActivity, int i2) {
        this.a = i2;
        this.b = searchActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        final SearchActivity searchActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = SearchActivity.J;
                SearchViewModel searchViewModel = (SearchViewModel) searchActivity.D();
                SearchViewModel.SearchAction searchAction = SearchViewModel.SearchAction.SEARCH_BAR_CLICK;
                Object value = ((SearchViewModel) searchActivity.D()).l.getValue();
                value.getClass();
                SearchViewModel.r(searchViewModel, searchAction, null, (SearchViewModel.PageType) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ((SearchViewModel) searchActivity.D()).y, 131066);
                return Unit.a;
            case 1:
                int i4 = SearchActivity.J;
                ((SearchViewModel) searchActivity.D()).q(SearchViewModel.SearchAction.CANCEL_INPUT);
                ((ja) searchActivity.C()).q.setText("");
                ((ja) searchActivity.C()).q.setHint(ji1.o(R.string.search_page_input_default));
                ((SearchViewModel) searchActivity.D()).p = "";
                return Unit.a;
            case 2:
                int i5 = SearchActivity.J;
                final wh1 wh1Var = new wh1(searchActivity);
                wh1Var.l = ji1.o(R.string.delete_all_tips);
                wh1Var.k = searchActivity.getString(R.string.cancel);
                wh1Var.j = searchActivity.getString(R.string.confirm);
                wh1Var.s = false;
                View view = wh1Var.n;
                if (view != null) {
                    view.setVisibility(8);
                }
                wh1Var.f4495h = new vh1() { // from class: com.newleaf.app.android.victor.search.d
                    @Override // defpackage.vh1
                    public final void a() {
                        int i6 = SearchActivity.J;
                        sr5 sr5VarA = androidx.lifecycle.b.a(wh1Var);
                        pa2 pa2Var = ow2.a;
                        ki1.C(sr5VarA, b46.a, null, new SearchActivity$showDeleteDialog$1$1$1(searchActivity, null), 2);
                    }
                };
                wh1Var.show();
                return Unit.a;
            case 3:
                int i6 = SearchActivity.J;
                if (((SearchViewModel) searchActivity.D()).l.getValue() != SearchViewModel.PageType.DEFAULT) {
                    ((SearchViewModel) searchActivity.D()).q(SearchViewModel.SearchAction.CANCEL_INPUT);
                    ((ja) searchActivity.C()).q.setText("");
                } else {
                    searchActivity.finish();
                }
                return Unit.a;
            case 4:
                int i7 = SearchActivity.J;
                SearchViewModel.PageType pageType = (SearchViewModel.PageType) ((SearchViewModel) searchActivity.D()).l.getValue();
                int i8 = pageType == null ? -1 : e.$EnumSwitchMapping$0[pageType.ordinal()];
                if (i8 == -1 || i8 == 1) {
                    ((SearchViewModel) searchActivity.D()).n();
                } else if (i8 == 2) {
                    SearchTagItem searchTagItem = ((SearchViewModel) searchActivity.D()).m;
                    if (searchTagItem != null) {
                        ((SearchViewModel) searchActivity.D()).p(searchTagItem);
                    }
                } else if (i8 == 3 || i8 == 4) {
                    ((SearchViewModel) searchActivity.D()).m(((SearchViewModel) searchActivity.D()).n, true, false);
                } else {
                    if (i8 != 5) {
                        l2c.g();
                        return null;
                    }
                    ((SearchViewModel) searchActivity.D()).m(((SearchViewModel) searchActivity.D()).n, true, true);
                }
                return Unit.a;
            default:
                int i9 = SearchActivity.J;
                return new e89(searchActivity);
        }
    }
}
