package com.newleaf.app.android.victor.vip.v2;

import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.bean.OtpPhoneLoginConfig;
import com.newleaf.app.android.victor.bean.SubscribeVipInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.vip.BookshelfData;
import com.newleaf.app.android.victor.vip.BookshelfInfo;
import com.newleaf.app.android.victor.vip.ComingSoonInfo;
import com.newleaf.app.android.victor.vip.HaveVipInterestGroupInfo;
import com.newleaf.app.android.victor.vip.InterestGroupInfo;
import com.newleaf.app.android.victor.vip.InterestInfo;
import com.newleaf.app.android.victor.vip.RecommendInfo;
import com.newleaf.app.android.victor.vip.ReplaceableBean;
import com.newleaf.app.android.victor.vip.VipAisActivateEntry;
import com.newleaf.app.android.victor.vip.VipAisExpiredEntry;
import com.newleaf.app.android.victor.vip.VipInfo;
import com.newleaf.app.android.victor.vip.VipMainInfoResp;
import com.newleaf.app.android.victor.vip.VipPausedSubscriptionEntry;
import com.newleaf.app.android.victor.vip.VipTipsBeanV2;
import com.newleaf.app.android.victor.vip.VipTipsReplaceEntry;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mq5;
import defpackage.o0a;
import defpackage.od8;
import defpackage.ws1;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.vip.v2.VipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1", f = "VipMainViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ VipMainInfoResp $data$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, a aVar, VipMainInfoResp vipMainInfoResp) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$data$inlined = vipMainInfoResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1 vipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1 = new VipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$data$inlined);
        vipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return vipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:190:0x0308  */
    /* JADX WARN: Code duplicated, block: B:199:0x0324  */
    /* JADX WARN: Code duplicated, block: B:202:0x0331  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SubscriptionCouponInfo subscriptionCouponInfo;
        Account account;
        SubscriptionCouponInfo subscriptionCouponInfo2;
        Account account2;
        List<VipSkuDetail> vip_list;
        VipSkuDetail vipSkuDetail;
        int vipCategory;
        InterestGroupInfo interestGroupInfo;
        List<InterestDetail> list;
        List<InterestDetail> list2;
        int iF;
        Integer numValueOf;
        Account account3;
        Account account4;
        Integer pay_channel_type;
        Account account5;
        Integer pay_channel_type2;
        Object next;
        Integer pay_channel_type3;
        Integer pay_channel_type4;
        Object next2;
        List<VipSkuDetail> adVipList;
        List<VipSkuDetail> vip_list2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        ExecutorService executorService = od8.a;
        od8.d(PvPage.MyVip, 0, 6);
        if (this.this$0.n == 109 && this.$data$inlined.getHasDiscount() == 0) {
            this.this$0.f2427i.setValue(Boxing.boxBoolean(true));
        }
        boolean z = this.this$0.r;
        l lVar = xxa.a;
        if (z != lVar.p0()) {
            this.this$0.f2426h.clear();
        }
        int I = lVar.I();
        int iJ = lVar.J();
        int iP = lVar.p();
        long jCurrentTimeMillis = System.currentTimeMillis();
        VipInfo vip_module = this.$data$inlined.getVip_module();
        if (vip_module != null && (vip_list2 = vip_module.getVip_list()) != null) {
            mq5.j(vip_list2, Boxing.boxLong(jCurrentTimeMillis));
        }
        VipInfo vip_module2 = this.$data$inlined.getVip_module();
        if (vip_module2 != null && (adVipList = vip_module2.getAdVipList()) != null) {
            mq5.j(adVipList, Boxing.boxLong(jCurrentTimeMillis));
        }
        this.this$0.r = lVar.p0();
        a aVar = this.this$0;
        this.$data$inlined.getClass();
        VipMainInfoResp vipMainInfoResp = this.$data$inlined;
        aVar.getClass();
        Account account6 = vipMainInfoResp.getAccount();
        List<SubscriptionCouponInfo> claimable_subscription_coupons = vipMainInfoResp.getClaimable_subscription_coupons();
        if (claimable_subscription_coupons != null) {
            Iterator<T> it = claimable_subscription_coupons.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (((SubscriptionCouponInfo) next2).getType() != 2);
            subscriptionCouponInfo = (SubscriptionCouponInfo) next2;
        } else {
            subscriptionCouponInfo = null;
        }
        Account account7 = vipMainInfoResp.getAccount();
        boolean z2 = ((account7 != null && account7.getSub_paused_status() == 2) || ((account = vipMainInfoResp.getAccount()) != null && account.getSub_paused_status() == 1)) && !((account6 == null || (pay_channel_type4 = account6.getPay_channel_type()) == null || pay_channel_type4.intValue() != 1001) && (account6 == null || (pay_channel_type3 = account6.getPay_channel_type()) == null || pay_channel_type3.intValue() != 9001 || subscriptionCouponInfo == null));
        List<SubscriptionCouponInfo> claimable_subscription_coupons2 = this.$data$inlined.getClaimable_subscription_coupons();
        if (claimable_subscription_coupons2 != null) {
            Iterator<T> it2 = claimable_subscription_coupons2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((SubscriptionCouponInfo) next).getType() != 2);
            subscriptionCouponInfo2 = (SubscriptionCouponInfo) next;
        } else {
            subscriptionCouponInfo2 = null;
        }
        boolean z3 = z2 && (account5 = this.$data$inlined.getAccount()) != null && (pay_channel_type2 = account5.getPay_channel_type()) != null && pay_channel_type2.intValue() == 1001;
        boolean z4 = (!z2 || (account4 = this.$data$inlined.getAccount()) == null || (pay_channel_type = account4.getPay_channel_type()) == null || pay_channel_type.intValue() != 9001 || subscriptionCouponInfo2 == null) ? false : true;
        a aVar2 = this.this$0;
        if (!Boxing.boxBoolean(z4).booleanValue()) {
            subscriptionCouponInfo2 = null;
        }
        aVar2.x = subscriptionCouponInfo2;
        a aVar3 = this.this$0;
        SubscriptionCouponInfo subscriptionCouponInfo3 = aVar3.x;
        if (subscriptionCouponInfo3 == null || !Boxing.boxBoolean(aVar3.r).booleanValue()) {
            subscriptionCouponInfo3 = null;
        }
        aVar3.y = subscriptionCouponInfo3;
        List<SubscriptionCouponInfo> claimable_subscription_coupons3 = this.$data$inlined.getClaimable_subscription_coupons();
        if (claimable_subscription_coupons3 == null) {
            claimable_subscription_coupons3 = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : claimable_subscription_coupons3) {
            if (((SubscriptionCouponInfo) obj2).getType() == 2) {
                arrayList.add(obj2);
            }
        }
        VipInfo vip_module3 = this.$data$inlined.getVip_module();
        List<VipSkuDetail> vip_list3 = vip_module3 != null ? vip_module3.getVip_list() : null;
        if (vip_list3 == null) {
            vip_list3 = EmptyList.INSTANCE;
        }
        a aVar4 = this.this$0;
        aVar4.z = (!aVar4.r || z2 || (((account3 = this.$data$inlined.getAccount()) == null || account3.is_vip_renew() != 0 || vip_list3.isEmpty()) && arrayList.isEmpty())) ? null : new SubscribeVipInfo(vip_list3, this.$data$inlined.getExpiresTitle(), arrayList);
        a aVar5 = this.this$0;
        if (aVar5.r || (z2 && aVar5.x == null)) {
            aVar5.w = EmptyList.INSTANCE;
            ki1.C(hya.L(aVar5), null, null, new VipMainViewModelV2$getMyVipInfo$2$2$5(this.this$0, null), 3);
        } else {
            List<SubscriptionCouponInfo> claimable_subscription_coupons4 = this.$data$inlined.getClaimable_subscription_coupons();
            if (claimable_subscription_coupons4 == null) {
                claimable_subscription_coupons4 = EmptyList.INSTANCE;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : claimable_subscription_coupons4) {
                if (((SubscriptionCouponInfo) obj3).getType() == 2) {
                    arrayList2.add(obj3);
                }
            }
            aVar5.w = arrayList2;
            ki1.C(hya.L(this.this$0), null, null, new VipMainViewModelV2$getMyVipInfo$2$2$4(this.this$0, this.$data$inlined, null), 3);
        }
        ArrayList arrayList3 = new ArrayList();
        if (this.this$0.r || z3) {
            arrayList3.add(new o0a(this.$data$inlined.getVip_module(), this.$data$inlined.getAccount(), this.$data$inlined.getExpiresTitle(), z3 && (account2 = this.$data$inlined.getAccount()) != null && account2.getSub_paused_status() == 2));
        }
        SubscribeVipInfo subscribeVipInfo = this.this$0.z;
        if (subscribeVipInfo != null) {
            Boxing.boxBoolean(arrayList3.add(subscribeVipInfo));
        }
        if (z3 || (z4 && this.this$0.r)) {
            SubscriptionCouponInfo subscriptionCouponInfo4 = this.this$0.x;
            if (!z4) {
                subscriptionCouponInfo4 = null;
            }
            arrayList3.add(new VipPausedSubscriptionEntry(subscriptionCouponInfo4));
        }
        a aVar6 = this.this$0;
        this.$data$inlined.getClass();
        VipMainInfoResp vipMainInfoResp2 = this.$data$inlined;
        Account account8 = vipMainInfoResp2.getAccount();
        boolean z5 = account8 != null && account8.is_vip_renew() == 1;
        aVar6.getClass();
        InterestInfo benefits_list = vipMainInfoResp2.getBenefits_list();
        InterestInfo upcoming_benefits_list = vipMainInfoResp2.getUpcoming_benefits_list();
        boolean z6 = aVar6.r;
        if ((z6 && z5) || z3 || (z4 && z6)) {
            Account account9 = vipMainInfoResp2.getAccount();
            if (account9 != null) {
                int vipCategory2 = account9.getVipCategory();
                numValueOf = Integer.valueOf(vipCategory2);
                if (vipCategory2 <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    iF = xxa.a.F();
                    numValueOf = Integer.valueOf(iF);
                    if (iF <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        vipCategory = 1;
                    }
                }
            } else {
                iF = xxa.a.F();
                numValueOf = Integer.valueOf(iF);
                if (iF <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    vipCategory = 1;
                }
            }
            vipCategory = numValueOf.intValue();
        } else {
            VipInfo vip_module4 = vipMainInfoResp2.getVip_module();
            if (vip_module4 == null || (vip_list = vip_module4.getVip_list()) == null || (vipSkuDetail = (VipSkuDetail) CollectionsKt.firstOrNull(vip_list)) == null) {
                vipCategory = 1;
            } else {
                vipCategory = vipSkuDetail.getVipCategory();
            }
        }
        aVar6.s = vipCategory;
        if (vipCategory == 2) {
            benefits_list = vipMainInfoResp2.getAdBenefitsList();
            upcoming_benefits_list = vipMainInfoResp2.getAdUpcomingBenefitsList();
        }
        if ((benefits_list == null || (list2 = benefits_list.getList()) == null || !(!list2.isEmpty())) && (upcoming_benefits_list == null || (list = upcoming_benefits_list.getList()) == null || !(!list.isEmpty()))) {
            interestGroupInfo = null;
        } else {
            if (benefits_list != null) {
                benefits_list.setHasBenefits(true);
            } else {
                benefits_list = null;
            }
            if (upcoming_benefits_list != null) {
                upcoming_benefits_list.setHasBenefits(false);
            } else {
                upcoming_benefits_list = null;
            }
            interestGroupInfo = new InterestGroupInfo(benefits_list, upcoming_benefits_list);
        }
        if (interestGroupInfo != null) {
            if (this.this$0.r || z3) {
                Boxing.boxBoolean(arrayList3.add(new HaveVipInterestGroupInfo(interestGroupInfo.getOwnedInterest(), interestGroupInfo.getNotOwnedInterest())));
            } else {
                arrayList3.add(interestGroupInfo);
                if (iJ == 0 && iP == 2) {
                    arrayList3.add(new VipAisExpiredEntry(""));
                }
            }
        }
        List<BookshelfInfo> bookshelfList = this.$data$inlined.getBookshelfList();
        if (bookshelfList != null) {
            for (BookshelfInfo bookshelfInfo : bookshelfList) {
                int style = bookshelfInfo.getStyle();
                if (style == 1) {
                    String title = bookshelfInfo.getTitle();
                    BookshelfData data = bookshelfInfo.getData();
                    arrayList3.add(new ComingSoonInfo(title, data != null ? data.getList() : null, bookshelfInfo.getShelfId()));
                } else if (style == 2 || style == 3) {
                    String title2 = bookshelfInfo.getTitle();
                    BookshelfData data2 = bookshelfInfo.getData();
                    arrayList3.add(new RecommendInfo(title2, data2 != null ? data2.getList() : null, bookshelfInfo.getShelfId()));
                }
            }
        }
        String store_tips = this.$data$inlined.getStore_tips();
        if (store_tips != null) {
            ArrayList arrayList4 = new ArrayList();
            List<ReplaceableBean> replaceableMap = this.$data$inlined.getReplaceableMap();
            if (replaceableMap != null) {
                for (ReplaceableBean replaceableBean : replaceableMap) {
                    arrayList4.add(new VipTipsReplaceEntry(replaceableBean.getReplaceableValue(), replaceableBean.getReplaceableUrl(), replaceableBean.getReplaceableKey(), replaceableBean.getJumpType()));
                }
            }
            UserInfo userInfoB = xxa.a.B();
            if ((userInfoB != null ? userInfoB.getOtp_activating_switch() : false) && I != 1 && iP == 0) {
                OtpPhoneLoginConfig otpPhoneLoginConfig = k.k.j;
                String activation_h5_url = otpPhoneLoginConfig != null ? otpPhoneLoginConfig.getActivation_h5_url() : null;
                if (activation_h5_url != null && !StringsKt.V(activation_h5_url)) {
                    arrayList3.add(new VipAisActivateEntry(""));
                }
            }
            Boxing.boxBoolean(arrayList3.add(new VipTipsBeanV2(store_tips, arrayList4)));
        }
        boolean zIsEmpty = this.this$0.f2426h.isEmpty();
        a aVar7 = this.this$0;
        if (zIsEmpty) {
            Boxing.boxBoolean(aVar7.f2426h.addAll(arrayList3));
        } else {
            aVar7.f2426h.setNewData(arrayList3);
        }
        this.this$0.g.setValue(this.$data$inlined);
        this.this$0.b.setValue(Boxing.boxInt(2));
        a.l(this.this$0, "show", null, null, null, null, null, 62);
        return Unit.a;
    }
}
