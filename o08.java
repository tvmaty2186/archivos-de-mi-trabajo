package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o08 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ p08 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o08(p08 p08Var, SameCastDialog sameCastDialog) {
        super(sameCastDialog, 4, R.layout.item_same_cast_view_all_v2);
        this.a = p08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, k49 k49Var) {
        holder.getClass();
        k49Var.getClass();
        super.onBindViewHolder(holder, k49Var);
        View view = ((rd5) holder.getDataBinding()).d;
        view.getClass();
        jr0.L(new ft6(this.a, 11, holder, k49Var), view);
    }
}
