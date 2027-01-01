package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001f\u001a\u00020\u0005J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u001d\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000bHÆ\u0003JQ\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000bHÆ\u0001J\u0014\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u0015R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallRankDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "shelfId", "", "isSelect", "", "selectTimeOpt", "show_time_list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;IZILjava/util/ArrayList;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getShelfId", "()I", "setShelfId", "(I)V", "()Z", "setSelect", "(Z)V", "getSelectTimeOpt", "setSelectTimeOpt", "getShow_time_list", "()Ljava/util/ArrayList;", "setShow_time_list", "(Ljava/util/ArrayList;)V", "getTimeFilter", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallRankDetail extends BaseBean {
    private boolean isSelect;
    private int selectTimeOpt;
    private int shelfId;

    @Nullable
    private ArrayList<Integer> show_time_list;

    @Nullable
    private String title;

    public /* synthetic */ HallRankDetail(String str, int i2, boolean z, int i3, ArrayList arrayList, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, i2, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? null : arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallRankDetail copy$default(HallRankDetail hallRankDetail, String str, int i2, boolean z, int i3, ArrayList arrayList, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = hallRankDetail.title;
        }
        if ((i4 & 2) != 0) {
            i2 = hallRankDetail.shelfId;
        }
        if ((i4 & 4) != 0) {
            z = hallRankDetail.isSelect;
        }
        if ((i4 & 8) != 0) {
            i3 = hallRankDetail.selectTimeOpt;
        }
        if ((i4 & 16) != 0) {
            arrayList = hallRankDetail.show_time_list;
        }
        ArrayList arrayList2 = arrayList;
        boolean z2 = z;
        return hallRankDetail.copy(str, i2, z2, i3, arrayList2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getShelfId() {
        return this.shelfId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSelectTimeOpt() {
        return this.selectTimeOpt;
    }

    @Nullable
    public final ArrayList<Integer> component5() {
        return this.show_time_list;
    }

    @NotNull
    public final HallRankDetail copy(@Nullable String title, int shelfId, boolean isSelect, int selectTimeOpt, @Nullable ArrayList<Integer> show_time_list) {
        return new HallRankDetail(title, shelfId, isSelect, selectTimeOpt, show_time_list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallRankDetail)) {
            return false;
        }
        HallRankDetail hallRankDetail = (HallRankDetail) other;
        return Intrinsics.b(this.title, hallRankDetail.title) && this.shelfId == hallRankDetail.shelfId && this.isSelect == hallRankDetail.isSelect && this.selectTimeOpt == hallRankDetail.selectTimeOpt && Intrinsics.b(this.show_time_list, hallRankDetail.show_time_list);
    }

    public final int getSelectTimeOpt() {
        return this.selectTimeOpt;
    }

    public final int getShelfId() {
        return this.shelfId;
    }

    @Nullable
    public final ArrayList<Integer> getShow_time_list() {
        return this.show_time_list;
    }

    public final int getTimeFilter() {
        Integer num;
        ArrayList<Integer> arrayList = this.show_time_list;
        if (arrayList == null || (num = (Integer) CollectionsKt.R(0, arrayList)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iD = ij6.d(this.selectTimeOpt, qub.a(ij6.d(this.shelfId, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.isSelect), 31);
        ArrayList<Integer> arrayList = this.show_time_list;
        return iD + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final void setSelectTimeOpt(int i2) {
        this.selectTimeOpt = i2;
    }

    public final void setShelfId(int i2) {
        this.shelfId = i2;
    }

    public final void setShow_time_list(@Nullable ArrayList<Integer> arrayList) {
        this.show_time_list = arrayList;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        int i2 = this.shelfId;
        boolean z = this.isSelect;
        int i3 = this.selectTimeOpt;
        ArrayList<Integer> arrayList = this.show_time_list;
        StringBuilder sbL = v10.l(i2, "HallRankDetail(title=", str, ", shelfId=", ", isSelect=");
        sbL.append(z);
        sbL.append(", selectTimeOpt=");
        sbL.append(i3);
        sbL.append(", show_time_list=");
        sbL.append(arrayList);
        sbL.append(")");
        return sbL.toString();
    }

    public HallRankDetail(@Nullable String str, int i2, boolean z, int i3, @Nullable ArrayList<Integer> arrayList) {
        this.title = str;
        this.shelfId = i2;
        this.isSelect = z;
        this.selectTimeOpt = i3;
        this.show_time_list = arrayList;
    }
}
