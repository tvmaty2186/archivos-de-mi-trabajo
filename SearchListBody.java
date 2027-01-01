package com.newleaf.app.android.victor.search;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.ij6;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\tHÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/search/SearchListBody;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "search", "", "lists", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "recommendList", "page", "", "limit", "total", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;III)V", "getSearch", "()Ljava/lang/String;", "getLists", "()Ljava/util/List;", "getRecommendList", "getPage", "()I", "getLimit", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SearchListBody extends BaseBean {
    private final int limit;

    @Nullable
    private final List<HallBookBean> lists;
    private final int page;

    @SerializedName("recommend_list")
    @Nullable
    private final List<HallBookBean> recommendList;

    @Nullable
    private final String search;
    private final int total;

    public SearchListBody(@Nullable String str, @Nullable List<HallBookBean> list, @Nullable List<HallBookBean> list2, int i2, int i3, int i4) {
        this.search = str;
        this.lists = list;
        this.recommendList = list2;
        this.page = i2;
        this.limit = i3;
        this.total = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchListBody copy$default(SearchListBody searchListBody, String str, List list, List list2, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = searchListBody.search;
        }
        if ((i5 & 2) != 0) {
            list = searchListBody.lists;
        }
        if ((i5 & 4) != 0) {
            list2 = searchListBody.recommendList;
        }
        if ((i5 & 8) != 0) {
            i2 = searchListBody.page;
        }
        if ((i5 & 16) != 0) {
            i3 = searchListBody.limit;
        }
        if ((i5 & 32) != 0) {
            i4 = searchListBody.total;
        }
        int i6 = i3;
        int i7 = i4;
        return searchListBody.copy(str, list, list2, i2, i6, i7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearch() {
        return this.search;
    }

    @Nullable
    public final List<HallBookBean> component2() {
        return this.lists;
    }

    @Nullable
    public final List<HallBookBean> component3() {
        return this.recommendList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final SearchListBody copy(@Nullable String search, @Nullable List<HallBookBean> lists, @Nullable List<HallBookBean> recommendList, int page, int limit, int total) {
        return new SearchListBody(search, lists, recommendList, page, limit, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchListBody)) {
            return false;
        }
        SearchListBody searchListBody = (SearchListBody) other;
        return Intrinsics.b(this.search, searchListBody.search) && Intrinsics.b(this.lists, searchListBody.lists) && Intrinsics.b(this.recommendList, searchListBody.recommendList) && this.page == searchListBody.page && this.limit == searchListBody.limit && this.total == searchListBody.total;
    }

    public final int getLimit() {
        return this.limit;
    }

    @Nullable
    public final List<HallBookBean> getLists() {
        return this.lists;
    }

    public final int getPage() {
        return this.page;
    }

    @Nullable
    public final List<HallBookBean> getRecommendList() {
        return this.recommendList;
    }

    @Nullable
    public final String getSearch() {
        return this.search;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.search;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<HallBookBean> list = this.lists;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<HallBookBean> list2 = this.recommendList;
        return Integer.hashCode(this.total) + ij6.d(this.limit, ij6.d(this.page, (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        String str = this.search;
        List<HallBookBean> list = this.lists;
        List<HallBookBean> list2 = this.recommendList;
        int i2 = this.page;
        int i3 = this.limit;
        int i4 = this.total;
        StringBuilder sb = new StringBuilder("SearchListBody(search=");
        sb.append(str);
        sb.append(", lists=");
        sb.append(list);
        sb.append(", recommendList=");
        sb.append(list2);
        sb.append(", page=");
        sb.append(i2);
        sb.append(", limit=");
        return js1.h(i3, i4, ", total=", ")", sb);
    }
}
