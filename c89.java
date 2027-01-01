package defpackage;

import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.database.SearchHistoryEntity;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.search.a;
import com.newleaf.app.android.victor.search.c;
import com.newleaf.app.android.victor.search.view.SearchHistoryFlowLayout;
import com.newleaf.app.android.victor.search.view.SearchHistoryItemView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c89 extends w89 {
    public final /* synthetic */ SearchActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c89(SearchActivity searchActivity) {
        super(searchActivity, R.layout.item_search_history, null);
        this.b = searchActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w89, com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, h89 h89Var) {
        holder.getClass();
        h89Var.getClass();
        super.onBindViewHolder(holder, (Object) h89Var);
        int i2 = SearchActivity.J;
        final vd5 vd5Var = (vd5) holder.getDataBinding();
        SearchHistoryFlowLayout searchHistoryFlowLayout = vd5Var.t;
        searchHistoryFlowLayout.removeAllViews();
        final SearchActivity searchActivity = this.b;
        SearchActivity.O(vd5Var, ((SearchViewModel) searchActivity.D()).x);
        final int i3 = 0;
        goa.n(new Function0() { // from class: x79
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                vd5 vd5Var2 = vd5Var;
                SearchActivity searchActivity2 = searchActivity;
                switch (i4) {
                    case 0:
                        int i5 = SearchActivity.J;
                        ((SearchViewModel) searchActivity2.D()).x = true;
                        SearchActivity.O(vd5Var2, true);
                        SearchViewModel.r((SearchViewModel) searchActivity2.D(), SearchViewModel.SearchAction.HISTORY_BIN_CLICK, null, (SearchViewModel.PageType) ((SearchViewModel) searchActivity2.D()).l.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, ((SearchViewModel) searchActivity2.D()).y, 131066);
                        break;
                    default:
                        int i6 = SearchActivity.J;
                        ((SearchViewModel) searchActivity2.D()).x = false;
                        SearchActivity.O(vd5Var2, false);
                        break;
                }
                return Unit.a;
            }
        }, vd5Var.s);
        goa.n(new v79(searchActivity, 2), vd5Var.r);
        final int i4 = 1;
        goa.n(new Function0() { // from class: x79
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                vd5 vd5Var2 = vd5Var;
                SearchActivity searchActivity2 = searchActivity;
                switch (i5) {
                    case 0:
                        int i6 = SearchActivity.J;
                        ((SearchViewModel) searchActivity2.D()).x = true;
                        SearchActivity.O(vd5Var2, true);
                        SearchViewModel.r((SearchViewModel) searchActivity2.D(), SearchViewModel.SearchAction.HISTORY_BIN_CLICK, null, (SearchViewModel.PageType) ((SearchViewModel) searchActivity2.D()).l.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, ((SearchViewModel) searchActivity2.D()).y, 131066);
                        break;
                    default:
                        int i7 = SearchActivity.J;
                        ((SearchViewModel) searchActivity2.D()).x = false;
                        SearchActivity.O(vd5Var2, false);
                        break;
                }
                return Unit.a;
            }
        }, vd5Var.q);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, goa.e(30.0f));
        ArrayList arrayList = h89Var.a;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            SearchHistoryItemView searchHistoryItemView = new SearchHistoryItemView(searchActivity, null, 6, i3);
            searchHistoryItemView.setName(((SearchHistoryEntity) obj).getSearchKey());
            searchHistoryItemView.setMangerModel(((SearchViewModel) searchActivity.D()).x);
            a aVar = new a(searchActivity, i4);
            c cVar = new c(searchActivity, vd5Var);
            goa.n(new qv7(23, searchHistoryItemView, aVar), searchHistoryItemView.mBinding.b);
            goa.n(new qv7(24, searchHistoryItemView, cVar), searchHistoryItemView.mBinding.a);
            searchHistoryFlowLayout.addView(searchHistoryItemView, layoutParams);
        }
        searchHistoryFlowLayout.addView(searchHistoryFlowLayout.f);
    }
}
