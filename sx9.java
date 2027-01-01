package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.VipContainerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sx9 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ StoreOldFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx9(StoreOldFragment storeOldFragment) {
        super(null, 0, R.layout.item_vip_main_new_vip_view);
        this.a = storeOldFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, StoreVipOption storeVipOption) {
        List<VipSkuDetail> vipList;
        holder.getClass();
        storeVipOption.getClass();
        List<VipSkuDetail> adVipList = storeVipOption.getAdVipList();
        StoreOldFragment storeOldFragment = this.a;
        if (adVipList == null || !(!adVipList.isEmpty())) {
            VipContainerView vipContainerView = ((bg5) holder.getDataBinding()).q;
            vipContainerView.getClass();
            vipContainerView.setVisibility(8);
            vipList = storeVipOption.getVipList();
        } else {
            int defaultTab = ((zx9) storeOldFragment.l()).y != -1 ? ((zx9) storeOldFragment.l()).y : storeVipOption.getDefaultTab();
            VipContainerView vipContainerView2 = ((bg5) holder.getDataBinding()).q;
            vipContainerView2.getClass();
            vipContainerView2.setVisibility(0);
            ((bg5) holder.getDataBinding()).q.setDefaultSelectStatus(defaultTab);
            ((bg5) holder.getDataBinding()).q.s(StoreVipOption.getVipListByTitle$default(storeVipOption, null, 1, null));
            ((bg5) holder.getDataBinding()).q.setTabSelectAction(new rx9(storeVipOption, storeOldFragment, holder, 0));
            vipList = storeVipOption.getVipListByType(Integer.valueOf(defaultTab));
        }
        ((bg5) holder.getDataBinding()).r.h(vipList, "main_scene", "store", PopPosition.STORE.getValue(), -1, ((zx9) storeOldFragment.l()).l, true, new gx9(storeOldFragment, 5));
        super.onBindViewHolder(holder, storeVipOption);
    }
}
