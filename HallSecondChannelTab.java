package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J]\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001J\u0014\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0005HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001e\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u001c\"\u0004\b!\u0010\u001e¨\u00060"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTab;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tabId", "", "tabName", "", "tabPic", "tabMd5", "isCurrent", "isShowFilter", "", "tabCategory", "isShowRedPoint", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIZ)V", "getTabId", "()I", "setTabId", "(I)V", "getTabName", "()Ljava/lang/String;", "setTabName", "(Ljava/lang/String;)V", "getTabPic", "setTabPic", "getTabMd5", "setTabMd5", "setCurrent", "()Z", "setShowFilter", "(Z)V", "getTabCategory", "setTabCategory", "setShowRedPoint", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallSecondChannelTab extends BaseBean {

    @SerializedName("is_current")
    private int isCurrent;

    @SerializedName("is_show_filter")
    private boolean isShowFilter;

    @SerializedName("is_show_red_point")
    private boolean isShowRedPoint;

    @SerializedName("tab_category")
    private int tabCategory;

    @SerializedName("tab_id")
    private int tabId;

    @SerializedName("tab_md5")
    @NotNull
    private String tabMd5;

    @SerializedName("tab_name")
    @Nullable
    private String tabName;

    @SerializedName("tab_pic")
    @Nullable
    private String tabPic;

    public /* synthetic */ HallSecondChannelTab(int i2, String str, String str2, String str3, int i3, boolean z, int i4, boolean z2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i5 & 2) != 0 ? "" : str, (i5 & 4) != 0 ? "" : str2, (i5 & 8) != 0 ? "" : str3, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? false : z, (i5 & 64) != 0 ? 0 : i4, (i5 & 128) != 0 ? false : z2);
    }

    public static /* synthetic */ HallSecondChannelTab copy$default(HallSecondChannelTab hallSecondChannelTab, int i2, String str, String str2, String str3, int i3, boolean z, int i4, boolean z2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = hallSecondChannelTab.tabId;
        }
        if ((i5 & 2) != 0) {
            str = hallSecondChannelTab.tabName;
        }
        if ((i5 & 4) != 0) {
            str2 = hallSecondChannelTab.tabPic;
        }
        if ((i5 & 8) != 0) {
            str3 = hallSecondChannelTab.tabMd5;
        }
        if ((i5 & 16) != 0) {
            i3 = hallSecondChannelTab.isCurrent;
        }
        if ((i5 & 32) != 0) {
            z = hallSecondChannelTab.isShowFilter;
        }
        if ((i5 & 64) != 0) {
            i4 = hallSecondChannelTab.tabCategory;
        }
        if ((i5 & 128) != 0) {
            z2 = hallSecondChannelTab.isShowRedPoint;
        }
        int i6 = i4;
        boolean z3 = z2;
        int i7 = i3;
        boolean z4 = z;
        return hallSecondChannelTab.copy(i2, str, str2, str3, i7, z4, i6, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTabId() {
        return this.tabId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTabName() {
        return this.tabName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTabPic() {
        return this.tabPic;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTabMd5() {
        return this.tabMd5;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIsCurrent() {
        return this.isCurrent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsShowFilter() {
        return this.isShowFilter;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTabCategory() {
        return this.tabCategory;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsShowRedPoint() {
        return this.isShowRedPoint;
    }

    @NotNull
    public final HallSecondChannelTab copy(int tabId, @Nullable String tabName, @Nullable String tabPic, @NotNull String tabMd5, int isCurrent, boolean isShowFilter, int tabCategory, boolean isShowRedPoint) {
        tabMd5.getClass();
        return new HallSecondChannelTab(tabId, tabName, tabPic, tabMd5, isCurrent, isShowFilter, tabCategory, isShowRedPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallSecondChannelTab)) {
            return false;
        }
        HallSecondChannelTab hallSecondChannelTab = (HallSecondChannelTab) other;
        return this.tabId == hallSecondChannelTab.tabId && Intrinsics.b(this.tabName, hallSecondChannelTab.tabName) && Intrinsics.b(this.tabPic, hallSecondChannelTab.tabPic) && Intrinsics.b(this.tabMd5, hallSecondChannelTab.tabMd5) && this.isCurrent == hallSecondChannelTab.isCurrent && this.isShowFilter == hallSecondChannelTab.isShowFilter && this.tabCategory == hallSecondChannelTab.tabCategory && this.isShowRedPoint == hallSecondChannelTab.isShowRedPoint;
    }

    public final int getTabCategory() {
        return this.tabCategory;
    }

    public final int getTabId() {
        return this.tabId;
    }

    @NotNull
    public final String getTabMd5() {
        return this.tabMd5;
    }

    @Nullable
    public final String getTabName() {
        return this.tabName;
    }

    @Nullable
    public final String getTabPic() {
        return this.tabPic;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.tabId) * 31;
        String str = this.tabName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tabPic;
        return Boolean.hashCode(this.isShowRedPoint) + ij6.d(this.tabCategory, qub.a(ij6.d(this.isCurrent, y02.d((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.tabMd5), 31), 31, this.isShowFilter), 31);
    }

    public final int isCurrent() {
        return this.isCurrent;
    }

    public final boolean isShowFilter() {
        return this.isShowFilter;
    }

    public final boolean isShowRedPoint() {
        return this.isShowRedPoint;
    }

    public final void setCurrent(int i2) {
        this.isCurrent = i2;
    }

    public final void setShowFilter(boolean z) {
        this.isShowFilter = z;
    }

    public final void setShowRedPoint(boolean z) {
        this.isShowRedPoint = z;
    }

    public final void setTabCategory(int i2) {
        this.tabCategory = i2;
    }

    public final void setTabId(int i2) {
        this.tabId = i2;
    }

    public final void setTabMd5(@NotNull String str) {
        str.getClass();
        this.tabMd5 = str;
    }

    public final void setTabName(@Nullable String str) {
        this.tabName = str;
    }

    public final void setTabPic(@Nullable String str) {
        this.tabPic = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.tabId;
        String str = this.tabName;
        String str2 = this.tabPic;
        String str3 = this.tabMd5;
        int i3 = this.isCurrent;
        boolean z = this.isShowFilter;
        int i4 = this.tabCategory;
        boolean z2 = this.isShowRedPoint;
        StringBuilder sbN = dv9.n(i2, "HallSecondChannelTab(tabId=", ", tabName=", str, ", tabPic=");
        dv9.x(sbN, str2, ", tabMd5=", str3, ", isCurrent=");
        sbN.append(i3);
        sbN.append(", isShowFilter=");
        sbN.append(z);
        sbN.append(", tabCategory=");
        sbN.append(i4);
        sbN.append(", isShowRedPoint=");
        sbN.append(z2);
        sbN.append(")");
        return sbN.toString();
    }

    public HallSecondChannelTab(int i2, @Nullable String str, @Nullable String str2, @NotNull String str3, int i3, boolean z, int i4, boolean z2) {
        str3.getClass();
        this.tabId = i2;
        this.tabName = str;
        this.tabPic = str2;
        this.tabMd5 = str3;
        this.isCurrent = i3;
        this.isShowFilter = z;
        this.tabCategory = i4;
        this.isShowRedPoint = z2;
    }
}
