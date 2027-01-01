package com.newleaf.app.android.victor.profile.store;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.dv9;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001dJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JM\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/profile/store/StoreVipOption;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "defaultTab", "", "vipBenefitTitle", "", "adVipBenefitTitle", "vipList", "", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "adVipList", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDefaultTab", "()I", "getVipBenefitTitle", "()Ljava/lang/String;", "setVipBenefitTitle", "(Ljava/lang/String;)V", "getAdVipBenefitTitle", "setAdVipBenefitTitle", "getVipList", "()Ljava/util/List;", "setVipList", "(Ljava/util/List;)V", "getAdVipList", "setAdVipList", "getVipListByTitle", "type", "(Ljava/lang/Integer;)Ljava/lang/String;", "getVipListByType", "(Ljava/lang/Integer;)Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StoreVipOption extends BaseBean {

    @Nullable
    private String adVipBenefitTitle;

    @Nullable
    private List<VipSkuDetail> adVipList;
    private final int defaultTab;

    @Nullable
    private String vipBenefitTitle;

    @NotNull
    private List<VipSkuDetail> vipList;

    public /* synthetic */ StoreVipOption(int i2, String str, String str2, List list, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, list, (i3 & 16) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreVipOption copy$default(StoreVipOption storeVipOption, int i2, String str, String str2, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = storeVipOption.defaultTab;
        }
        if ((i3 & 2) != 0) {
            str = storeVipOption.vipBenefitTitle;
        }
        if ((i3 & 4) != 0) {
            str2 = storeVipOption.adVipBenefitTitle;
        }
        if ((i3 & 8) != 0) {
            list = storeVipOption.vipList;
        }
        if ((i3 & 16) != 0) {
            list2 = storeVipOption.adVipList;
        }
        List list3 = list2;
        String str3 = str2;
        return storeVipOption.copy(i2, str, str3, list, list3);
    }

    public static /* synthetic */ String getVipListByTitle$default(StoreVipOption storeVipOption, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = Integer.valueOf(storeVipOption.defaultTab);
        }
        return storeVipOption.getVipListByTitle(num);
    }

    public static /* synthetic */ List getVipListByType$default(StoreVipOption storeVipOption, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = Integer.valueOf(storeVipOption.defaultTab);
        }
        return storeVipOption.getVipListByType(num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDefaultTab() {
        return this.defaultTab;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    @NotNull
    public final List<VipSkuDetail> component4() {
        return this.vipList;
    }

    @Nullable
    public final List<VipSkuDetail> component5() {
        return this.adVipList;
    }

    @NotNull
    public final StoreVipOption copy(int defaultTab, @Nullable String vipBenefitTitle, @Nullable String adVipBenefitTitle, @NotNull List<VipSkuDetail> vipList, @Nullable List<VipSkuDetail> adVipList) {
        vipList.getClass();
        return new StoreVipOption(defaultTab, vipBenefitTitle, adVipBenefitTitle, vipList, adVipList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreVipOption)) {
            return false;
        }
        StoreVipOption storeVipOption = (StoreVipOption) other;
        return this.defaultTab == storeVipOption.defaultTab && Intrinsics.b(this.vipBenefitTitle, storeVipOption.vipBenefitTitle) && Intrinsics.b(this.adVipBenefitTitle, storeVipOption.adVipBenefitTitle) && Intrinsics.b(this.vipList, storeVipOption.vipList) && Intrinsics.b(this.adVipList, storeVipOption.adVipList);
    }

    @Nullable
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getAdVipList() {
        return this.adVipList;
    }

    public final int getDefaultTab() {
        return this.defaultTab;
    }

    @Nullable
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    @NotNull
    public final List<VipSkuDetail> getVipList() {
        return this.vipList;
    }

    @Nullable
    public final String getVipListByTitle(@Nullable Integer type) {
        return (type != null && type.intValue() == 2) ? this.adVipBenefitTitle : this.vipBenefitTitle;
    }

    @NotNull
    public final List<VipSkuDetail> getVipListByType(@Nullable Integer type) {
        if (type == null || type.intValue() != 2) {
            return this.vipList;
        }
        List<VipSkuDetail> list = this.adVipList;
        return list == null ? this.vipList : list;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.defaultTab) * 31;
        String str = this.vipBenefitTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.adVipBenefitTitle;
        int iA = dv9.a((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.vipList);
        List<VipSkuDetail> list = this.adVipList;
        return iA + (list != null ? list.hashCode() : 0);
    }

    public final void setAdVipBenefitTitle(@Nullable String str) {
        this.adVipBenefitTitle = str;
    }

    public final void setAdVipList(@Nullable List<VipSkuDetail> list) {
        this.adVipList = list;
    }

    public final void setVipBenefitTitle(@Nullable String str) {
        this.vipBenefitTitle = str;
    }

    public final void setVipList(@NotNull List<VipSkuDetail> list) {
        list.getClass();
        this.vipList = list;
    }

    @NotNull
    public String toString() {
        int i2 = this.defaultTab;
        String str = this.vipBenefitTitle;
        String str2 = this.adVipBenefitTitle;
        List<VipSkuDetail> list = this.vipList;
        List<VipSkuDetail> list2 = this.adVipList;
        StringBuilder sbN = dv9.n(i2, "StoreVipOption(defaultTab=", ", vipBenefitTitle=", str, ", adVipBenefitTitle=");
        js1.t(sbN, str2, ", vipList=", list, ", adVipList=");
        return dv9.m(sbN, list2, ")");
    }

    public StoreVipOption(int i2, @Nullable String str, @Nullable String str2, @NotNull List<VipSkuDetail> list, @Nullable List<VipSkuDetail> list2) {
        list.getClass();
        this.defaultTab = i2;
        this.vipBenefitTitle = str;
        this.adVipBenefitTitle = str2;
        this.vipList = list;
        this.adVipList = list2;
    }
}
