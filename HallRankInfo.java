package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005HÆ\u0003JE\u0010\u0012\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R.\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR.\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallRankInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "show_time_list", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "books", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getShow_time_list", "()Ljava/util/ArrayList;", "setShow_time_list", "(Ljava/util/ArrayList;)V", "getBooks", "setBooks", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallRankInfo extends BaseBean {

    @Nullable
    private ArrayList<HallBookBean> books;

    @Nullable
    private ArrayList<Integer> show_time_list;

    public /* synthetic */ HallRankInfo(ArrayList arrayList, ArrayList arrayList2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : arrayList, (i2 & 2) != 0 ? null : arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallRankInfo copy$default(HallRankInfo hallRankInfo, ArrayList arrayList, ArrayList arrayList2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = hallRankInfo.show_time_list;
        }
        if ((i2 & 2) != 0) {
            arrayList2 = hallRankInfo.books;
        }
        return hallRankInfo.copy(arrayList, arrayList2);
    }

    @Nullable
    public final ArrayList<Integer> component1() {
        return this.show_time_list;
    }

    @Nullable
    public final ArrayList<HallBookBean> component2() {
        return this.books;
    }

    @NotNull
    public final HallRankInfo copy(@Nullable ArrayList<Integer> show_time_list, @Nullable ArrayList<HallBookBean> books) {
        return new HallRankInfo(show_time_list, books);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallRankInfo)) {
            return false;
        }
        HallRankInfo hallRankInfo = (HallRankInfo) other;
        return Intrinsics.b(this.show_time_list, hallRankInfo.show_time_list) && Intrinsics.b(this.books, hallRankInfo.books);
    }

    @Nullable
    public final ArrayList<HallBookBean> getBooks() {
        return this.books;
    }

    @Nullable
    public final ArrayList<Integer> getShow_time_list() {
        return this.show_time_list;
    }

    public int hashCode() {
        ArrayList<Integer> arrayList = this.show_time_list;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<HallBookBean> arrayList2 = this.books;
        return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final void setBooks(@Nullable ArrayList<HallBookBean> arrayList) {
        this.books = arrayList;
    }

    public final void setShow_time_list(@Nullable ArrayList<Integer> arrayList) {
        this.show_time_list = arrayList;
    }

    @NotNull
    public String toString() {
        return "HallRankInfo(show_time_list=" + this.show_time_list + ", books=" + this.books + ")";
    }

    public HallRankInfo(@Nullable ArrayList<Integer> arrayList, @Nullable ArrayList<HallBookBean> arrayList2) {
        this.show_time_list = arrayList;
        this.books = arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HallRankInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
