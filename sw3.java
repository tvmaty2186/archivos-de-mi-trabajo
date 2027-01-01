package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sw3 extends cc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sw3(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.cc7
    public final void onChanged(dc7 dc7Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a.c((a) obj, (ObservableArrayList) dc7Var);
                break;
            case 1:
                NewMyListWatchListFragment newMyListWatchListFragment = (NewMyListWatchListFragment) obj;
                newMyListWatchListFragment.f2115i.clear();
                ExecutorService executorService = od8.a;
                od8.d(PvPage.WatchList, 0, 6);
                newMyListWatchListFragment.y();
                break;
            default:
                lo8.d((lo8) obj, (ObservableArrayList) dc7Var);
                break;
        }
    }

    @Override // defpackage.cc7
    public final void onItemRangeChanged(dc7 dc7Var, int i2, int i3) {
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                a.b((a) obj, (ObservableArrayList) dc7Var, i2, i3);
                break;
            case 1:
                ((NewMyListWatchListFragment) obj).y();
                break;
            default:
                lo8.b((lo8) obj, (ObservableArrayList) dc7Var, i2, i3);
                break;
        }
    }

    @Override // defpackage.cc7
    public final void onItemRangeInserted(dc7 dc7Var, int i2, int i3) {
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                a.b((a) obj, (ObservableArrayList) dc7Var, i2, i3);
                break;
            case 1:
                ((NewMyListWatchListFragment) obj).y();
                break;
            default:
                lo8.b((lo8) obj, (ObservableArrayList) dc7Var, i2, i3);
                break;
        }
    }

    @Override // defpackage.cc7
    public final void onItemRangeMoved(dc7 dc7Var, int i2, int i3, int i4) {
        int i5 = this.a;
        Object obj = this.b;
        switch (i5) {
            case 0:
                a.c((a) obj, (ObservableArrayList) dc7Var);
                break;
            case 1:
                ((NewMyListWatchListFragment) obj).y();
                break;
            default:
                lo8.d((lo8) obj, (ObservableArrayList) dc7Var);
                break;
        }
    }

    @Override // defpackage.cc7
    public final void onItemRangeRemoved(dc7 dc7Var, int i2, int i3) {
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                a.c((a) obj, (ObservableArrayList) dc7Var);
                break;
            case 1:
                ((NewMyListWatchListFragment) obj).y();
                break;
            default:
                lo8.d((lo8) obj, (ObservableArrayList) dc7Var);
                break;
        }
    }
}
