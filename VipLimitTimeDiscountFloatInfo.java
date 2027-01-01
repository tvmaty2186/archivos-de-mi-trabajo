package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountFloatInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isShowSus", "", "svg", "", "image", "showClose", "maxCloseCount", "<init>", "(ILjava/lang/String;Ljava/lang/String;II)V", "()I", "setShowSus", "(I)V", "getSvg", "()Ljava/lang/String;", "getImage", "getShowClose", "getMaxCloseCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipLimitTimeDiscountFloatInfo extends BaseBean {

    @Nullable
    private final String image;

    @SerializedName("is_show_sus")
    private int isShowSus;

    @SerializedName("max_close_count")
    private final int maxCloseCount;

    @SerializedName("show_close")
    private final int showClose;

    @Nullable
    private final String svg;

    public /* synthetic */ VipLimitTimeDiscountFloatInfo(int i2, String str, String str2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i5 & 2) != 0 ? "" : str, (i5 & 4) != 0 ? "" : str2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4);
    }

    public static /* synthetic */ VipLimitTimeDiscountFloatInfo copy$default(VipLimitTimeDiscountFloatInfo vipLimitTimeDiscountFloatInfo, int i2, String str, String str2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = vipLimitTimeDiscountFloatInfo.isShowSus;
        }
        if ((i5 & 2) != 0) {
            str = vipLimitTimeDiscountFloatInfo.svg;
        }
        if ((i5 & 4) != 0) {
            str2 = vipLimitTimeDiscountFloatInfo.image;
        }
        if ((i5 & 8) != 0) {
            i3 = vipLimitTimeDiscountFloatInfo.showClose;
        }
        if ((i5 & 16) != 0) {
            i4 = vipLimitTimeDiscountFloatInfo.maxCloseCount;
        }
        int i6 = i4;
        String str3 = str2;
        return vipLimitTimeDiscountFloatInfo.copy(i2, str, str3, i3, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsShowSus() {
        return this.isShowSus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSvg() {
        return this.svg;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getShowClose() {
        return this.showClose;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxCloseCount() {
        return this.maxCloseCount;
    }

    @NotNull
    public final VipLimitTimeDiscountFloatInfo copy(int isShowSus, @Nullable String svg, @Nullable String image, int showClose, int maxCloseCount) {
        return new VipLimitTimeDiscountFloatInfo(isShowSus, svg, image, showClose, maxCloseCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipLimitTimeDiscountFloatInfo)) {
            return false;
        }
        VipLimitTimeDiscountFloatInfo vipLimitTimeDiscountFloatInfo = (VipLimitTimeDiscountFloatInfo) other;
        return this.isShowSus == vipLimitTimeDiscountFloatInfo.isShowSus && Intrinsics.b(this.svg, vipLimitTimeDiscountFloatInfo.svg) && Intrinsics.b(this.image, vipLimitTimeDiscountFloatInfo.image) && this.showClose == vipLimitTimeDiscountFloatInfo.showClose && this.maxCloseCount == vipLimitTimeDiscountFloatInfo.maxCloseCount;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    public final int getMaxCloseCount() {
        return this.maxCloseCount;
    }

    public final int getShowClose() {
        return this.showClose;
    }

    @Nullable
    public final String getSvg() {
        return this.svg;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.isShowSus) * 31;
        String str = this.svg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.image;
        return Integer.hashCode(this.maxCloseCount) + ij6.d(this.showClose, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final int isShowSus() {
        return this.isShowSus;
    }

    public final void setShowSus(int i2) {
        this.isShowSus = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.isShowSus;
        String str = this.svg;
        String str2 = this.image;
        int i3 = this.showClose;
        int i4 = this.maxCloseCount;
        StringBuilder sbN = dv9.n(i2, "VipLimitTimeDiscountFloatInfo(isShowSus=", ", svg=", str, ", image=");
        yz0.l(i3, str2, ", showClose=", ", maxCloseCount=", sbN);
        return js1.k(sbN, ")", i4);
    }

    public VipLimitTimeDiscountFloatInfo(int i2, @Nullable String str, @Nullable String str2, int i3, int i4) {
        this.isShowSus = i2;
        this.svg = str;
        this.image = str2;
        this.showClose = i3;
        this.maxCloseCount = i4;
    }
}
