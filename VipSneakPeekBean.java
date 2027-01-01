package com.newleaf.app.android.victor.player.bean;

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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\tHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0018R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u0006*"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/VipSneakPeekBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "unlock_title", "", "vip_list", "", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "ad_vip_list", "defaultTab", "", "vipBenefitTitle", "adVipBenefitTitle", "store_tips", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUnlock_title", "()Ljava/lang/String;", "getVip_list", "()Ljava/util/List;", "getAd_vip_list", "getDefaultTab", "()I", "getVipBenefitTitle", "setVipBenefitTitle", "(Ljava/lang/String;)V", "getAdVipBenefitTitle", "setAdVipBenefitTitle", "getStore_tips", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipSneakPeekBean extends BaseBean {

    @SerializedName("ad_vip_benefit_title")
    @Nullable
    private String adVipBenefitTitle;

    @Nullable
    private final List<VipSkuDetail> ad_vip_list;

    @SerializedName("vip_tab_location")
    private final int defaultTab;

    @Nullable
    private final String store_tips;

    @NotNull
    private final String unlock_title;

    @SerializedName("vip_benefit_title")
    @Nullable
    private String vipBenefitTitle;

    @Nullable
    private final List<VipSkuDetail> vip_list;

    public /* synthetic */ VipSneakPeekBean(String str, List list, List list2, int i2, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i3 & 4) != 0 ? null : list2, (i3 & 8) != 0 ? 1 : i2, (i3 & 16) != 0 ? "" : str2, (i3 & 32) != 0 ? "" : str3, (i3 & 64) != 0 ? null : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipSneakPeekBean copy$default(VipSneakPeekBean vipSneakPeekBean, String str, List list, List list2, int i2, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = vipSneakPeekBean.unlock_title;
        }
        if ((i3 & 2) != 0) {
            list = vipSneakPeekBean.vip_list;
        }
        if ((i3 & 4) != 0) {
            list2 = vipSneakPeekBean.ad_vip_list;
        }
        if ((i3 & 8) != 0) {
            i2 = vipSneakPeekBean.defaultTab;
        }
        if ((i3 & 16) != 0) {
            str2 = vipSneakPeekBean.vipBenefitTitle;
        }
        if ((i3 & 32) != 0) {
            str3 = vipSneakPeekBean.adVipBenefitTitle;
        }
        if ((i3 & 64) != 0) {
            str4 = vipSneakPeekBean.store_tips;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        List list3 = list2;
        return vipSneakPeekBean.copy(str, list, list3, i2, str7, str5, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUnlock_title() {
        return this.unlock_title;
    }

    @Nullable
    public final List<VipSkuDetail> component2() {
        return this.vip_list;
    }

    @Nullable
    public final List<VipSkuDetail> component3() {
        return this.ad_vip_list;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDefaultTab() {
        return this.defaultTab;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStore_tips() {
        return this.store_tips;
    }

    @NotNull
    public final VipSneakPeekBean copy(@NotNull String unlock_title, @Nullable List<VipSkuDetail> vip_list, @Nullable List<VipSkuDetail> ad_vip_list, int defaultTab, @Nullable String vipBenefitTitle, @Nullable String adVipBenefitTitle, @Nullable String store_tips) {
        unlock_title.getClass();
        return new VipSneakPeekBean(unlock_title, vip_list, ad_vip_list, defaultTab, vipBenefitTitle, adVipBenefitTitle, store_tips);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipSneakPeekBean)) {
            return false;
        }
        VipSneakPeekBean vipSneakPeekBean = (VipSneakPeekBean) other;
        return Intrinsics.b(this.unlock_title, vipSneakPeekBean.unlock_title) && Intrinsics.b(this.vip_list, vipSneakPeekBean.vip_list) && Intrinsics.b(this.ad_vip_list, vipSneakPeekBean.ad_vip_list) && this.defaultTab == vipSneakPeekBean.defaultTab && Intrinsics.b(this.vipBenefitTitle, vipSneakPeekBean.vipBenefitTitle) && Intrinsics.b(this.adVipBenefitTitle, vipSneakPeekBean.adVipBenefitTitle) && Intrinsics.b(this.store_tips, vipSneakPeekBean.store_tips);
    }

    @Nullable
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getAd_vip_list() {
        return this.ad_vip_list;
    }

    public final int getDefaultTab() {
        return this.defaultTab;
    }

    @Nullable
    public final String getStore_tips() {
        return this.store_tips;
    }

    @NotNull
    public final String getUnlock_title() {
        return this.unlock_title;
    }

    @Nullable
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getVip_list() {
        return this.vip_list;
    }

    public int hashCode() {
        int iHashCode = this.unlock_title.hashCode() * 31;
        List<VipSkuDetail> list = this.vip_list;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<VipSkuDetail> list2 = this.ad_vip_list;
        int iD = ij6.d(this.defaultTab, (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31, 31);
        String str = this.vipBenefitTitle;
        int iHashCode3 = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.adVipBenefitTitle;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.store_tips;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setAdVipBenefitTitle(@Nullable String str) {
        this.adVipBenefitTitle = str;
    }

    public final void setVipBenefitTitle(@Nullable String str) {
        this.vipBenefitTitle = str;
    }

    @NotNull
    public String toString() {
        String str = this.unlock_title;
        List<VipSkuDetail> list = this.vip_list;
        List<VipSkuDetail> list2 = this.ad_vip_list;
        int i2 = this.defaultTab;
        String str2 = this.vipBenefitTitle;
        String str3 = this.adVipBenefitTitle;
        String str4 = this.store_tips;
        StringBuilder sb = new StringBuilder("VipSneakPeekBean(unlock_title=");
        sb.append(str);
        sb.append(", vip_list=");
        sb.append(list);
        sb.append(", ad_vip_list=");
        sb.append(list2);
        sb.append(", defaultTab=");
        sb.append(i2);
        sb.append(", vipBenefitTitle=");
        dv9.x(sb, str2, ", adVipBenefitTitle=", str3, ", store_tips=");
        return dv9.l(sb, str4, ")");
    }

    public VipSneakPeekBean(@NotNull String str, @Nullable List<VipSkuDetail> list, @Nullable List<VipSkuDetail> list2, int i2, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        str.getClass();
        this.unlock_title = str;
        this.vip_list = list;
        this.ad_vip_list = list2;
        this.defaultTab = i2;
        this.vipBenefitTitle = str2;
        this.adVipBenefitTitle = str3;
        this.store_tips = str4;
    }
}
