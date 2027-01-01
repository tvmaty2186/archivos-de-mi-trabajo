package com.newleaf.app.android.victor.search;

import defpackage.ja;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.sr5;
import defpackage.u82;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SearchActivity b;

    public /* synthetic */ a(SearchActivity searchActivity, int i2) {
        this.a = i2;
        this.b = searchActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        SearchActivity searchActivity = this.b;
        switch (i2) {
            case 0:
                SearchTagItem searchTagItem = (SearchTagItem) obj;
                int i3 = SearchActivity.J;
                searchTagItem.getClass();
                SearchViewModel searchViewModel = (SearchViewModel) searchActivity.D();
                SearchViewModel.SearchAction searchAction = SearchViewModel.SearchAction.TAG_CLICK;
                Object value = ((SearchViewModel) searchActivity.D()).l.getValue();
                value.getClass();
                SearchViewModel.PageType pageType = (SearchViewModel.PageType) value;
                String tagName = searchTagItem.getTagName();
                int position = searchTagItem.getPosition();
                SearchViewModel.r(searchViewModel, searchAction, null, pageType, searchTagItem.getTagName(), null, ((SearchViewModel) searchActivity.D()).q, ((SearchViewModel) searchActivity.D()).r, null, null, null, tagName, Integer.valueOf(position), null, null, null, null, null, ((SearchViewModel) searchActivity.D()).y, 127890);
                ((SearchViewModel) searchActivity.D()).p(searchTagItem);
                ((ja) searchActivity.C()).q.setText(searchTagItem.getTagName());
                ((ja) searchActivity.C()).q.clearFocus();
                ki1.C(androidx.lifecycle.b.a(searchActivity), u82.b, null, new SearchActivity$initListView$4$2$1(searchTagItem, null), 2);
                break;
            default:
                String str = (String) obj;
                int i4 = SearchActivity.J;
                str.getClass();
                ((SearchViewModel) searchActivity.D()).o(str, true, true);
                ((ja) searchActivity.C()).q.setText(str);
                ((ja) searchActivity.C()).q.clearFocus();
                sr5 sr5VarA = androidx.lifecycle.b.a(searchActivity);
                pa2 pa2Var = ow2.a;
                ki1.C(sr5VarA, u82.b, null, new SearchActivity$initSearchHistory$1$4$1$1(str, null), 2);
                break;
        }
        return Unit.a;
    }
}
