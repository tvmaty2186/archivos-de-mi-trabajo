package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.store.ViewAllHolderBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class aq0 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ rp0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq0(ds5 ds5Var, rp0 rp0Var) {
        super(ds5Var, 0, R.layout.item_layout_novel_recharge_panel_view_all);
        this.a = rp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ViewAllHolderBean viewAllHolderBean) {
        holder.getClass();
        viewAllHolderBean.getClass();
        ea5 ea5Var = (ea5) holder.getDataBinding();
        ea5Var.q.setText(viewAllHolderBean.getText());
        goa.n(new qd0(this.a, 9), ea5Var.d);
    }
}
