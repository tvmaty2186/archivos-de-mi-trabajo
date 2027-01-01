package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.BannerDetail;
import com.newleaf.app.android.victor.profile.store.StoreBanner;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.view.XBannerAtViewPager2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class mx9 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ StoreOldFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx9(StoreOldFragment storeOldFragment, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_store_banner_layout);
        this.a = storeOldFragment;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, StoreBanner storeBanner) {
        holder.getClass();
        storeBanner.getClass();
        if (holder.getDataBinding() instanceof ge5) {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            XBannerAtViewPager2 xBannerAtViewPager2 = ((ge5) dataBinding).q;
            xBannerAtViewPager2.getClass();
            u8b.r(z69.a(12.0f), xBannerAtViewPager2);
            xBannerAtViewPager2.loadImage(new gx8(19));
            StoreOldFragment storeOldFragment = this.a;
            xBannerAtViewPager2.setOnItemClickListener(new ix9(storeOldFragment));
            xBannerAtViewPager2.setOnPageChangeListener(new lx9(storeOldFragment));
            List<BannerDetail> bannerList = storeBanner.getBannerList();
            if (bannerList != null) {
                xBannerAtViewPager2.setBannerData(R.layout.item_earn_reward_banner_layout, bannerList);
                if (bannerList.size() == 1) {
                    xBannerAtViewPager2.setAutoPlayAble(false);
                    xBannerAtViewPager2.setAllowUserScrollable(false);
                } else {
                    xBannerAtViewPager2.setAutoPlayAble(true);
                    xBannerAtViewPager2.setAutoPlayTime(5000);
                    xBannerAtViewPager2.startAutoPlay();
                }
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        if (holderOnCreateViewHolder.getDataBinding() instanceof ge5) {
            w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
            dataBinding.getClass();
            XBannerAtViewPager2 xBannerAtViewPager2 = ((ge5) dataBinding).q;
            qr5 lifecycle = this.a.getLifecycle();
            xBannerAtViewPager2.getClass();
            lifecycle.a(xBannerAtViewPager2);
            ViewGroup.LayoutParams layoutParams = xBannerAtViewPager2.getLayoutParams();
            layoutParams.height = ((z69.i() - (z69.a(18.0f) * 2)) * 102) / 343;
            xBannerAtViewPager2.setLayoutParams(layoutParams);
        }
        return holderOnCreateViewHolder;
    }
}
