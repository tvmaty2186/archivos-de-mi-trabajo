package defpackage;

import android.widget.TextView;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.SimpleOnListChangedCallback;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kt extends SimpleOnListChangedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kt(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.SimpleOnListChangedCallback, defpackage.cc7
    public final void onChanged(dc7 dc7Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ObservableArrayList observableArrayList = (ObservableArrayList) dc7Var;
                observableArrayList.getClass();
                int i3 = AppChannelActivity.L;
                TextView textView = ((m6) ((AppChannelActivity) obj).C()).T;
                textView.getClass();
                textView.setVisibility(observableArrayList.size() > 0 ? 0 : 8);
                break;
            default:
                ((ObservableArrayList) dc7Var).getClass();
                SeriesBookFragment.v((SeriesBookFragment) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.SimpleOnListChangedCallback, defpackage.cc7
    public void onItemRangeInserted(dc7 dc7Var, int i2, int i3) {
        switch (this.a) {
            case 1:
                ((ObservableArrayList) dc7Var).getClass();
                SeriesBookFragment.v((SeriesBookFragment) this.b);
                break;
            default:
                super.onItemRangeInserted(dc7Var, i2, i3);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.SimpleOnListChangedCallback, defpackage.cc7
    public void onItemRangeRemoved(dc7 dc7Var, int i2, int i3) {
        switch (this.a) {
            case 1:
                ((ObservableArrayList) dc7Var).getClass();
                SeriesBookFragment.v((SeriesBookFragment) this.b);
                break;
            default:
                super.onItemRangeRemoved(dc7Var, i2, i3);
                break;
        }
    }
}
