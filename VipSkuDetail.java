package com.newleaf.app.android.victor.bean;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.google.gson.annotations.SerializedName;
import defpackage.do3;
import defpackage.ij6;
import defpackage.n39;
import defpackage.v10;
import defpackage.y02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u00106\u001a\u00020\u0003J\b\u00107\u001a\u0004\u0018\u00010\u0000J>\u00108\u001a\u0002092\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=2\u0016\u0010>\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=2\u0006\u0010?\u001a\u00020\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003Jy\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0014\u0010K\u001a\u0002012\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0083\u0004J\n\u0010N\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010O\u001a\u00020<HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001e\u0010\u0011\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006P"}, d2 = {"Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "Lcom/newleaf/app/android/victor/bean/SkuDetail;", "vipCategory", "", "countDownUpdateTime", "", "vipBenefits", "Lcom/newleaf/app/android/victor/bean/VipBenefit;", "vipFreeDays", "rewardCoins", "rewardList", "", "Lcom/newleaf/app/android/victor/bean/VipBenefitsList;", "subSuccessPopup", "Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "gestureTotal", "gestureDaily", "gestureTimes", "<init>", "(IJLcom/newleaf/app/android/victor/bean/VipBenefit;IILjava/util/List;Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;III)V", "getVipCategory", "()I", "setVipCategory", "(I)V", "getCountDownUpdateTime", "()J", "setCountDownUpdateTime", "(J)V", "getVipBenefits", "()Lcom/newleaf/app/android/victor/bean/VipBenefit;", "setVipBenefits", "(Lcom/newleaf/app/android/victor/bean/VipBenefit;)V", "getVipFreeDays", "setVipFreeDays", "getRewardCoins", "setRewardCoins", "getRewardList", "()Ljava/util/List;", "setRewardList", "(Ljava/util/List;)V", "getSubSuccessPopup", "()Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "getGestureTotal", "setGestureTotal", "getGestureDaily", "setGestureDaily", "getGestureTimes", "setGestureTimes", "priceChangeAnimate", "", "getPriceChangeAnimate", "()Z", "setPriceChangeAnimate", "(Z)V", "getRealCountDown", "getValidSkuDetail", "collectSkuShowEvent", "", "normalList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "discountList", RequestParameters.POSITION, "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipSkuDetail extends SkuDetail {
    private long countDownUpdateTime;

    @SerializedName("gesture_daily")
    private int gestureDaily;

    @SerializedName("gesture_times")
    private int gestureTimes;

    @SerializedName("gesture_total")
    private int gestureTotal;
    private transient boolean priceChangeAnimate;

    @SerializedName("reward_coins")
    private int rewardCoins;

    @SerializedName("reward_list")
    @Nullable
    private List<VipBenefitsList> rewardList;

    @SerializedName("sub_success_popup")
    @Nullable
    private final SubScribeSuccessPopupInfo subSuccessPopup;

    @SerializedName("benefits_list")
    @Nullable
    private VipBenefit vipBenefits;

    @SerializedName("vip_category")
    private int vipCategory;

    @SerializedName("vip_free_days")
    private int vipFreeDays;

    public VipSkuDetail(int i2, long j, @Nullable VipBenefit vipBenefit, int i3, int i4, @Nullable List<VipBenefitsList> list, @Nullable SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, int i5, int i6, int i7) {
        super(0, 0, null, null, 0, 0, 0, null, null, null, 0, 0, null, 0, 0, null, null, null, 0, false, false, 0, null, null, null, 0, null, null, 0, null, false, 0, null, null, 0, null, 0, null, null, null, null, 0, false, null, null, null, null, null, -1, 65535, null);
        this.vipCategory = i2;
        this.countDownUpdateTime = j;
        this.vipBenefits = vipBenefit;
        this.vipFreeDays = i3;
        this.rewardCoins = i4;
        this.rewardList = list;
        this.subSuccessPopup = subScribeSuccessPopupInfo;
        this.gestureTotal = i5;
        this.gestureDaily = i6;
        this.gestureTimes = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipSkuDetail copy$default(VipSkuDetail vipSkuDetail, int i2, long j, VipBenefit vipBenefit, int i3, int i4, List list, SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = vipSkuDetail.vipCategory;
        }
        if ((i8 & 2) != 0) {
            j = vipSkuDetail.countDownUpdateTime;
        }
        if ((i8 & 4) != 0) {
            vipBenefit = vipSkuDetail.vipBenefits;
        }
        if ((i8 & 8) != 0) {
            i3 = vipSkuDetail.vipFreeDays;
        }
        if ((i8 & 16) != 0) {
            i4 = vipSkuDetail.rewardCoins;
        }
        if ((i8 & 32) != 0) {
            list = vipSkuDetail.rewardList;
        }
        if ((i8 & 64) != 0) {
            subScribeSuccessPopupInfo = vipSkuDetail.subSuccessPopup;
        }
        if ((i8 & 128) != 0) {
            i5 = vipSkuDetail.gestureTotal;
        }
        if ((i8 & 256) != 0) {
            i6 = vipSkuDetail.gestureDaily;
        }
        if ((i8 & 512) != 0) {
            i7 = vipSkuDetail.gestureTimes;
        }
        int i9 = i6;
        int i10 = i7;
        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo2 = subScribeSuccessPopupInfo;
        int i11 = i5;
        return vipSkuDetail.copy(i2, j, vipBenefit, i3, i4, list, subScribeSuccessPopupInfo2, i11, i9, i10);
    }

    public final void collectSkuShowEvent(@NotNull ArrayList<String> normalList, @NotNull ArrayList<String> discountList, int position) {
        normalList.getClass();
        discountList.getClass();
        if (getDiscount_off() > 0) {
            int iB = n39.b(Double.valueOf(Double.parseDouble(getPrice())));
            String promotion_price = getPromotion_price();
            int iB2 = n39.b(promotion_price != null ? Double.valueOf(Double.parseDouble(promotion_price)) : null);
            int i2 = position + 1;
            int gid = getGid();
            String product_id = getProduct_id();
            String promotion_id = getPromotion_id();
            if (promotion_id == null) {
                promotion_id = "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(i2);
            sb.append(SubSlotAdStatusManager.SPLIT_S);
            sb.append(gid);
            sb.append(SubSlotAdStatusManager.SPLIT_S);
            sb.append(product_id);
            do3.p(iB, SubSlotAdStatusManager.SPLIT_S, promotion_id, SubSlotAdStatusManager.SPLIT_S, sb);
            sb.append(SubSlotAdStatusManager.SPLIT_S);
            sb.append(iB2);
            discountList.add(sb.toString());
        }
        normalList.add((position + 1) + SubSlotAdStatusManager.SPLIT_S + getGid() + SubSlotAdStatusManager.SPLIT_S + getProduct_id());
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVipCategory() {
        return this.vipCategory;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getGestureTimes() {
        return this.gestureTimes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCountDownUpdateTime() {
        return this.countDownUpdateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VipBenefit getVipBenefits() {
        return this.vipBenefits;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVipFreeDays() {
        return this.vipFreeDays;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRewardCoins() {
        return this.rewardCoins;
    }

    @Nullable
    public final List<VipBenefitsList> component6() {
        return this.rewardList;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SubScribeSuccessPopupInfo getSubSuccessPopup() {
        return this.subSuccessPopup;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getGestureTotal() {
        return this.gestureTotal;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getGestureDaily() {
        return this.gestureDaily;
    }

    @NotNull
    public final VipSkuDetail copy(int vipCategory, long countDownUpdateTime, @Nullable VipBenefit vipBenefits, int vipFreeDays, int rewardCoins, @Nullable List<VipBenefitsList> rewardList, @Nullable SubScribeSuccessPopupInfo subSuccessPopup, int gestureTotal, int gestureDaily, int gestureTimes) {
        return new VipSkuDetail(vipCategory, countDownUpdateTime, vipBenefits, vipFreeDays, rewardCoins, rewardList, subSuccessPopup, gestureTotal, gestureDaily, gestureTimes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipSkuDetail)) {
            return false;
        }
        VipSkuDetail vipSkuDetail = (VipSkuDetail) other;
        return this.vipCategory == vipSkuDetail.vipCategory && this.countDownUpdateTime == vipSkuDetail.countDownUpdateTime && Intrinsics.b(this.vipBenefits, vipSkuDetail.vipBenefits) && this.vipFreeDays == vipSkuDetail.vipFreeDays && this.rewardCoins == vipSkuDetail.rewardCoins && Intrinsics.b(this.rewardList, vipSkuDetail.rewardList) && Intrinsics.b(this.subSuccessPopup, vipSkuDetail.subSuccessPopup) && this.gestureTotal == vipSkuDetail.gestureTotal && this.gestureDaily == vipSkuDetail.gestureDaily && this.gestureTimes == vipSkuDetail.gestureTimes;
    }

    public final long getCountDownUpdateTime() {
        return this.countDownUpdateTime;
    }

    public final int getGestureDaily() {
        return this.gestureDaily;
    }

    public final int getGestureTimes() {
        return this.gestureTimes;
    }

    public final int getGestureTotal() {
        return this.gestureTotal;
    }

    public final boolean getPriceChangeAnimate() {
        return this.priceChangeAnimate;
    }

    public final int getRealCountDown() {
        try {
            long count_down = ((long) getCount_down()) - (this.countDownUpdateTime > 0 ? (System.currentTimeMillis() - this.countDownUpdateTime) / 1000 : 0L);
            return (int) (count_down >= 0 ? count_down : 0L);
        } catch (Exception unused) {
            return getCount_down();
        }
    }

    public final int getRewardCoins() {
        return this.rewardCoins;
    }

    @Nullable
    public final List<VipBenefitsList> getRewardList() {
        return this.rewardList;
    }

    @Nullable
    public final SubScribeSuccessPopupInfo getSubSuccessPopup() {
        return this.subSuccessPopup;
    }

    @Nullable
    public final VipSkuDetail getValidSkuDetail() {
        try {
            if (getDiscount_off() <= 0 || getRealCountDown() > 0) {
                return this;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final VipBenefit getVipBenefits() {
        return this.vipBenefits;
    }

    public final int getVipCategory() {
        return this.vipCategory;
    }

    public final int getVipFreeDays() {
        return this.vipFreeDays;
    }

    public int hashCode() {
        int iC = y02.c(Integer.hashCode(this.vipCategory) * 31, 31, this.countDownUpdateTime);
        VipBenefit vipBenefit = this.vipBenefits;
        int iD = ij6.d(this.rewardCoins, ij6.d(this.vipFreeDays, (iC + (vipBenefit == null ? 0 : vipBenefit.hashCode())) * 31, 31), 31);
        List<VipBenefitsList> list = this.rewardList;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = this.subSuccessPopup;
        return Integer.hashCode(this.gestureTimes) + ij6.d(this.gestureDaily, ij6.d(this.gestureTotal, (iHashCode + (subScribeSuccessPopupInfo != null ? subScribeSuccessPopupInfo.hashCode() : 0)) * 31, 31), 31);
    }

    public final void setCountDownUpdateTime(long j) {
        this.countDownUpdateTime = j;
    }

    public final void setGestureDaily(int i2) {
        this.gestureDaily = i2;
    }

    public final void setGestureTimes(int i2) {
        this.gestureTimes = i2;
    }

    public final void setGestureTotal(int i2) {
        this.gestureTotal = i2;
    }

    public final void setPriceChangeAnimate(boolean z) {
        this.priceChangeAnimate = z;
    }

    public final void setRewardCoins(int i2) {
        this.rewardCoins = i2;
    }

    public final void setRewardList(@Nullable List<VipBenefitsList> list) {
        this.rewardList = list;
    }

    public final void setVipBenefits(@Nullable VipBenefit vipBenefit) {
        this.vipBenefits = vipBenefit;
    }

    public final void setVipCategory(int i2) {
        this.vipCategory = i2;
    }

    public final void setVipFreeDays(int i2) {
        this.vipFreeDays = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.vipCategory;
        long j = this.countDownUpdateTime;
        VipBenefit vipBenefit = this.vipBenefits;
        int i3 = this.vipFreeDays;
        int i4 = this.rewardCoins;
        List<VipBenefitsList> list = this.rewardList;
        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = this.subSuccessPopup;
        int i5 = this.gestureTotal;
        int i6 = this.gestureDaily;
        int i7 = this.gestureTimes;
        StringBuilder sb = new StringBuilder("VipSkuDetail(vipCategory=");
        sb.append(i2);
        sb.append(", countDownUpdateTime=");
        sb.append(j);
        sb.append(", vipBenefits=");
        sb.append(vipBenefit);
        sb.append(", vipFreeDays=");
        sb.append(i3);
        sb.append(", rewardCoins=");
        sb.append(i4);
        sb.append(", rewardList=");
        sb.append(list);
        sb.append(", subSuccessPopup=");
        sb.append(subScribeSuccessPopupInfo);
        sb.append(", gestureTotal=");
        sb.append(i5);
        v10.p(i6, i7, ", gestureDaily=", ", gestureTimes=", sb);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ VipSkuDetail(int i2, long j, VipBenefit vipBenefit, int i3, int i4, List list, SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 1 : i2, (i8 & 2) != 0 ? 0L : j, vipBenefit, i3, i4, list, subScribeSuccessPopupInfo, (i8 & 128) != 0 ? 0 : i5, (i8 & 256) != 0 ? 0 : i6, (i8 & 512) != 0 ? 3 : i7);
    }
}
