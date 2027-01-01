package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t08 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ u08 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t08(u08 u08Var, SameCastDialog sameCastDialog) {
        super(sameCastDialog, 4, R.layout.item_same_cast_view_all);
        this.a = u08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, k49 k49Var) {
        holder.getClass();
        k49Var.getClass();
        super.onBindViewHolder(holder, k49Var);
        ((qd5) holder.getDataBinding()).q.setScaleX(ji1.x() ? -1.0f : 1.0f);
        View view = ((qd5) holder.getDataBinding()).d;
        view.getClass();
        jr0.L(new ft6(this.a, 13, holder, k49Var), view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ViewGroup.LayoutParams layoutParams = ((qd5) holderOnCreateViewHolder.getDataBinding()).d.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = z69.a(144.0f);
        }
        ((qd5) holderOnCreateViewHolder.getDataBinding()).q.setScaleX(ji1.x() ? -1.0f : 1.0f);
        return holderOnCreateViewHolder;
    }
}
