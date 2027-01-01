package com.newleaf.app.android.victor.search;

import androidx.recyclerview.widget.RecyclerView;
import defpackage.ja;
import defpackage.rp8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g extends rp8 {
    public final /* synthetic */ SearchActivity a;

    public g(SearchActivity searchActivity) {
        this.a = searchActivity;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        if (i2 == 1) {
            int i3 = SearchActivity.J;
            SearchActivity searchActivity = this.a;
            if (((ja) searchActivity.C()).q.isFocused()) {
                ((ja) searchActivity.C()).q.clearFocus();
                ((SearchViewModel) searchActivity.D()).q(SearchViewModel.SearchAction.SCROLL_SCREEN);
            }
        }
    }
}
