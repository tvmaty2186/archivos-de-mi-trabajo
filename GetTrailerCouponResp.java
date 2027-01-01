package com.newleaf.app.android.victor.notice.bean;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/notice/bean/GetTrailerCouponResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "couponStatus", "", "receivedCoupons", "couponsValidCountdown", "", "leftDays", "setRemind", "<init>", "(IIJII)V", "getCouponStatus", "()I", "getReceivedCoupons", "getCouponsValidCountdown", "()J", "getLeftDays", "getSetRemind", "setSetRemind", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetTrailerCouponResp extends BaseBean {

    @SerializedName("get_coupon_status")
    private final int couponStatus;

    @SerializedName("count_down")
    private final long couponsValidCountdown;

    @SerializedName("left_days")
    private final int leftDays;

    @SerializedName("today_received_coupons")
    private final int receivedCoupons;

    @Expose(deserialize = false, serialize = false)
    private int setRemind;

    public /* synthetic */ GetTrailerCouponResp(int i2, int i3, long j, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0L : j, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0 : i5);
    }

    public static /* synthetic */ GetTrailerCouponResp copy$default(GetTrailerCouponResp getTrailerCouponResp, int i2, int i3, long j, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = getTrailerCouponResp.couponStatus;
        }
        if ((i6 & 2) != 0) {
            i3 = getTrailerCouponResp.receivedCoupons;
        }
        if ((i6 & 4) != 0) {
            j = getTrailerCouponResp.couponsValidCountdown;
        }
        if ((i6 & 8) != 0) {
            i4 = getTrailerCouponResp.leftDays;
        }
        if ((i6 & 16) != 0) {
            i5 = getTrailerCouponResp.setRemind;
        }
        long j2 = j;
        return getTrailerCouponResp.copy(i2, i3, j2, i4, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCouponStatus() {
        return this.couponStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getReceivedCoupons() {
        return this.receivedCoupons;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCouponsValidCountdown() {
        return this.couponsValidCountdown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLeftDays() {
        return this.leftDays;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSetRemind() {
        return this.setRemind;
    }

    @NotNull
    public final GetTrailerCouponResp copy(int couponStatus, int receivedCoupons, long couponsValidCountdown, int leftDays, int setRemind) {
        return new GetTrailerCouponResp(couponStatus, receivedCoupons, couponsValidCountdown, leftDays, setRemind);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTrailerCouponResp)) {
            return false;
        }
        GetTrailerCouponResp getTrailerCouponResp = (GetTrailerCouponResp) other;
        return this.couponStatus == getTrailerCouponResp.couponStatus && this.receivedCoupons == getTrailerCouponResp.receivedCoupons && this.couponsValidCountdown == getTrailerCouponResp.couponsValidCountdown && this.leftDays == getTrailerCouponResp.leftDays && this.setRemind == getTrailerCouponResp.setRemind;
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

    public final int getSetRemind() {
        return this.setRemind;
    }

    public int hashCode() {
        return Integer.hashCode(this.setRemind) + ij6.d(this.leftDays, y02.c(ij6.d(this.receivedCoupons, Integer.hashCode(this.couponStatus) * 31, 31), 31, this.couponsValidCountdown), 31);
    }

    public final void setSetRemind(int i2) {
        this.setRemind = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.couponStatus;
        int i3 = this.receivedCoupons;
        long j = this.couponsValidCountdown;
        int i4 = this.leftDays;
        int i5 = this.setRemind;
        StringBuilder sbM = jl5.m(i2, i3, "GetTrailerCouponResp(couponStatus=", ", receivedCoupons=", ", couponsValidCountdown=");
        yz0.r(sbM, j, ", leftDays=", i4);
        return v10.i(sbM, ", setRemind=", i5, ")");
    }

    public GetTrailerCouponResp(int i2, int i3, long j, int i4, int i5) {
        this.couponStatus = i2;
        this.receivedCoupons = i3;
        this.couponsValidCountdown = j;
        this.leftDays = i4;
        this.setRemind = i5;
    }

    public GetTrailerCouponResp() {
        this(0, 0, 0L, 0, 0, 31, null);
    }
}
