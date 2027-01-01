package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u001d\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rHÆ\u0003J[\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rHÆ\u0001J\u0014\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0006HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001a\"\u0004\b\u001d\u0010\u001cR.\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006."}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/DiscoverCategoryInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "sortNum", "", "categoryType", "categoryName", "", "isShowAll", "", "isExpand", "list", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/FilterTagInfo;", "Lkotlin/collections/ArrayList;", "<init>", "(IILjava/lang/String;ZZLjava/util/ArrayList;)V", "getSortNum", "()I", "setSortNum", "(I)V", "getCategoryType", "setCategoryType", "getCategoryName", "()Ljava/lang/String;", "setCategoryName", "(Ljava/lang/String;)V", "()Z", "setShowAll", "(Z)V", "setExpand", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DiscoverCategoryInfo extends BaseBean {

    @SerializedName("category_name")
    @Nullable
    private String categoryName;

    @SerializedName("category_type")
    private int categoryType;
    private boolean isExpand;

    @SerializedName("is_show_all")
    private boolean isShowAll;

    @Nullable
    private ArrayList<FilterTagInfo> list;

    @SerializedName("sort_num")
    private int sortNum;

    public /* synthetic */ DiscoverCategoryInfo(int i2, int i3, String str, boolean z, boolean z2, ArrayList arrayList, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? false : z2, (i4 & 32) != 0 ? null : arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscoverCategoryInfo copy$default(DiscoverCategoryInfo discoverCategoryInfo, int i2, int i3, String str, boolean z, boolean z2, ArrayList arrayList, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = discoverCategoryInfo.sortNum;
        }
        if ((i4 & 2) != 0) {
            i3 = discoverCategoryInfo.categoryType;
        }
        if ((i4 & 4) != 0) {
            str = discoverCategoryInfo.categoryName;
        }
        if ((i4 & 8) != 0) {
            z = discoverCategoryInfo.isShowAll;
        }
        if ((i4 & 16) != 0) {
            z2 = discoverCategoryInfo.isExpand;
        }
        if ((i4 & 32) != 0) {
            arrayList = discoverCategoryInfo.list;
        }
        boolean z3 = z2;
        ArrayList arrayList2 = arrayList;
        return discoverCategoryInfo.copy(i2, i3, str, z, z3, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSortNum() {
        return this.sortNum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCategoryType() {
        return this.categoryType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsShowAll() {
        return this.isShowAll;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsExpand() {
        return this.isExpand;
    }

    @Nullable
    public final ArrayList<FilterTagInfo> component6() {
        return this.list;
    }

    @NotNull
    public final DiscoverCategoryInfo copy(int sortNum, int categoryType, @Nullable String categoryName, boolean isShowAll, boolean isExpand, @Nullable ArrayList<FilterTagInfo> list) {
        return new DiscoverCategoryInfo(sortNum, categoryType, categoryName, isShowAll, isExpand, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoverCategoryInfo)) {
            return false;
        }
        DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) other;
        return this.sortNum == discoverCategoryInfo.sortNum && this.categoryType == discoverCategoryInfo.categoryType && Intrinsics.b(this.categoryName, discoverCategoryInfo.categoryName) && this.isShowAll == discoverCategoryInfo.isShowAll && this.isExpand == discoverCategoryInfo.isExpand && Intrinsics.b(this.list, discoverCategoryInfo.list);
    }

    @Nullable
    public final String getCategoryName() {
        return this.categoryName;
    }

    public final int getCategoryType() {
        return this.categoryType;
    }

    @Nullable
    public final ArrayList<FilterTagInfo> getList() {
        return this.list;
    }

    public final int getSortNum() {
        return this.sortNum;
    }

    public int hashCode() {
        int iD = ij6.d(this.categoryType, Integer.hashCode(this.sortNum) * 31, 31);
        String str = this.categoryName;
        int iA = qub.a(qub.a((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.isShowAll), 31, this.isExpand);
        ArrayList<FilterTagInfo> arrayList = this.list;
        return iA + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final boolean isExpand() {
        return this.isExpand;
    }

    public final boolean isShowAll() {
        return this.isShowAll;
    }

    public final void setCategoryName(@Nullable String str) {
        this.categoryName = str;
    }

    public final void setCategoryType(int i2) {
        this.categoryType = i2;
    }

    public final void setExpand(boolean z) {
        this.isExpand = z;
    }

    public final void setList(@Nullable ArrayList<FilterTagInfo> arrayList) {
        this.list = arrayList;
    }

    public final void setShowAll(boolean z) {
        this.isShowAll = z;
    }

    public final void setSortNum(int i2) {
        this.sortNum = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.sortNum;
        int i3 = this.categoryType;
        String str = this.categoryName;
        boolean z = this.isShowAll;
        boolean z2 = this.isExpand;
        ArrayList<FilterTagInfo> arrayList = this.list;
        StringBuilder sbM = jl5.m(i2, i3, "DiscoverCategoryInfo(sortNum=", ", categoryType=", ", categoryName=");
        dv9.y(sbM, str, ", isShowAll=", z, ", isExpand=");
        sbM.append(z2);
        sbM.append(", list=");
        sbM.append(arrayList);
        sbM.append(")");
        return sbM.toString();
    }

    public DiscoverCategoryInfo(int i2, int i3, @Nullable String str, boolean z, boolean z2, @Nullable ArrayList<FilterTagInfo> arrayList) {
        this.sortNum = i2;
        this.categoryType = i3;
        this.categoryName = str;
        this.isShowAll = z;
        this.isExpand = z2;
        this.list = arrayList;
    }

    public DiscoverCategoryInfo() {
        this(0, 0, null, false, false, null, 63, null);
    }
}
