package defpackage;

import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchTagItem;
import com.newleaf.app.android.victor.search.SearchViewModel;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e89 extends x3 {
    public final /* synthetic */ SearchActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e89(SearchActivity searchActivity) {
        super(5, false);
        this.c = searchActivity;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        int i3 = SearchActivity.J;
        SearchActivity searchActivity = this.c;
        if (((SearchViewModel) searchActivity.D()).k.isEmpty()) {
            return 1;
        }
        Object objR = CollectionsKt.R(i2, ((SearchViewModel) searchActivity.D()).k);
        return ((objR instanceof j89) || (objR instanceof g89) || (objR instanceof f89) || (objR instanceof i89) || !(objR instanceof SearchTagItem)) ? 2 : 1;
    }
}
