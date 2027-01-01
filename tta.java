package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.IaaVipOutDisplayRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tta extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ List b;
    public final /* synthetic */ ReportBean c;
    public final /* synthetic */ c47 d;
    public final /* synthetic */ c47 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tta(ds5 ds5Var, List list, ReportBean reportBean, c47 c47Var, c47 c47Var2) {
        super(ds5Var, 0, R.layout.item_player_iaa_unlock_panel_vip_group_layout);
        this.a = ds5Var;
        this.b = list;
        this.c = reportBean;
        this.d = c47Var;
        this.e = c47Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, StoreVipOption storeVipOption) {
        holder.getClass();
        storeVipOption.getClass();
        q adapter = ((kc5) holder.getDataBinding()).r.getAdapter();
        aua auaVar = adapter instanceof aua ? (aua) adapter : null;
        if (auaVar != null) {
            auaVar.f298i = 0;
            auaVar.j = 0;
            ListBuilder listBuilderA = a.a();
            Context context = holder.itemView.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && u8b.m(activity)) {
                Iterable iterable = this.b;
                if (iterable == null) {
                    iterable = EmptyList.INSTANCE;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (((SubscriptionCouponInfo) obj).getType() == 2) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
                if (arrayList2 != null) {
                    listBuilderA.add(new ResumeSubscriptionModule(arrayList2));
                }
            }
            listBuilderA.addAll(storeVipOption.getVipList());
            auaVar.setItems(listBuilderA.build());
            auaVar.notifyDataSetChanged();
        }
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
        Integer numValueOf = Integer.valueOf(goa.e(343.0f));
        Integer numValueOf2 = Integer.valueOf(goa.e(128.0f));
        pr9 pr9Var = new pr9(iaaVipOutDisplayRecyclerView, 13);
        l7a l7aVar = new l7a(this.d, 5);
        ds5 ds5Var = this.a;
        auaVar.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(ds5Var, numValueOf, numValueOf2, pr9Var, this.c, 6, l7aVar, 4));
        auaVar.register(VipSkuDetail.class, (ItemViewDelegate) new vta(ds5Var, iaaVipOutDisplayRecyclerView, this.e));
        iaaVipOutDisplayRecyclerView.setAdapter(auaVar);
        return holderOnCreateViewHolder;
    }
}
