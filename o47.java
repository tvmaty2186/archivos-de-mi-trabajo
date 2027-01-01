package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.bean.VipOuterDisplayInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o47 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ VipOuterDisplayInfo b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o47(RecyclerView recyclerView, VipOuterDisplayInfo vipOuterDisplayInfo, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_transition_free_ad_divider);
        this.a = recyclerView;
        this.b = vipOuterDisplayInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        g47 g47Var = (g47) obj;
        holder.getClass();
        g47Var.getClass();
        ((xe5) holder.getDataBinding()).q.setText(g47Var.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        List<VipSkuDetail> vipList;
        List<VipSkuDetail> vipList2;
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        Context context = this.a.getContext();
        context.getClass();
        if (!u8b.m((Activity) context)) {
            View view = ((xe5) holderOnCreateViewHolder.getDataBinding()).d;
            view.getClass();
            u8b.a(view, -1, -2);
            return holderOnCreateViewHolder;
        }
        int iE = goa.e(311.0f);
        VipOuterDisplayInfo vipOuterDisplayInfo = this.b;
        int size = ((((vipOuterDisplayInfo == null || (vipList = vipOuterDisplayInfo.getVipList()) == null) ? 1 : vipList.size()) - 1) * goa.e(8.0f)) + (iE * ((vipOuterDisplayInfo == null || (vipList2 = vipOuterDisplayInfo.getVipList()) == null) ? 1 : vipList2.size()));
        View view2 = ((xe5) holderOnCreateViewHolder.getDataBinding()).d;
        view2.getClass();
        u8b.a(view2, Integer.valueOf(size), -2);
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        g47 g47Var = (g47) obj;
        holder.getClass();
        g47Var.getClass();
        ((xe5) holder.getDataBinding()).q.setText(g47Var.a);
    }
}
