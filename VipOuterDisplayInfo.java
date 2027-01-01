package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JY\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/VipOuterDisplayInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "vipList", "", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "iapList", "Lcom/newleaf/app/android/victor/bean/SkuDetail;", "vipOuterDisplayFold", "", "iapOuterDisplayFold", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;II)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getVipList", "()Ljava/util/List;", "getIapList", "getVipOuterDisplayFold", "()I", "getIapOuterDisplayFold", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipOuterDisplayInfo extends BaseBean {

    @SerializedName("iap_list")
    @Nullable
    private final List<SkuDetail> iapList;

    @SerializedName("iap_outer_display_fold")
    private final int iapOuterDisplayFold;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @SerializedName("vip_list")
    @Nullable
    private final List<VipSkuDetail> vipList;

    @SerializedName("vip_outer_display_fold")
    private final int vipOuterDisplayFold;

    public /* synthetic */ VipOuterDisplayInfo(String str, String str2, List list, List list2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? null : list, (i4 & 8) != 0 ? null : list2, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipOuterDisplayInfo copy$default(VipOuterDisplayInfo vipOuterDisplayInfo, String str, String str2, List list, List list2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = vipOuterDisplayInfo.title;
        }
        if ((i4 & 2) != 0) {
            str2 = vipOuterDisplayInfo.subtitle;
        }
        if ((i4 & 4) != 0) {
            list = vipOuterDisplayInfo.vipList;
        }
        if ((i4 & 8) != 0) {
            list2 = vipOuterDisplayInfo.iapList;
        }
        if ((i4 & 16) != 0) {
            i2 = vipOuterDisplayInfo.vipOuterDisplayFold;
        }
        if ((i4 & 32) != 0) {
            i3 = vipOuterDisplayInfo.iapOuterDisplayFold;
        }
        int i5 = i2;
        int i6 = i3;
        return vipOuterDisplayInfo.copy(str, str2, list, list2, i5, i6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final List<VipSkuDetail> component3() {
        return this.vipList;
    }

    @Nullable
    public final List<SkuDetail> component4() {
        return this.iapList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVipOuterDisplayFold() {
        return this.vipOuterDisplayFold;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIapOuterDisplayFold() {
        return this.iapOuterDisplayFold;
    }

    @NotNull
    public final VipOuterDisplayInfo copy(@Nullable String title, @Nullable String subtitle, @Nullable List<VipSkuDetail> vipList, @Nullable List<SkuDetail> iapList, int vipOuterDisplayFold, int iapOuterDisplayFold) {
        return new VipOuterDisplayInfo(title, subtitle, vipList, iapList, vipOuterDisplayFold, iapOuterDisplayFold);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipOuterDisplayInfo)) {
            return false;
        }
        VipOuterDisplayInfo vipOuterDisplayInfo = (VipOuterDisplayInfo) other;
        return Intrinsics.b(this.title, vipOuterDisplayInfo.title) && Intrinsics.b(this.subtitle, vipOuterDisplayInfo.subtitle) && Intrinsics.b(this.vipList, vipOuterDisplayInfo.vipList) && Intrinsics.b(this.iapList, vipOuterDisplayInfo.iapList) && this.vipOuterDisplayFold == vipOuterDisplayInfo.vipOuterDisplayFold && this.iapOuterDisplayFold == vipOuterDisplayInfo.iapOuterDisplayFold;
    }

    @Nullable
    public final List<SkuDetail> getIapList() {
        return this.iapList;
    }

    public final int getIapOuterDisplayFold() {
        return this.iapOuterDisplayFold;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<VipSkuDetail> getVipList() {
        return this.vipList;
    }

    public final int getVipOuterDisplayFold() {
        return this.vipOuterDisplayFold;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<VipSkuDetail> list = this.vipList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<SkuDetail> list2 = this.iapList;
        return Integer.hashCode(this.iapOuterDisplayFold) + ij6.d(this.vipOuterDisplayFold, (iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31, 31);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        List<VipSkuDetail> list = this.vipList;
        List<SkuDetail> list2 = this.iapList;
        int i2 = this.vipOuterDisplayFold;
        int i3 = this.iapOuterDisplayFold;
        StringBuilder sbO = dv9.o("VipOuterDisplayInfo(title=", str, ", subtitle=", str2, ", vipList=");
        sbO.append(list);
        sbO.append(", iapList=");
        sbO.append(list2);
        sbO.append(", vipOuterDisplayFold=");
        return js1.h(i2, i3, ", iapOuterDisplayFold=", ")", sbO);
    }

    public VipOuterDisplayInfo(@Nullable String str, @Nullable String str2, @Nullable List<VipSkuDetail> list, @Nullable List<SkuDetail> list2, int i2, int i3) {
        this.title = str;
        this.subtitle = str2;
        this.vipList = list;
        this.iapList = list2;
        this.vipOuterDisplayFold = i2;
        this.iapOuterDisplayFold = i3;
    }

    public VipOuterDisplayInfo() {
        this(null, null, null, null, 0, 0, 63, null);
    }
}
