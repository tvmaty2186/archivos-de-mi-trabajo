package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tu2 extends b {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu2(int i2, ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_hall_rank_type_small_layout, cVar, false);
        this.c = i2;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: b */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        holder.getDataBinding().u(6, Integer.valueOf(getPosition(holder)));
        w7b dataBinding = holder.getDataBinding();
        m95 m95Var = dataBinding instanceof m95 ? (m95) dataBinding : null;
        if (m95Var != null) {
            m95Var.t.getClass();
            hallBookBean.getBook_title();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        RoundImageView roundImageView;
        ViewGroup.LayoutParams layoutParams;
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
        m95 m95Var = dataBinding instanceof m95 ? (m95) dataBinding : null;
        if (m95Var != null && (roundImageView = m95Var.r) != null && (layoutParams = roundImageView.getLayoutParams()) != null) {
            layoutParams.width = z69.a(108.0f);
            layoutParams.height = this.c;
        }
        return holderOnCreateViewHolder;
    }
}
