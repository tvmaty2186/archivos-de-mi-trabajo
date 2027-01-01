package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ef4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB#\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallCheckDialogBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/HallDialogData;", "Lkotlin/collections/ArrayList;", "checkPopList", "<init>", "(Ljava/util/ArrayList;)V", "component1", "()Ljava/util/ArrayList;", "copy", "(Ljava/util/ArrayList;)Lcom/newleaf/app/android/victor/hall/bean/HallCheckDialogBean;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getCheckPopList", "setCheckPopList", "Companion", "ef4", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallCheckDialogBean extends BaseBean {

    @NotNull
    public static final ef4 Companion = new ef4();

    @NotNull
    public static final String TYPE_COINBAG = "coinBag";

    @NotNull
    public static final String TYPE_COMEBACK_INFO = "comeback";

    @NotNull
    public static final String TYPE_CONTINUOUS_WATCH = "continueWatch";

    @NotNull
    public static final String TYPE_IAP_GIFT = "iapGift";

    @NotNull
    public static final String TYPE_INSIDEMESSAGE = "insideMessage";

    @NotNull
    public static final String TYPE_LIMIT_DISCOUNT = "vipLimitTimePromotion";

    @NotNull
    public static final String TYPE_PLAYCOMPLETEDFEEDBACK = "playCompletedFeedBack";

    @NotNull
    public static final String TYPE_REWARD_ACTIVITY = "activityPop";

    @NotNull
    public static final String TYPE_TK_BIND_EMAIL = "tkBindEmail";

    @NotNull
    public static final String TYPE_VIP_BENEFITS_DESC = "dailyReward";

    @NotNull
    public static final String TYPE_VIP_ENTRY_BANNER = "hallVipBanner";

    @NotNull
    public static final String TYPE_VIP_REWARD_COINS = "vipRewardCoins";

    @NotNull
    public static final String TYPE_WATCHCOUPON = "watchCoupon";

    @Nullable
    private ArrayList<HallDialogData> checkPopList;

    public HallCheckDialogBean(@Nullable ArrayList<HallDialogData> arrayList) {
        this.checkPopList = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallCheckDialogBean copy$default(HallCheckDialogBean hallCheckDialogBean, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = hallCheckDialogBean.checkPopList;
        }
        return hallCheckDialogBean.copy(arrayList);
    }

    @Nullable
    public final ArrayList<HallDialogData> component1() {
        return this.checkPopList;
    }

    @NotNull
    public final HallCheckDialogBean copy(@Nullable ArrayList<HallDialogData> checkPopList) {
        return new HallCheckDialogBean(checkPopList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HallCheckDialogBean) && Intrinsics.b(this.checkPopList, ((HallCheckDialogBean) other).checkPopList);
    }

    @Nullable
    public final ArrayList<HallDialogData> getCheckPopList() {
        return this.checkPopList;
    }

    public int hashCode() {
        ArrayList<HallDialogData> arrayList = this.checkPopList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    public final void setCheckPopList(@Nullable ArrayList<HallDialogData> arrayList) {
        this.checkPopList = arrayList;
    }

    @NotNull
    public String toString() {
        return "HallCheckDialogBean(checkPopList=" + this.checkPopList + ")";
    }
}
