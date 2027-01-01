package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010#Jh\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020\rHÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#¨\u00064"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/UpgradeVipBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "currentVipTitle", "currentVip", "Lcom/newleaf/app/android/victor/player/bean/CurrentVipInfo;", "upgradeTitle", "upgradeVipList", "", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "storeTips", "popupBundleSwitch", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/CurrentVipInfo;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getCurrentVipTitle", "setCurrentVipTitle", "getCurrentVip", "()Lcom/newleaf/app/android/victor/player/bean/CurrentVipInfo;", "setCurrentVip", "(Lcom/newleaf/app/android/victor/player/bean/CurrentVipInfo;)V", "getUpgradeTitle", "setUpgradeTitle", "getUpgradeVipList", "()Ljava/util/List;", "setUpgradeVipList", "(Ljava/util/List;)V", "getStoreTips", "setStoreTips", "getPopupBundleSwitch", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/player/bean/CurrentVipInfo;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/player/bean/UpgradeVipBean;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpgradeVipBean extends BaseBean {

    @SerializedName("current_vip")
    @Nullable
    private CurrentVipInfo currentVip;

    @SerializedName("current_vip_title")
    @Nullable
    private String currentVipTitle;

    @SerializedName("popup_bundle_switch")
    @Nullable
    private final Integer popupBundleSwitch;

    @SerializedName("store_tips")
    @Nullable
    private String storeTips;

    @Nullable
    private String title;

    @SerializedName("upgrade_title")
    @Nullable
    private String upgradeTitle;

    @SerializedName("upgrade_vip_list")
    @Nullable
    private List<VipSkuDetail> upgradeVipList;

    public /* synthetic */ UpgradeVipBean(String str, String str2, CurrentVipInfo currentVipInfo, String str3, List list, String str4, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : currentVipInfo, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? null : num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpgradeVipBean copy$default(UpgradeVipBean upgradeVipBean, String str, String str2, CurrentVipInfo currentVipInfo, String str3, List list, String str4, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = upgradeVipBean.title;
        }
        if ((i2 & 2) != 0) {
            str2 = upgradeVipBean.currentVipTitle;
        }
        if ((i2 & 4) != 0) {
            currentVipInfo = upgradeVipBean.currentVip;
        }
        if ((i2 & 8) != 0) {
            str3 = upgradeVipBean.upgradeTitle;
        }
        if ((i2 & 16) != 0) {
            list = upgradeVipBean.upgradeVipList;
        }
        if ((i2 & 32) != 0) {
            str4 = upgradeVipBean.storeTips;
        }
        if ((i2 & 64) != 0) {
            num = upgradeVipBean.popupBundleSwitch;
        }
        String str5 = str4;
        Integer num2 = num;
        List list2 = list;
        CurrentVipInfo currentVipInfo2 = currentVipInfo;
        return upgradeVipBean.copy(str, str2, currentVipInfo2, str3, list2, str5, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentVipTitle() {
        return this.currentVipTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CurrentVipInfo getCurrentVip() {
        return this.currentVip;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUpgradeTitle() {
        return this.upgradeTitle;
    }

    @Nullable
    public final List<VipSkuDetail> component5() {
        return this.upgradeVipList;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStoreTips() {
        return this.storeTips;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    @NotNull
    public final UpgradeVipBean copy(@Nullable String title, @Nullable String currentVipTitle, @Nullable CurrentVipInfo currentVip, @Nullable String upgradeTitle, @Nullable List<VipSkuDetail> upgradeVipList, @Nullable String storeTips, @Nullable Integer popupBundleSwitch) {
        return new UpgradeVipBean(title, currentVipTitle, currentVip, upgradeTitle, upgradeVipList, storeTips, popupBundleSwitch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpgradeVipBean)) {
            return false;
        }
        UpgradeVipBean upgradeVipBean = (UpgradeVipBean) other;
        return Intrinsics.b(this.title, upgradeVipBean.title) && Intrinsics.b(this.currentVipTitle, upgradeVipBean.currentVipTitle) && Intrinsics.b(this.currentVip, upgradeVipBean.currentVip) && Intrinsics.b(this.upgradeTitle, upgradeVipBean.upgradeTitle) && Intrinsics.b(this.upgradeVipList, upgradeVipBean.upgradeVipList) && Intrinsics.b(this.storeTips, upgradeVipBean.storeTips) && Intrinsics.b(this.popupBundleSwitch, upgradeVipBean.popupBundleSwitch);
    }

    @Nullable
    public final CurrentVipInfo getCurrentVip() {
        return this.currentVip;
    }

    @Nullable
    public final String getCurrentVipTitle() {
        return this.currentVipTitle;
    }

    @Nullable
    public final Integer getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    @Nullable
    public final String getStoreTips() {
        return this.storeTips;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUpgradeTitle() {
        return this.upgradeTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getUpgradeVipList() {
        return this.upgradeVipList;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.currentVipTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CurrentVipInfo currentVipInfo = this.currentVip;
        int iHashCode3 = (iHashCode2 + (currentVipInfo == null ? 0 : currentVipInfo.hashCode())) * 31;
        String str3 = this.upgradeTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<VipSkuDetail> list = this.upgradeVipList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.storeTips;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.popupBundleSwitch;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final void setCurrentVip(@Nullable CurrentVipInfo currentVipInfo) {
        this.currentVip = currentVipInfo;
    }

    public final void setCurrentVipTitle(@Nullable String str) {
        this.currentVipTitle = str;
    }

    public final void setStoreTips(@Nullable String str) {
        this.storeTips = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setUpgradeTitle(@Nullable String str) {
        this.upgradeTitle = str;
    }

    public final void setUpgradeVipList(@Nullable List<VipSkuDetail> list) {
        this.upgradeVipList = list;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.currentVipTitle;
        CurrentVipInfo currentVipInfo = this.currentVip;
        String str3 = this.upgradeTitle;
        List<VipSkuDetail> list = this.upgradeVipList;
        String str4 = this.storeTips;
        Integer num = this.popupBundleSwitch;
        StringBuilder sbO = dv9.o("UpgradeVipBean(title=", str, ", currentVipTitle=", str2, ", currentVip=");
        sbO.append(currentVipInfo);
        sbO.append(", upgradeTitle=");
        sbO.append(str3);
        sbO.append(", upgradeVipList=");
        sbO.append(list);
        sbO.append(", storeTips=");
        sbO.append(str4);
        sbO.append(", popupBundleSwitch=");
        sbO.append(num);
        sbO.append(")");
        return sbO.toString();
    }

    public UpgradeVipBean(@Nullable String str, @Nullable String str2, @Nullable CurrentVipInfo currentVipInfo, @Nullable String str3, @Nullable List<VipSkuDetail> list, @Nullable String str4, @Nullable Integer num) {
        this.title = str;
        this.currentVipTitle = str2;
        this.currentVip = currentVipInfo;
        this.upgradeTitle = str3;
        this.upgradeVipList = list;
        this.storeTips = str4;
        this.popupBundleSwitch = num;
    }

    public UpgradeVipBean() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
