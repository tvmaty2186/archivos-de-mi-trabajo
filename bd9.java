package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bd9 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ SeriesBookFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd9(SeriesBookFragment seriesBookFragment, FragmentActivity fragmentActivity) {
        super(fragmentActivity, 4, R.layout.foot_view_no_more_data_layout);
        this.a = seriesBookFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        if (!this.a.z()) {
            return holderOnCreateViewHolder;
        }
        int iA = z69.a(16.0f);
        ((sv3) holderOnCreateViewHolder.getDataBinding()).q.setPadding(((sv3) holderOnCreateViewHolder.getDataBinding()).q.getPaddingLeft(), iA, ((sv3) holderOnCreateViewHolder.getDataBinding()).q.getPaddingRight(), iA);
        return holderOnCreateViewHolder;
    }
}
