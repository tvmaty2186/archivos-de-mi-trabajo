package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/bean/PopupInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "vipLimitTimePopup", "Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;", "retainPopup", "Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;", "comebackPagePop", "Lcom/newleaf/app/android/victor/bean/ComebackPackagePop;", "<init>", "(Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;Lcom/newleaf/app/android/victor/bean/ComebackPackagePop;)V", "getVipLimitTimePopup", "()Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;", "setVipLimitTimePopup", "(Lcom/newleaf/app/android/victor/bean/VipLimitTimePopupConfig;)V", "getRetainPopup", "()Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;", "setRetainPopup", "(Lcom/newleaf/app/android/victor/bean/CancelRetainPopupConfig;)V", "getComebackPagePop", "()Lcom/newleaf/app/android/victor/bean/ComebackPackagePop;", "setComebackPagePop", "(Lcom/newleaf/app/android/victor/bean/ComebackPackagePop;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PopupInfo extends BaseBean {

    @SerializedName("comeback_package_pop")
    @Nullable
    private ComebackPackagePop comebackPagePop;

    @SerializedName("retain_popup")
    @Nullable
    private CancelRetainPopupConfig retainPopup;

    @SerializedName("vip_limit_time_popup")
    @Nullable
    private VipLimitTimePopupConfig vipLimitTimePopup;

    public PopupInfo(@Nullable VipLimitTimePopupConfig vipLimitTimePopupConfig, @Nullable CancelRetainPopupConfig cancelRetainPopupConfig, @Nullable ComebackPackagePop comebackPackagePop) {
        this.vipLimitTimePopup = vipLimitTimePopupConfig;
        this.retainPopup = cancelRetainPopupConfig;
        this.comebackPagePop = comebackPackagePop;
    }

    public static /* synthetic */ PopupInfo copy$default(PopupInfo popupInfo, VipLimitTimePopupConfig vipLimitTimePopupConfig, CancelRetainPopupConfig cancelRetainPopupConfig, ComebackPackagePop comebackPackagePop, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            vipLimitTimePopupConfig = popupInfo.vipLimitTimePopup;
        }
        if ((i2 & 2) != 0) {
            cancelRetainPopupConfig = popupInfo.retainPopup;
        }
        if ((i2 & 4) != 0) {
            comebackPackagePop = popupInfo.comebackPagePop;
        }
        return popupInfo.copy(vipLimitTimePopupConfig, cancelRetainPopupConfig, comebackPackagePop);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VipLimitTimePopupConfig getVipLimitTimePopup() {
        return this.vipLimitTimePopup;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CancelRetainPopupConfig getRetainPopup() {
        return this.retainPopup;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ComebackPackagePop getComebackPagePop() {
        return this.comebackPagePop;
    }

    @NotNull
    public final PopupInfo copy(@Nullable VipLimitTimePopupConfig vipLimitTimePopup, @Nullable CancelRetainPopupConfig retainPopup, @Nullable ComebackPackagePop comebackPagePop) {
        return new PopupInfo(vipLimitTimePopup, retainPopup, comebackPagePop);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopupInfo)) {
            return false;
        }
        PopupInfo popupInfo = (PopupInfo) other;
        return Intrinsics.b(this.vipLimitTimePopup, popupInfo.vipLimitTimePopup) && Intrinsics.b(this.retainPopup, popupInfo.retainPopup) && Intrinsics.b(this.comebackPagePop, popupInfo.comebackPagePop);
    }

    @Nullable
    public final ComebackPackagePop getComebackPagePop() {
        return this.comebackPagePop;
    }

    @Nullable
    public final CancelRetainPopupConfig getRetainPopup() {
        return this.retainPopup;
    }

    @Nullable
    public final VipLimitTimePopupConfig getVipLimitTimePopup() {
        return this.vipLimitTimePopup;
    }

    public int hashCode() {
        VipLimitTimePopupConfig vipLimitTimePopupConfig = this.vipLimitTimePopup;
        int iHashCode = (vipLimitTimePopupConfig == null ? 0 : vipLimitTimePopupConfig.hashCode()) * 31;
        CancelRetainPopupConfig cancelRetainPopupConfig = this.retainPopup;
        int iHashCode2 = (iHashCode + (cancelRetainPopupConfig == null ? 0 : cancelRetainPopupConfig.hashCode())) * 31;
        ComebackPackagePop comebackPackagePop = this.comebackPagePop;
        return iHashCode2 + (comebackPackagePop != null ? comebackPackagePop.hashCode() : 0);
    }

    public final void setComebackPagePop(@Nullable ComebackPackagePop comebackPackagePop) {
        this.comebackPagePop = comebackPackagePop;
    }

    public final void setRetainPopup(@Nullable CancelRetainPopupConfig cancelRetainPopupConfig) {
        this.retainPopup = cancelRetainPopupConfig;
    }

    public final void setVipLimitTimePopup(@Nullable VipLimitTimePopupConfig vipLimitTimePopupConfig) {
        this.vipLimitTimePopup = vipLimitTimePopupConfig;
    }

    @NotNull
    public String toString() {
        return "PopupInfo(vipLimitTimePopup=" + this.vipLimitTimePopup + ", retainPopup=" + this.retainPopup + ", comebackPagePop=" + this.comebackPagePop + ")";
    }

    public /* synthetic */ PopupInfo(VipLimitTimePopupConfig vipLimitTimePopupConfig, CancelRetainPopupConfig cancelRetainPopupConfig, ComebackPackagePop comebackPackagePop, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(vipLimitTimePopupConfig, cancelRetainPopupConfig, (i2 & 4) != 0 ? null : comebackPackagePop);
    }
}
