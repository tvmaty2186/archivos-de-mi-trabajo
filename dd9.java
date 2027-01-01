package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dd9 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ SeriesBookFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd9(SeriesBookFragment seriesBookFragment, FragmentActivity fragmentActivity) {
        super(fragmentActivity, 0, R.layout.item_series_vote);
        this.a = seriesBookFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VoteNextSeasonBean voteNextSeasonBean) {
        holder.getClass();
        voteNextSeasonBean.getClass();
        fe5 fe5Var = (fe5) holder.getDataBinding();
        SeriesBookFragment seriesBookFragment = this.a;
        seriesBookFragment.A("voting_show", null);
        fe5Var.q.setData(voteNextSeasonBean);
        goa.n(new qv7(seriesBookFragment, voteNextSeasonBean, fe5Var), fe5Var.q);
    }
}
