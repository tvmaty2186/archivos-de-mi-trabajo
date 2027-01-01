package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.bean.VipOuterDisplayInfo;
import com.newleaf.app.android.victor.view.IaaVipOutDisplayRecyclerView;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ c47 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rua(ds5 ds5Var, c47 c47Var) {
        super(ds5Var, 0, R.layout.item_player_iaa_unlock_panel_vip_group_layout);
        this.a = ds5Var;
        this.b = c47Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, VipOuterDisplayInfo vipOuterDisplayInfo) {
        holder.getClass();
        vipOuterDisplayInfo.getClass();
        q adapter = ((kc5) holder.getDataBinding()).r.getAdapter();
        aua auaVar = adapter instanceof aua ? (aua) adapter : null;
        if (auaVar != null) {
            auaVar.f298i = 0;
            auaVar.j = 0;
            List<VipSkuDetail> vipList = vipOuterDisplayInfo.getVipList();
            if (vipList == null) {
                vipList = EmptyList.INSTANCE;
            }
            auaVar.setItems(vipList);
            auaVar.notifyItemRangeChanged(0, auaVar.getItems().size());
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (VipOuterDisplayInfo) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        IaaVipOutDisplayRecyclerView iaaVipOutDisplayRecyclerView = ((kc5) holderOnCreateViewHolder.getDataBinding()).r;
        iaaVipOutDisplayRecyclerView.getClass();
        iaaVipOutDisplayRecyclerView.setItemAnimator(null);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(iaaVipOutDisplayRecyclerView.getContext());
        Context context = iaaVipOutDisplayRecyclerView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || !u8b.m(activity)) {
            lb0.Y(iaaVipOutDisplayRecyclerView, new ql9(0, goa.e(8.0f), 0, 0, 0, 0, cd1.e(0), 61));
            linearLayoutManager.setOrientation(1);
        } else {
            lb0.Y(iaaVipOutDisplayRecyclerView, new ql9(goa.e(8.0f), 0, 0, 0, 0, 0, cd1.e(0), 62));
            linearLayoutManager.setOrientation(0);
        }
        iaaVipOutDisplayRecyclerView.setLayoutManager(linearLayoutManager);
        aua auaVar = new aua();
        auaVar.register(VipSkuDetail.class, (ItemViewDelegate) new iua(this.a, iaaVipOutDisplayRecyclerView, this.b));
        iaaVipOutDisplayRecyclerView.setAdapter(auaVar);
        return holderOnCreateViewHolder;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (VipOuterDisplayInfo) obj);
    }
}
