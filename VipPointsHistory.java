package com.newleaf.app.android.victor.profile.record;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0007HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R*\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/profile/record/VipPointsHistory;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "list", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/profile/record/RecordDetail;", "Lkotlin/collections/ArrayList;", "totalPage", "", "<init>", "(Ljava/util/ArrayList;I)V", "getList", "()Ljava/util/ArrayList;", "getTotalPage", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipPointsHistory extends BaseBean {

    @SerializedName("vip_points_log")
    @Nullable
    private final ArrayList<RecordDetail> list;

    @SerializedName("total_page")
    private final int totalPage;

    public VipPointsHistory(@Nullable ArrayList<RecordDetail> arrayList, int i2) {
        this.list = arrayList;
        this.totalPage = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipPointsHistory copy$default(VipPointsHistory vipPointsHistory, ArrayList arrayList, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            arrayList = vipPointsHistory.list;
        }
        if ((i3 & 2) != 0) {
            i2 = vipPointsHistory.totalPage;
        }
        return vipPointsHistory.copy(arrayList, i2);
    }

    @Nullable
    public final ArrayList<RecordDetail> component1() {
        return this.list;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalPage() {
        return this.totalPage;
    }

    @NotNull
    public final VipPointsHistory copy(@Nullable ArrayList<RecordDetail> list, int totalPage) {
        return new VipPointsHistory(list, totalPage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipPointsHistory)) {
            return false;
        }
        VipPointsHistory vipPointsHistory = (VipPointsHistory) other;
        return Intrinsics.b(this.list, vipPointsHistory.list) && this.totalPage == vipPointsHistory.totalPage;
    }

    @Nullable
    public final ArrayList<RecordDetail> getList() {
        return this.list;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        ArrayList<RecordDetail> arrayList = this.list;
        return Integer.hashCode(this.totalPage) + ((arrayList == null ? 0 : arrayList.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "VipPointsHistory(list=" + this.list + ", totalPage=" + this.totalPage + ")";
    }
}
