package com.newleaf.app.android.victor.vip;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.dv9;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010'J\u001f\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010)J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003Jq\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0014\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0083\u0004J\n\u00107\u001a\u00020\bHÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R&\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u0016\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001b¨\u00069"}, d2 = {"Lcom/newleaf/app/android/victor/vip/VipInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "subtitle", "", "vip_name", "vipBenefitTitle", "adVipBenefitTitle", "vipTabLocation", "", "vip_list", "", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "adVipList", "uiStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;I)V", "getSubtitle", "()Ljava/lang/String;", "setSubtitle", "(Ljava/lang/String;)V", "getVip_name", "setVip_name", "getVipBenefitTitle", "setVipBenefitTitle", "getAdVipBenefitTitle", "setAdVipBenefitTitle", "getVipTabLocation", "()I", "setVipTabLocation", "(I)V", "getVip_list", "()Ljava/util/List;", "setVip_list", "(Ljava/util/List;)V", "getAdVipList", "setAdVipList", "getUiStyle", "getVipTitleByType", "type", "(Ljava/lang/Integer;)Ljava/lang/String;", "getVipListByType", "(Ljava/lang/Integer;)Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipInfo extends BaseBean {

    @SerializedName("ad_vip_benefit_title")
    @Nullable
    private String adVipBenefitTitle;

    @SerializedName("ad_vip_list")
    @Nullable
    private List<VipSkuDetail> adVipList;

    @Nullable
    private String subtitle;

    @SerializedName("ui_style")
    private final int uiStyle;

    @SerializedName("vip_benefit_title")
    @Nullable
    private String vipBenefitTitle;

    @SerializedName("vip_tab_location")
    private int vipTabLocation;

    @Nullable
    private List<VipSkuDetail> vip_list;

    @Nullable
    private String vip_name;

    public /* synthetic */ VipInfo(String str, String str2, String str3, String str4, int i2, List list, List list2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? 1 : i2, (i4 & 32) != 0 ? null : list, (i4 & 64) != 0 ? null : list2, (i4 & 128) != 0 ? 1 : i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipInfo copy$default(VipInfo vipInfo, String str, String str2, String str3, String str4, int i2, List list, List list2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = vipInfo.subtitle;
        }
        if ((i4 & 2) != 0) {
            str2 = vipInfo.vip_name;
        }
        if ((i4 & 4) != 0) {
            str3 = vipInfo.vipBenefitTitle;
        }
        if ((i4 & 8) != 0) {
            str4 = vipInfo.adVipBenefitTitle;
        }
        if ((i4 & 16) != 0) {
            i2 = vipInfo.vipTabLocation;
        }
        if ((i4 & 32) != 0) {
            list = vipInfo.vip_list;
        }
        if ((i4 & 64) != 0) {
            list2 = vipInfo.adVipList;
        }
        if ((i4 & 128) != 0) {
            i3 = vipInfo.uiStyle;
        }
        List list3 = list2;
        int i5 = i3;
        int i6 = i2;
        List list4 = list;
        return vipInfo.copy(str, str2, str3, str4, i6, list4, list3, i5);
    }

    public static /* synthetic */ List getVipListByType$default(VipInfo vipInfo, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = Integer.valueOf(vipInfo.vipTabLocation);
        }
        return vipInfo.getVipListByType(num);
    }

    public static /* synthetic */ String getVipTitleByType$default(VipInfo vipInfo, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = Integer.valueOf(vipInfo.vipTabLocation);
        }
        return vipInfo.getVipTitleByType(num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVip_name() {
        return this.vip_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVipTabLocation() {
        return this.vipTabLocation;
    }

    @Nullable
    public final List<VipSkuDetail> component6() {
        return this.vip_list;
    }

    @Nullable
    public final List<VipSkuDetail> component7() {
        return this.adVipList;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUiStyle() {
        return this.uiStyle;
    }

    @NotNull
    public final VipInfo copy(@Nullable String subtitle, @Nullable String vip_name, @Nullable String vipBenefitTitle, @Nullable String adVipBenefitTitle, int vipTabLocation, @Nullable List<VipSkuDetail> vip_list, @Nullable List<VipSkuDetail> adVipList, int uiStyle) {
        return new VipInfo(subtitle, vip_name, vipBenefitTitle, adVipBenefitTitle, vipTabLocation, vip_list, adVipList, uiStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipInfo)) {
            return false;
        }
        VipInfo vipInfo = (VipInfo) other;
        return Intrinsics.b(this.subtitle, vipInfo.subtitle) && Intrinsics.b(this.vip_name, vipInfo.vip_name) && Intrinsics.b(this.vipBenefitTitle, vipInfo.vipBenefitTitle) && Intrinsics.b(this.adVipBenefitTitle, vipInfo.adVipBenefitTitle) && this.vipTabLocation == vipInfo.vipTabLocation && Intrinsics.b(this.vip_list, vipInfo.vip_list) && Intrinsics.b(this.adVipList, vipInfo.adVipList) && this.uiStyle == vipInfo.uiStyle;
    }

    @Nullable
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getAdVipList() {
        return this.adVipList;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getUiStyle() {
        return this.uiStyle;
    }

    @Nullable
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getVipListByType(@Nullable Integer type) {
        if (type != null && type.intValue() == 1) {
            return this.vip_list;
        }
        return (type != null && type.intValue() == 2) ? this.adVipList : this.vip_list;
    }

    public final int getVipTabLocation() {
        return this.vipTabLocation;
    }

    @Nullable
    public final String getVipTitleByType(@Nullable Integer type) {
        if (type != null && type.intValue() == 1) {
            return this.vipBenefitTitle;
        }
        return (type != null && type.intValue() == 2) ? this.adVipBenefitTitle : this.vipBenefitTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getVip_list() {
        return this.vip_list;
    }

    @Nullable
    public final String getVip_name() {
        return this.vip_name;
    }

    public int hashCode() {
        String str = this.subtitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vip_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vipBenefitTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.adVipBenefitTitle;
        int iD = ij6.d(this.vipTabLocation, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        List<VipSkuDetail> list = this.vip_list;
        int iHashCode4 = (iD + (list == null ? 0 : list.hashCode())) * 31;
        List<VipSkuDetail> list2 = this.adVipList;
        return Integer.hashCode(this.uiStyle) + ((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31);
    }

    public final void setAdVipBenefitTitle(@Nullable String str) {
        this.adVipBenefitTitle = str;
    }

    public final void setAdVipList(@Nullable List<VipSkuDetail> list) {
        this.adVipList = list;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setVipBenefitTitle(@Nullable String str) {
        this.vipBenefitTitle = str;
    }

    public final void setVipTabLocation(int i2) {
        this.vipTabLocation = i2;
    }

    public final void setVip_list(@Nullable List<VipSkuDetail> list) {
        this.vip_list = list;
    }

    public final void setVip_name(@Nullable String str) {
        this.vip_name = str;
    }

    @NotNull
    public String toString() {
        String str = this.subtitle;
        String str2 = this.vip_name;
        String str3 = this.vipBenefitTitle;
        String str4 = this.adVipBenefitTitle;
        int i2 = this.vipTabLocation;
        List<VipSkuDetail> list = this.vip_list;
        List<VipSkuDetail> list2 = this.adVipList;
        int i3 = this.uiStyle;
        StringBuilder sbO = dv9.o("VipInfo(subtitle=", str, ", vip_name=", str2, ", vipBenefitTitle=");
        dv9.x(sbO, str3, ", adVipBenefitTitle=", str4, ", vipTabLocation=");
        sbO.append(i2);
        sbO.append(", vip_list=");
        sbO.append(list);
        sbO.append(", adVipList=");
        sbO.append(list2);
        sbO.append(", uiStyle=");
        sbO.append(i3);
        sbO.append(")");
        return sbO.toString();
    }

    public VipInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, @Nullable List<VipSkuDetail> list, @Nullable List<VipSkuDetail> list2, int i3) {
        this.subtitle = str;
        this.vip_name = str2;
        this.vipBenefitTitle = str3;
        this.adVipBenefitTitle = str4;
        this.vipTabLocation = i2;
        this.vip_list = list;
        this.adVipList = list2;
        this.uiStyle = i3;
    }

    public VipInfo() {
        this(null, null, null, null, 0, null, null, 0, 255, null);
    }
}
