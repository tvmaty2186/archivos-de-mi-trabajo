package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qu2 extends b {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu2(int i2, ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_hall_base_type_small_layout, cVar, true);
        this.c = i2;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: b */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        w7b dataBinding = holder.getDataBinding();
        d95 d95Var = dataBinding instanceof d95 ? (d95) dataBinding : null;
        if (d95Var != null) {
            TextView textView = d95Var.u;
            textView.getClass();
            lb0.a0(textView, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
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
        d95 d95Var = dataBinding instanceof d95 ? (d95) dataBinding : null;
        if (d95Var != null && (roundImageView = d95Var.r) != null && (layoutParams = roundImageView.getLayoutParams()) != null) {
            layoutParams.width = z69.a(108.0f);
            layoutParams.height = this.c;
        }
        return holderOnCreateViewHolder;
    }
}
