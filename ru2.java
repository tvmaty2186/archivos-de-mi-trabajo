package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ru2 extends b {
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: b */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        if (holder.getDataBinding() instanceof k95) {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            TextView textView = ((k95) dataBinding).u;
            textView.getClass();
            lb0.a0(textView, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        if (holderOnCreateViewHolder.getDataBinding() instanceof k95) {
            w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
            dataBinding.getClass();
            ViewGroup.LayoutParams layoutParams = ((k95) dataBinding).r.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = z69.a(105.0f);
                layoutParams.height = z69.a(140.0f);
            }
        }
        return holderOnCreateViewHolder;
    }
}
