package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gu2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu2(ds5 ds5Var, int i2) {
        super(ds5Var, 4, R.layout.item_layout_check_more);
        this.a = i2;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, xf4 xf4Var) {
        holder.getClass();
        xf4Var.getClass();
        super.onBindViewHolder(holder, xf4Var);
        HallBookShelf hallBookShelf = xf4Var.g;
        String strF = dv9.f(hallBookShelf.getBs_id(), "#check_more");
        HashMap map = c.A;
        if (map.containsKey(strF)) {
            return;
        }
        com.newleaf.app.android.victor.report.kissreport.c.q1(lt8.a, null, null, "check_more", null, null, 0, hallBookShelf.getBs_id(), 187);
        map.put(strF, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ViewGroup.LayoutParams layoutParams = ((ca5) holderOnCreateViewHolder.getDataBinding()).d.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.a;
        }
        return holderOnCreateViewHolder;
    }
}
