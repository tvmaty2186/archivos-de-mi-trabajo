package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV3;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.VipContainerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tx9 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ StoreOldFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx9(StoreOldFragment storeOldFragment) {
        super(null, 0, R.layout.item_vip_main_paywall_view);
        this.a = storeOldFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, StoreVipOption storeVipOption) {
        QuickMultiTypeViewHolder2.Holder holder2;
        List<VipSkuDetail> vipList;
        holder.getClass();
        storeVipOption.getClass();
        List<VipSkuDetail> adVipList = storeVipOption.getAdVipList();
        StoreOldFragment storeOldFragment = this.a;
        if (adVipList == null || !(!adVipList.isEmpty())) {
            holder2 = holder;
            VipContainerView vipContainerView = ((cg5) holder2.getDataBinding()).q;
            vipContainerView.getClass();
            vipContainerView.setVisibility(8);
            vipList = storeVipOption.getVipList();
        } else {
            int defaultTab = ((zx9) storeOldFragment.l()).y != -1 ? ((zx9) storeOldFragment.l()).y : storeVipOption.getDefaultTab();
            VipContainerView vipContainerView2 = ((cg5) holder.getDataBinding()).q;
            vipContainerView2.getClass();
            vipContainerView2.setVisibility(0);
            ((cg5) holder.getDataBinding()).q.setDefaultSelectStatus(defaultTab);
            ((cg5) holder.getDataBinding()).q.s(StoreVipOption.getVipListByTitle$default(storeVipOption, null, 1, null));
            holder2 = holder;
            ((cg5) holder.getDataBinding()).q.setTabSelectAction(new rx9(storeVipOption, storeOldFragment, holder2, 1));
            vipList = storeVipOption.getVipListByType(Integer.valueOf(defaultTab));
        }
        List<VipSkuDetail> list = vipList;
        VipListViewV3 vipListViewV3 = ((cg5) holder2.getDataBinding()).r;
        vipListViewV3.getClass();
        String value = PopPosition.STORE.getValue();
        String str = ((zx9) storeOldFragment.l()).l;
        StoreSkuInfo storeSkuInfo = ((zx9) storeOldFragment.l()).j;
        vipListViewV3.h(list, "main_scene", "store", value, -1, str, true, storeSkuInfo != null ? storeSkuInfo.getVipFoldLimit() : 0, null, null, new gx9(storeOldFragment, 7));
        super.onBindViewHolder(holder, storeVipOption);
    }
}
