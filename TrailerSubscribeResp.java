package com.newleaf.app.android.victor.notice.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/notice/bean/TrailerSubscribeResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "receivedCoupons", "", "couponStatus", "couponsValidCountdown", "", "leftDays", "<init>", "(IIJI)V", "getReceivedCoupons", "()I", "getCouponStatus", "getCouponsValidCountdown", "()J", "getLeftDays", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TrailerSubscribeResp extends BaseBean {

    @SerializedName("get_coupon_status")
    private final int couponStatus;

    @SerializedName("count_down")
    private final long couponsValidCountdown;

    @SerializedName("left_days")
    private final int leftDays;

    @SerializedName("today_received_coupons")
    private final int receivedCoupons;

    public /* synthetic */ TrailerSubscribeResp(int i2, int i3, long j, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0L : j, (i5 & 8) != 0 ? 0 : i4);
    }

    public static /* synthetic */ TrailerSubscribeResp copy$default(TrailerSubscribeResp trailerSubscribeResp, int i2, int i3, long j, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = trailerSubscribeResp.receivedCoupons;
        }
        if ((i5 & 2) != 0) {
            i3 = trailerSubscribeResp.couponStatus;
        }
        if ((i5 & 4) != 0) {
            j = trailerSubscribeResp.couponsValidCountdown;
        }
        if ((i5 & 8) != 0) {
            i4 = trailerSubscribeResp.leftDays;
        }
        int i6 = i4;
        return trailerSubscribeResp.copy(i2, i3, j, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getReceivedCoupons() {
        return this.receivedCoupons;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCouponStatus() {
        return this.couponStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCouponsValidCountdown() {
        return this.couponsValidCountdown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLeftDays() {
        return this.leftDays;
    }

    @NotNull
    public final TrailerSubscribeResp copy(int receivedCoupons, int couponStatus, long couponsValidCountdown, int leftDays) {
        return new TrailerSubscribeResp(receivedCoupons, couponStatus, couponsValidCountdown, leftDays);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrailerSubscribeResp)) {
            return false;
        }
        TrailerSubscribeResp trailerSubscribeResp = (TrailerSubscribeResp) other;
        return this.receivedCoupons == trailerSubscribeResp.receivedCoupons && this.couponStatus == trailerSubscribeResp.couponStatus && this.couponsValidCountdown == trailerSubscribeResp.couponsValidCountdown && this.leftDays == trailerSubscribeResp.leftDays;
    }

    public final int getCouponStatus() {
        return this.couponStatus;
    }

    public final long getCouponsValidCountdown() {
        return this.couponsValidCountdown;
    }

    public final int getLeftDays() {
        return this.leftDays;
    }

    public final int getReceivedCoupons() {
        return this.receivedCoupons;
    }

    public int hashCode() {
        return Integer.hashCode(this.leftDays) + y02.c(ij6.d(this.couponStatus, Integer.hashCode(this.receivedCoupons) * 31, 31), 31, this.couponsValidCountdown);
    }

    @NotNull
    public String toString() {
        int i2 = this.receivedCoupons;
        int i3 = this.couponStatus;
        long j = this.couponsValidCountdown;
        int i4 = this.leftDays;
        StringBuilder sbM = jl5.m(i2, i3, "TrailerSubscribeResp(receivedCoupons=", ", couponStatus=", ", couponsValidCountdown=");
        yz0.r(sbM, j, ", leftDays=", i4);
        sbM.append(")");
        return sbM.toString();
    }

    public TrailerSubscribeResp(int i2, int i3, long j, int i4) {
        this.receivedCoupons = i2;
        this.couponStatus = i3;
        this.couponsValidCountdown = j;
        this.leftDays = i4;
    }

    public TrailerSubscribeResp() {
        this(0, 0, 0L, 0, 15, null);
    }
}
