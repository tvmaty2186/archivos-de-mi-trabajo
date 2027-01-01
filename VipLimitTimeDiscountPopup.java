package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountPopup;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isShow", "", "popupInfo", "Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountInfo;", "vipLimitTimePopup", "Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;", "<init>", "(ILcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountInfo;Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;)V", "()I", "setShow", "(I)V", "getPopupInfo", "()Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountInfo;", "getVipLimitTimePopup", "()Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;", "setVipLimitTimePopup", "(Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipLimitTimeDiscountPopup extends BaseBean {
    private int isShow;

    @Nullable
    private final VipLimitTimeDiscountInfo popupInfo;

    @SerializedName("vip_limit_time_popup")
    @Nullable
    private VipLimitTimePopupConfig vipLimitTimePopup;

    public VipLimitTimeDiscountPopup(int i2, @Nullable VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, @Nullable VipLimitTimePopupConfig vipLimitTimePopupConfig) {
        this.isShow = i2;
        this.popupInfo = vipLimitTimeDiscountInfo;
        this.vipLimitTimePopup = vipLimitTimePopupConfig;
    }

    public static /* synthetic */ VipLimitTimeDiscountPopup copy$default(VipLimitTimeDiscountPopup vipLimitTimeDiscountPopup, int i2, VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, VipLimitTimePopupConfig vipLimitTimePopupConfig, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = vipLimitTimeDiscountPopup.isShow;
        }
        if ((i3 & 2) != 0) {
            vipLimitTimeDiscountInfo = vipLimitTimeDiscountPopup.popupInfo;
        }
        if ((i3 & 4) != 0) {
            vipLimitTimePopupConfig = vipLimitTimeDiscountPopup.vipLimitTimePopup;
        }
        return vipLimitTimeDiscountPopup.copy(i2, vipLimitTimeDiscountInfo, vipLimitTimePopupConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsShow() {
        return this.isShow;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VipLimitTimeDiscountInfo getPopupInfo() {
        return this.popupInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VipLimitTimePopupConfig getVipLimitTimePopup() {
        return this.vipLimitTimePopup;
    }

    @NotNull
    public final VipLimitTimeDiscountPopup copy(int isShow, @Nullable VipLimitTimeDiscountInfo popupInfo, @Nullable VipLimitTimePopupConfig vipLimitTimePopup) {
        return new VipLimitTimeDiscountPopup(isShow, popupInfo, vipLimitTimePopup);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipLimitTimeDiscountPopup)) {
            return false;
        }
        VipLimitTimeDiscountPopup vipLimitTimeDiscountPopup = (VipLimitTimeDiscountPopup) other;
        return this.isShow == vipLimitTimeDiscountPopup.isShow && Intrinsics.b(this.popupInfo, vipLimitTimeDiscountPopup.popupInfo) && Intrinsics.b(this.vipLimitTimePopup, vipLimitTimeDiscountPopup.vipLimitTimePopup);
    }

    @Nullable
    public final VipLimitTimeDiscountInfo getPopupInfo() {
        return this.popupInfo;
    }

    @Nullable
    public final VipLimitTimePopupConfig getVipLimitTimePopup() {
        return this.vipLimitTimePopup;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.isShow) * 31;
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.popupInfo;
        int iHashCode2 = (iHashCode + (vipLimitTimeDiscountInfo == null ? 0 : vipLimitTimeDiscountInfo.hashCode())) * 31;
        VipLimitTimePopupConfig vipLimitTimePopupConfig = this.vipLimitTimePopup;
        return iHashCode2 + (vipLimitTimePopupConfig != null ? vipLimitTimePopupConfig.hashCode() : 0);
    }

    public final int isShow() {
        return this.isShow;
    }

    public final void setShow(int i2) {
        this.isShow = i2;
    }

    public final void setVipLimitTimePopup(@Nullable VipLimitTimePopupConfig vipLimitTimePopupConfig) {
        this.vipLimitTimePopup = vipLimitTimePopupConfig;
    }

    @NotNull
    public String toString() {
        return "VipLimitTimeDiscountPopup(isShow=" + this.isShow + ", popupInfo=" + this.popupInfo + ", vipLimitTimePopup=" + this.vipLimitTimePopup + ")";
    }
}
