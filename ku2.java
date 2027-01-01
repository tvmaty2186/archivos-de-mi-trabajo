package defpackage;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallRankDetail;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ku2 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ lu2 a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ BaseRecyclerViewRootViewHolder c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku2(lu2 lu2Var, RecyclerView recyclerView, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ds5 ds5Var) {
        super(ds5Var, R.layout.item_hall_trend_rank_tab_layout);
        this.a = lu2Var;
        this.b = recyclerView;
        this.c = baseRecyclerViewRootViewHolder;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, HallRankDetail hallRankDetail) {
        baseRecyclerViewRootViewHolder.getClass();
        hallRankDetail.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, hallRankDetail);
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_tab);
        String title = hallRankDetail.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        boolean zIsSelect = hallRankDetail.isSelect();
        lu2 lu2Var = this.a;
        lu2.a(lu2Var, textView, zIsSelect);
        baseRecyclerViewRootViewHolder.itemView.setOnClickListener(new ju2(baseRecyclerViewRootViewHolder, this.b, lu2Var, this.c));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
        HallRankDetail hallRankDetail = (HallRankDetail) obj;
        baseRecyclerViewRootViewHolder.getClass();
        hallRankDetail.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(baseRecyclerViewRootViewHolder, hallRankDetail, list);
            return;
        }
        lu2.a(this.a, (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_tab), hallRankDetail.isSelect());
    }
}
