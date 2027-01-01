package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/FilterBookParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "sortNum", "", "categoryType", "isShowAll", "", "list", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/FilterTagItemParams;", "Lkotlin/collections/ArrayList;", "<init>", "(IIZLjava/util/ArrayList;)V", "getSortNum", "()I", "setSortNum", "(I)V", "getCategoryType", "setCategoryType", "()Z", "setShowAll", "(Z)V", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FilterBookParams extends BaseBean {

    @SerializedName("category_type")
    private int categoryType;

    @SerializedName("is_show_all")
    private boolean isShowAll;

    @Nullable
    private ArrayList<FilterTagItemParams> list;

    @SerializedName("sort_num")
    private int sortNum;

    public /* synthetic */ FilterBookParams(int i2, int i3, boolean z, ArrayList arrayList, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? null : arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterBookParams copy$default(FilterBookParams filterBookParams, int i2, int i3, boolean z, ArrayList arrayList, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = filterBookParams.sortNum;
        }
        if ((i4 & 2) != 0) {
            i3 = filterBookParams.categoryType;
        }
        if ((i4 & 4) != 0) {
            z = filterBookParams.isShowAll;
        }
        if ((i4 & 8) != 0) {
            arrayList = filterBookParams.list;
        }
        return filterBookParams.copy(i2, i3, z, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSortNum() {
        return this.sortNum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCategoryType() {
        return this.categoryType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsShowAll() {
        return this.isShowAll;
    }

    @Nullable
    public final ArrayList<FilterTagItemParams> component4() {
        return this.list;
    }

    @NotNull
    public final FilterBookParams copy(int sortNum, int categoryType, boolean isShowAll, @Nullable ArrayList<FilterTagItemParams> list) {
        return new FilterBookParams(sortNum, categoryType, isShowAll, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterBookParams)) {
            return false;
        }
        FilterBookParams filterBookParams = (FilterBookParams) other;
        return this.sortNum == filterBookParams.sortNum && this.categoryType == filterBookParams.categoryType && this.isShowAll == filterBookParams.isShowAll && Intrinsics.b(this.list, filterBookParams.list);
    }

    public final int getCategoryType() {
        return this.categoryType;
    }

    @Nullable
    public final ArrayList<FilterTagItemParams> getList() {
        return this.list;
    }

    public final int getSortNum() {
        return this.sortNum;
    }

    public int hashCode() {
        int iA = qub.a(ij6.d(this.categoryType, Integer.hashCode(this.sortNum) * 31, 31), 31, this.isShowAll);
        ArrayList<FilterTagItemParams> arrayList = this.list;
        return iA + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final boolean isShowAll() {
        return this.isShowAll;
    }

    public final void setCategoryType(int i2) {
        this.categoryType = i2;
    }

    public final void setList(@Nullable ArrayList<FilterTagItemParams> arrayList) {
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
        boolean z = this.isShowAll;
        ArrayList<FilterTagItemParams> arrayList = this.list;
        StringBuilder sbM = jl5.m(i2, i3, "FilterBookParams(sortNum=", ", categoryType=", ", isShowAll=");
        sbM.append(z);
        sbM.append(", list=");
        sbM.append(arrayList);
        sbM.append(")");
        return sbM.toString();
    }

    public FilterBookParams(int i2, int i3, boolean z, @Nullable ArrayList<FilterTagItemParams> arrayList) {
        this.sortNum = i2;
        this.categoryType = i3;
        this.isShowAll = z;
        this.list = arrayList;
    }

    public FilterBookParams() {
        this(0, 0, false, null, 15, null);
    }
}
