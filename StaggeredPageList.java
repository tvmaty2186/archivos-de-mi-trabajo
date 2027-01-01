package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/StaggeredPageList;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isFinished", "", "batchId", "showSessionId", "", "lastBookId", "lastPlayListId", "lists", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "()I", "getBatchId", "getShowSessionId", "()Ljava/lang/String;", "getLastBookId", "getLastPlayListId", "getLists", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StaggeredPageList extends BaseBean {

    @SerializedName("batch_id")
    private final int batchId;

    @SerializedName("is_finished")
    private final int isFinished;

    @SerializedName("last_book_id")
    @Nullable
    private final String lastBookId;

    @SerializedName("last_playlist_id")
    @Nullable
    private final String lastPlayListId;

    @Nullable
    private final List<HallBookBean> lists;

    @SerializedName("show_session_id")
    @Nullable
    private final String showSessionId;

    public /* synthetic */ StaggeredPageList(int i2, int i3, String str, String str2, String str3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StaggeredPageList copy$default(StaggeredPageList staggeredPageList, int i2, int i3, String str, String str2, String str3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = staggeredPageList.isFinished;
        }
        if ((i4 & 2) != 0) {
            i3 = staggeredPageList.batchId;
        }
        if ((i4 & 4) != 0) {
            str = staggeredPageList.showSessionId;
        }
        if ((i4 & 8) != 0) {
            str2 = staggeredPageList.lastBookId;
        }
        if ((i4 & 16) != 0) {
            str3 = staggeredPageList.lastPlayListId;
        }
        if ((i4 & 32) != 0) {
            list = staggeredPageList.lists;
        }
        String str4 = str3;
        List list2 = list;
        return staggeredPageList.copy(i2, i3, str, str2, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsFinished() {
        return this.isFinished;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBatchId() {
        return this.batchId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShowSessionId() {
        return this.showSessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastBookId() {
        return this.lastBookId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLastPlayListId() {
        return this.lastPlayListId;
    }

    @Nullable
    public final List<HallBookBean> component6() {
        return this.lists;
    }

    @NotNull
    public final StaggeredPageList copy(int isFinished, int batchId, @Nullable String showSessionId, @Nullable String lastBookId, @Nullable String lastPlayListId, @Nullable List<HallBookBean> lists) {
        return new StaggeredPageList(isFinished, batchId, showSessionId, lastBookId, lastPlayListId, lists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaggeredPageList)) {
            return false;
        }
        StaggeredPageList staggeredPageList = (StaggeredPageList) other;
        return this.isFinished == staggeredPageList.isFinished && this.batchId == staggeredPageList.batchId && Intrinsics.b(this.showSessionId, staggeredPageList.showSessionId) && Intrinsics.b(this.lastBookId, staggeredPageList.lastBookId) && Intrinsics.b(this.lastPlayListId, staggeredPageList.lastPlayListId) && Intrinsics.b(this.lists, staggeredPageList.lists);
    }

    public final int getBatchId() {
        return this.batchId;
    }

    @Nullable
    public final String getLastBookId() {
        return this.lastBookId;
    }

    @Nullable
    public final String getLastPlayListId() {
        return this.lastPlayListId;
    }

    @Nullable
    public final List<HallBookBean> getLists() {
        return this.lists;
    }

    @Nullable
    public final String getShowSessionId() {
        return this.showSessionId;
    }

    public int hashCode() {
        int iD = ij6.d(this.batchId, Integer.hashCode(this.isFinished) * 31, 31);
        String str = this.showSessionId;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastBookId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastPlayListId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<HallBookBean> list = this.lists;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final int isFinished() {
        return this.isFinished;
    }

    @NotNull
    public String toString() {
        int i2 = this.isFinished;
        int i3 = this.batchId;
        String str = this.showSessionId;
        String str2 = this.lastBookId;
        String str3 = this.lastPlayListId;
        List<HallBookBean> list = this.lists;
        StringBuilder sbM = jl5.m(i2, i3, "StaggeredPageList(isFinished=", ", batchId=", ", showSessionId=");
        dv9.x(sbM, str, ", lastBookId=", str2, ", lastPlayListId=");
        sbM.append(str3);
        sbM.append(", lists=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }

    public StaggeredPageList(int i2, int i3, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<HallBookBean> list) {
        this.isFinished = i2;
        this.batchId = i3;
        this.showSessionId = str;
        this.lastBookId = str2;
        this.lastPlayListId = str3;
        this.lists = list;
    }
}
