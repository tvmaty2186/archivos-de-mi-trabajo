package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/CurrentVipInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "vipExpire", "", "vipName", "", "vipType", "vipCategory", "statusTitle", "<init>", "(ILjava/lang/String;IILjava/lang/String;)V", "getVipExpire", "()I", "setVipExpire", "(I)V", "getVipName", "()Ljava/lang/String;", "setVipName", "(Ljava/lang/String;)V", "getVipType", "setVipType", "getVipCategory", "setVipCategory", "getStatusTitle", "setStatusTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CurrentVipInfo extends BaseBean {

    @SerializedName("status_title")
    @Nullable
    private String statusTitle;

    @SerializedName("vip_category")
    private int vipCategory;

    @SerializedName("vip_expire")
    private int vipExpire;

    @SerializedName("vip_name")
    @Nullable
    private String vipName;

    @SerializedName("vip_type")
    private int vipType;

    public /* synthetic */ CurrentVipInfo(int i2, String str, int i3, int i4, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? "" : str, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4, (i5 & 16) != 0 ? "" : str2);
    }

    public static /* synthetic */ CurrentVipInfo copy$default(CurrentVipInfo currentVipInfo, int i2, String str, int i3, int i4, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = currentVipInfo.vipExpire;
        }
        if ((i5 & 2) != 0) {
            str = currentVipInfo.vipName;
        }
        if ((i5 & 4) != 0) {
            i3 = currentVipInfo.vipType;
        }
        if ((i5 & 8) != 0) {
            i4 = currentVipInfo.vipCategory;
        }
        if ((i5 & 16) != 0) {
            str2 = currentVipInfo.statusTitle;
        }
        String str3 = str2;
        int i6 = i3;
        return currentVipInfo.copy(i2, str, i6, i4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVipExpire() {
        return this.vipExpire;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVipName() {
        return this.vipName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVipType() {
        return this.vipType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVipCategory() {
        return this.vipCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatusTitle() {
        return this.statusTitle;
    }

    @NotNull
    public final CurrentVipInfo copy(int vipExpire, @Nullable String vipName, int vipType, int vipCategory, @Nullable String statusTitle) {
        return new CurrentVipInfo(vipExpire, vipName, vipType, vipCategory, statusTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentVipInfo)) {
            return false;
        }
        CurrentVipInfo currentVipInfo = (CurrentVipInfo) other;
        return this.vipExpire == currentVipInfo.vipExpire && Intrinsics.b(this.vipName, currentVipInfo.vipName) && this.vipType == currentVipInfo.vipType && this.vipCategory == currentVipInfo.vipCategory && Intrinsics.b(this.statusTitle, currentVipInfo.statusTitle);
    }

    @Nullable
    public final String getStatusTitle() {
        return this.statusTitle;
    }

    public final int getVipCategory() {
        return this.vipCategory;
    }

    public final int getVipExpire() {
        return this.vipExpire;
    }

    @Nullable
    public final String getVipName() {
        return this.vipName;
    }

    public final int getVipType() {
        return this.vipType;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.vipExpire) * 31;
        String str = this.vipName;
        int iD = ij6.d(this.vipCategory, ij6.d(this.vipType, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.statusTitle;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setStatusTitle(@Nullable String str) {
        this.statusTitle = str;
    }

    public final void setVipCategory(int i2) {
        this.vipCategory = i2;
    }

    public final void setVipExpire(int i2) {
        this.vipExpire = i2;
    }

    public final void setVipName(@Nullable String str) {
        this.vipName = str;
    }

    public final void setVipType(int i2) {
        this.vipType = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.vipExpire;
        String str = this.vipName;
        int i3 = this.vipType;
        int i4 = this.vipCategory;
        String str2 = this.statusTitle;
        StringBuilder sbN = dv9.n(i2, "CurrentVipInfo(vipExpire=", ", vipName=", str, ", vipType=");
        dv9.r(i3, i4, ", vipCategory=", ", statusTitle=", sbN);
        return dv9.l(sbN, str2, ")");
    }

    public CurrentVipInfo(int i2, @Nullable String str, int i3, int i4, @Nullable String str2) {
        this.vipExpire = i2;
        this.vipName = str;
        this.vipType = i3;
        this.vipCategory = i4;
        this.statusTitle = str2;
    }

    public CurrentVipInfo() {
        this(0, null, 0, 0, null, 31, null);
    }
}
