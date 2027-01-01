package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SubscribeVipInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "vipList", "", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "expiresTitle", "", "resumeCoupons", "Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getVipList", "()Ljava/util/List;", "getExpiresTitle", "()Ljava/lang/String;", "getResumeCoupons", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubscribeVipInfo extends BaseBean {

    @Nullable
    private final String expiresTitle;

    @NotNull
    private final List<SubscriptionCouponInfo> resumeCoupons;

    @NotNull
    private final List<VipSkuDetail> vipList;

    public SubscribeVipInfo(@NotNull List<VipSkuDetail> list, @Nullable String str, @NotNull List<SubscriptionCouponInfo> list2) {
        list.getClass();
        list2.getClass();
        this.vipList = list;
        this.expiresTitle = str;
        this.resumeCoupons = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscribeVipInfo copy$default(SubscribeVipInfo subscribeVipInfo, List list, String str, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = subscribeVipInfo.vipList;
        }
        if ((i2 & 2) != 0) {
            str = subscribeVipInfo.expiresTitle;
        }
        if ((i2 & 4) != 0) {
            list2 = subscribeVipInfo.resumeCoupons;
        }
        return subscribeVipInfo.copy(list, str, list2);
    }

    @NotNull
    public final List<VipSkuDetail> component1() {
        return this.vipList;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpiresTitle() {
        return this.expiresTitle;
    }

    @NotNull
    public final List<SubscriptionCouponInfo> component3() {
        return this.resumeCoupons;
    }

    @NotNull
    public final SubscribeVipInfo copy(@NotNull List<VipSkuDetail> vipList, @Nullable String expiresTitle, @NotNull List<SubscriptionCouponInfo> resumeCoupons) {
        vipList.getClass();
        resumeCoupons.getClass();
        return new SubscribeVipInfo(vipList, expiresTitle, resumeCoupons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscribeVipInfo)) {
            return false;
        }
        SubscribeVipInfo subscribeVipInfo = (SubscribeVipInfo) other;
        return Intrinsics.b(this.vipList, subscribeVipInfo.vipList) && Intrinsics.b(this.expiresTitle, subscribeVipInfo.expiresTitle) && Intrinsics.b(this.resumeCoupons, subscribeVipInfo.resumeCoupons);
    }

    @Nullable
    public final String getExpiresTitle() {
        return this.expiresTitle;
    }

    @NotNull
    public final List<SubscriptionCouponInfo> getResumeCoupons() {
        return this.resumeCoupons;
    }

    @NotNull
    public final List<VipSkuDetail> getVipList() {
        return this.vipList;
    }

    public int hashCode() {
        int iHashCode = this.vipList.hashCode() * 31;
        String str = this.expiresTitle;
        return this.resumeCoupons.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        List<VipSkuDetail> list = this.vipList;
        String str = this.expiresTitle;
        List<SubscriptionCouponInfo> list2 = this.resumeCoupons;
        StringBuilder sb = new StringBuilder("SubscribeVipInfo(vipList=");
        sb.append(list);
        sb.append(", expiresTitle=");
        sb.append(str);
        sb.append(", resumeCoupons=");
        return dv9.m(sb, list2, ")");
    }

    public SubscribeVipInfo(List list, String str, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i2 & 4) != 0 ? EmptyList.INSTANCE : list2);
    }
}
