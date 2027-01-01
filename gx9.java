package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.BannerDetail;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreBanner;
import com.newleaf.app.android.victor.profile.store.StoreBottomTip;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.store.StoreSkuTitle;
import com.newleaf.app.android.victor.profile.store.StoreTopTip;
import com.newleaf.app.android.victor.profile.store.StoreValentine;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gx9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StoreOldFragment b;

    public /* synthetic */ gx9(StoreOldFragment storeOldFragment, int i2) {
        this.a = i2;
        this.b = storeOldFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<VipSkuDetail> adVipList;
        int i2 = this.a;
        StoreOldFragment storeOldFragment = this.b;
        switch (i2) {
            case 0:
                if (Intrinsics.b((Boolean) obj, Boolean.TRUE)) {
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = storeOldFragment.f2293i;
                    int i3 = 1;
                    if (observableListMultiTypeAdapter != null) {
                        observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) new ux9(storeOldFragment));
                        StoreSkuInfo storeSkuInfo = ((zx9) storeOldFragment.l()).j;
                        if (storeSkuInfo == null || storeSkuInfo.getUiStyle() != 2) {
                            observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) new sx9(storeOldFragment));
                            observableListMultiTypeAdapter.register(SkuDetail.class, (ItemViewDelegate) (xxa.a.n0() ? new xx9(storeOldFragment, storeOldFragment.getViewLifecycleOwner()) : new wx9(storeOldFragment, storeOldFragment.getViewLifecycleOwner())));
                        } else {
                            observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) new tx9(storeOldFragment));
                            ds5 viewLifecycleOwner = storeOldFragment.getViewLifecycleOwner();
                            viewLifecycleOwner.getClass();
                            observableListMultiTypeAdapter.register(SkuDetail.class, (ItemViewDelegate) new pua(viewLifecycleOwner, true, true, new ue9(18), new gx9(storeOldFragment, i3)));
                        }
                    }
                    ((g14) storeOldFragment.k()).r.setLayoutManager(storeOldFragment.j);
                    ((g14) storeOldFragment.k()).r.setAdapter(storeOldFragment.f2293i);
                    zx9 zx9Var = (zx9) storeOldFragment.l();
                    StoreSkuInfo storeSkuInfo2 = zx9Var.j;
                    if (storeSkuInfo2 != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(0, new StoreTopTip());
                        List<BannerDetail> banner = storeSkuInfo2.getBanner();
                        if (banner != null && !banner.isEmpty()) {
                            arrayList.add(new StoreBanner(storeSkuInfo2.getBanner()));
                        }
                        List<SubscriptionCouponInfo> claimable_subscription_coupons = storeSkuInfo2.getClaimable_subscription_coupons();
                        if (claimable_subscription_coupons == null) {
                            claimable_subscription_coupons = EmptyList.INSTANCE;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : claimable_subscription_coupons) {
                            if (((SubscriptionCouponInfo) obj2).getType() == 2) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                        if (arrayList2 != null) {
                            arrayList.add(new ResumeSubscriptionModule(arrayList2));
                        }
                        List<VipSkuDetail> vip_list = storeSkuInfo2.getVip_list();
                        if ((vip_list != null && (!vip_list.isEmpty())) || ((adVipList = storeSkuInfo2.getAdVipList()) != null && (!adVipList.isEmpty()))) {
                            String strO = ji1.o(R.string.vip_list_title);
                            strO.getClass();
                            arrayList.add(new StoreSkuTitle(strO));
                            int defaultTab = storeSkuInfo2.getDefaultTab();
                            String vipBenefitTitle = storeSkuInfo2.getVipBenefitTitle();
                            String adVipBenefitTitle = storeSkuInfo2.getAdVipBenefitTitle();
                            List<VipSkuDetail> vip_list2 = storeSkuInfo2.getVip_list();
                            if (vip_list2 == null) {
                                vip_list2 = EmptyList.INSTANCE;
                            }
                            arrayList.add(new StoreVipOption(defaultTab, vipBenefitTitle, adVipBenefitTitle, vip_list2, storeSkuInfo2.getAdVipList()));
                        }
                        List<SkuDetail> list = storeSkuInfo2.getList();
                        List<SkuDetail> list2 = storeSkuInfo2.getList();
                        if (list2 != null) {
                            for (SkuDetail skuDetail : list2) {
                                skuDetail.getItemSelectLiveData().setValue(Boolean.valueOf(skuDetail.getIs_select() == 1));
                                if (skuDetail.getCount_down() > 0) {
                                    tm9.a(skuDetail);
                                }
                            }
                        }
                        if (list != null) {
                            List<SkuDetail> list3 = list;
                            if (!list3.isEmpty()) {
                                if (!Intrinsics.b(storeSkuInfo2.getActivity_type(), "valentines")) {
                                    arrayList.add(new StoreSkuTitle(null, 1, null));
                                }
                                if (Intrinsics.b(storeSkuInfo2.getActivity_type(), "valentines")) {
                                    arrayList.add(new StoreValentine(storeSkuInfo2.getActivity_name()));
                                }
                                arrayList.addAll(list3);
                            }
                        }
                        arrayList.add(new StoreBottomTip(storeSkuInfo2.getStore_tips()));
                        zx9Var.g.setNewData(arrayList);
                    }
                }
                break;
            case 1:
                SkuDetail skuDetail2 = (SkuDetail) obj;
                skuDetail2.getClass();
                storeOldFragment.k = 11;
                ((zx9) storeOldFragment.l()).j(skuDetail2);
                storeOldFragment.x(skuDetail2, ((zx9) storeOldFragment.l()).l);
                break;
            case 2:
                ((v69) obj).getClass();
                try {
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = storeOldFragment.f2293i;
                    if (observableListMultiTypeAdapter2 != null) {
                        observableListMultiTypeAdapter2.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 3:
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter3 = storeOldFragment.f2293i;
                if (observableListMultiTypeAdapter3 != null) {
                    observableListMultiTypeAdapter3.notifyItemChanged(0);
                }
                break;
            case 4:
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter4 = storeOldFragment.f2293i;
                if (observableListMultiTypeAdapter4 != null) {
                    observableListMultiTypeAdapter4.notifyItemChanged(0);
                }
                break;
            case 5:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                storeOldFragment.k = 13;
                storeOldFragment.x(vipSkuDetail, null);
                break;
            case 6:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                vipSkuDetail2.getClass();
                storeOldFragment.k = 13;
                storeOldFragment.x(vipSkuDetail2, null);
                break;
            case 7:
                VipSkuDetail vipSkuDetail3 = (VipSkuDetail) obj;
                vipSkuDetail3.getClass();
                storeOldFragment.k = 13;
                storeOldFragment.x(vipSkuDetail3, null);
                break;
            case 8:
                VipSkuDetail vipSkuDetail4 = (VipSkuDetail) obj;
                vipSkuDetail4.getClass();
                storeOldFragment.k = 13;
                storeOldFragment.x(vipSkuDetail4, null);
                break;
            default:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                storeOldFragment.k = 13;
                FragmentActivity fragmentActivityRequireActivity = storeOldFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                b.b(fragmentActivityRequireActivity, subscriptionCouponInfo, (ReportBean) storeOldFragment.w.getValue(), 7, storeOldFragment.v, 224);
                break;
        }
        return Unit.a;
    }
}
