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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/bean/VipEntryInfoResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "mark", "", "good", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "vipBanner", "Lcom/newleaf/app/android/victor/bean/VipEntryBannerInfo;", "<init>", "(Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/VipSkuDetail;Lcom/newleaf/app/android/victor/bean/VipEntryBannerInfo;)V", "getMark", "()Ljava/lang/String;", "setMark", "(Ljava/lang/String;)V", "getGood", "()Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "setGood", "(Lcom/newleaf/app/android/victor/bean/VipSkuDetail;)V", "getVipBanner", "()Lcom/newleaf/app/android/victor/bean/VipEntryBannerInfo;", "setVipBanner", "(Lcom/newleaf/app/android/victor/bean/VipEntryBannerInfo;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipEntryInfoResp extends BaseBean {

    @Nullable
    private VipSkuDetail good;

    @Nullable
    private String mark;

    @SerializedName("vip_banner")
    @Nullable
    private VipEntryBannerInfo vipBanner;

    public /* synthetic */ VipEntryInfoResp(String str, VipSkuDetail vipSkuDetail, VipEntryBannerInfo vipEntryBannerInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : vipSkuDetail, (i2 & 4) != 0 ? null : vipEntryBannerInfo);
    }

    public static /* synthetic */ VipEntryInfoResp copy$default(VipEntryInfoResp vipEntryInfoResp, String str, VipSkuDetail vipSkuDetail, VipEntryBannerInfo vipEntryBannerInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = vipEntryInfoResp.mark;
        }
        if ((i2 & 2) != 0) {
            vipSkuDetail = vipEntryInfoResp.good;
        }
        if ((i2 & 4) != 0) {
            vipEntryBannerInfo = vipEntryInfoResp.vipBanner;
        }
        return vipEntryInfoResp.copy(str, vipSkuDetail, vipEntryBannerInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMark() {
        return this.mark;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VipSkuDetail getGood() {
        return this.good;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VipEntryBannerInfo getVipBanner() {
        return this.vipBanner;
    }

    @NotNull
    public final VipEntryInfoResp copy(@Nullable String mark, @Nullable VipSkuDetail good, @Nullable VipEntryBannerInfo vipBanner) {
        return new VipEntryInfoResp(mark, good, vipBanner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipEntryInfoResp)) {
            return false;
        }
        VipEntryInfoResp vipEntryInfoResp = (VipEntryInfoResp) other;
        return Intrinsics.b(this.mark, vipEntryInfoResp.mark) && Intrinsics.b(this.good, vipEntryInfoResp.good) && Intrinsics.b(this.vipBanner, vipEntryInfoResp.vipBanner);
    }

    @Nullable
    public final VipSkuDetail getGood() {
        return this.good;
    }

    @Nullable
    public final String getMark() {
        return this.mark;
    }

    @Nullable
    public final VipEntryBannerInfo getVipBanner() {
        return this.vipBanner;
    }

    public int hashCode() {
        String str = this.mark;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        VipSkuDetail vipSkuDetail = this.good;
        int iHashCode2 = (iHashCode + (vipSkuDetail == null ? 0 : vipSkuDetail.hashCode())) * 31;
        VipEntryBannerInfo vipEntryBannerInfo = this.vipBanner;
        return iHashCode2 + (vipEntryBannerInfo != null ? vipEntryBannerInfo.hashCode() : 0);
    }

    public final void setGood(@Nullable VipSkuDetail vipSkuDetail) {
        this.good = vipSkuDetail;
    }

    public final void setMark(@Nullable String str) {
        this.mark = str;
    }

    public final void setVipBanner(@Nullable VipEntryBannerInfo vipEntryBannerInfo) {
        this.vipBanner = vipEntryBannerInfo;
    }

    @NotNull
    public String toString() {
        return "VipEntryInfoResp(mark=" + this.mark + ", good=" + this.good + ", vipBanner=" + this.vipBanner + ")";
    }

    public VipEntryInfoResp(@Nullable String str, @Nullable VipSkuDetail vipSkuDetail, @Nullable VipEntryBannerInfo vipEntryBannerInfo) {
        this.mark = str;
        this.good = vipSkuDetail;
        this.vipBanner = vipEntryBannerInfo;
    }

    public VipEntryInfoResp() {
        this(null, null, null, 7, null);
    }
}
