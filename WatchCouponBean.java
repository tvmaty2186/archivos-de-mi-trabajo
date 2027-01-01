package com.newleaf.app.android.victor.hall.bean;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/WatchCouponBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "couponInfo", "Lcom/newleaf/app/android/victor/hall/bean/CouponInfo;", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(Lcom/newleaf/app/android/victor/hall/bean/CouponInfo;I)V", "getCouponInfo", "()Lcom/newleaf/app/android/victor/hall/bean/CouponInfo;", "getStatus", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchCouponBean extends BaseBean {

    @NotNull
    private final CouponInfo couponInfo;
    private final int status;

    public WatchCouponBean(@NotNull CouponInfo couponInfo, int i2) {
        couponInfo.getClass();
        this.couponInfo = couponInfo;
        this.status = i2;
    }

    public static /* synthetic */ WatchCouponBean copy$default(WatchCouponBean watchCouponBean, CouponInfo couponInfo, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            couponInfo = watchCouponBean.couponInfo;
        }
        if ((i3 & 2) != 0) {
            i2 = watchCouponBean.status;
        }
        return watchCouponBean.copy(couponInfo, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final WatchCouponBean copy(@NotNull CouponInfo couponInfo, int status) {
        couponInfo.getClass();
        return new WatchCouponBean(couponInfo, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchCouponBean)) {
            return false;
        }
        WatchCouponBean watchCouponBean = (WatchCouponBean) other;
        return Intrinsics.b(this.couponInfo, watchCouponBean.couponInfo) && this.status == watchCouponBean.status;
    }

    @NotNull
    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Integer.hashCode(this.status) + (this.couponInfo.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "WatchCouponBean(couponInfo=" + this.couponInfo + ", status=" + this.status + ")";
    }
}
