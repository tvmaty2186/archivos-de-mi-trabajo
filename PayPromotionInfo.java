package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "iap_promo", "", "Lcom/newleaf/app/android/victor/bean/PayPromotionItem;", "sub_promo", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getIap_promo", "()Ljava/util/List;", "setIap_promo", "(Ljava/util/List;)V", "getSub_promo", "setSub_promo", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayPromotionInfo extends BaseBean {

    @Nullable
    private List<PayPromotionItem> iap_promo;

    @Nullable
    private List<PayPromotionItem> sub_promo;

    public /* synthetic */ PayPromotionInfo(List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayPromotionInfo copy$default(PayPromotionInfo payPromotionInfo, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = payPromotionInfo.iap_promo;
        }
        if ((i2 & 2) != 0) {
            list2 = payPromotionInfo.sub_promo;
        }
        return payPromotionInfo.copy(list, list2);
    }

    @Nullable
    public final List<PayPromotionItem> component1() {
        return this.iap_promo;
    }

    @Nullable
    public final List<PayPromotionItem> component2() {
        return this.sub_promo;
    }

    @NotNull
    public final PayPromotionInfo copy(@Nullable List<PayPromotionItem> iap_promo, @Nullable List<PayPromotionItem> sub_promo) {
        return new PayPromotionInfo(iap_promo, sub_promo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayPromotionInfo)) {
            return false;
        }
        PayPromotionInfo payPromotionInfo = (PayPromotionInfo) other;
        return Intrinsics.b(this.iap_promo, payPromotionInfo.iap_promo) && Intrinsics.b(this.sub_promo, payPromotionInfo.sub_promo);
    }

    @Nullable
    public final List<PayPromotionItem> getIap_promo() {
        return this.iap_promo;
    }

    @Nullable
    public final List<PayPromotionItem> getSub_promo() {
        return this.sub_promo;
    }

    public int hashCode() {
        List<PayPromotionItem> list = this.iap_promo;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PayPromotionItem> list2 = this.sub_promo;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setIap_promo(@Nullable List<PayPromotionItem> list) {
        this.iap_promo = list;
    }

    public final void setSub_promo(@Nullable List<PayPromotionItem> list) {
        this.sub_promo = list;
    }

    @NotNull
    public String toString() {
        return "PayPromotionInfo(iap_promo=" + this.iap_promo + ", sub_promo=" + this.sub_promo + ")";
    }

    public PayPromotionInfo(@Nullable List<PayPromotionItem> list, @Nullable List<PayPromotionItem> list2) {
        this.iap_promo = list;
        this.sub_promo = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PayPromotionInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
