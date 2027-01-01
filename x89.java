package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.search.SearchViewModel;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class x89 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SearchViewModel b;

    public /* synthetic */ x89(SearchViewModel searchViewModel, int i2) {
        this.a = i2;
        this.b = searchViewModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        SearchViewModel searchViewModel = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                CopyOnWriteArrayList copyOnWriteArrayList = SearchViewModel.A;
                errException.getClass();
                boolean zB = Intrinsics.b(errException.getCode(), "-2");
                mr6 mr6Var = searchViewModel.g;
                if (zB) {
                    mr6Var.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    mr6Var.postValue(UIStatus.STATE_HIDE_LOADING);
                }
                break;
            default:
                CopyOnWriteArrayList copyOnWriteArrayList2 = SearchViewModel.A;
                errException.getClass();
                if (Intrinsics.b(errException.getCode(), "-5")) {
                    rea.g(R.string.search_page_tag_removed_toast);
                    lu0.o();
                    searchViewModel.n();
                } else {
                    searchViewModel.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                }
                break;
        }
        return Unit.a;
    }
}
