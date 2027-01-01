package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003Ja\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/QueryBooksByTagResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isFinished", "", "showSessionId", "", "lastBookId", "books", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "recBooks", "categoryList", "Lcom/newleaf/app/android/victor/hall/bean/DiscoverCategoryInfo;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()I", "setFinished", "(I)V", "getShowSessionId", "()Ljava/lang/String;", "setShowSessionId", "(Ljava/lang/String;)V", "getLastBookId", "setLastBookId", "getBooks", "()Ljava/util/List;", "getRecBooks", "getCategoryList", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QueryBooksByTagResponse extends BaseBean {

    @Nullable
    private final List<HallBookBean> books;

    @SerializedName("category_list")
    @Nullable
    private final List<DiscoverCategoryInfo> categoryList;

    @SerializedName("is_finished")
    private int isFinished;

    @SerializedName("last_book_id")
    @Nullable
    private String lastBookId;

    @SerializedName("rec_books")
    @Nullable
    private final List<HallBookBean> recBooks;

    @SerializedName("show_session_id")
    @Nullable
    private String showSessionId;

    public /* synthetic */ QueryBooksByTagResponse(int i2, String str, String str2, List list, List list2, List list3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? null : list, (i3 & 16) != 0 ? null : list2, (i3 & 32) != 0 ? null : list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryBooksByTagResponse copy$default(QueryBooksByTagResponse queryBooksByTagResponse, int i2, String str, String str2, List list, List list2, List list3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = queryBooksByTagResponse.isFinished;
        }
        if ((i3 & 2) != 0) {
            str = queryBooksByTagResponse.showSessionId;
        }
        if ((i3 & 4) != 0) {
            str2 = queryBooksByTagResponse.lastBookId;
        }
        if ((i3 & 8) != 0) {
            list = queryBooksByTagResponse.books;
        }
        if ((i3 & 16) != 0) {
            list2 = queryBooksByTagResponse.recBooks;
        }
        if ((i3 & 32) != 0) {
            list3 = queryBooksByTagResponse.categoryList;
        }
        List list4 = list2;
        List list5 = list3;
        return queryBooksByTagResponse.copy(i2, str, str2, list, list4, list5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsFinished() {
        return this.isFinished;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShowSessionId() {
        return this.showSessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastBookId() {
        return this.lastBookId;
    }

    @Nullable
    public final List<HallBookBean> component4() {
        return this.books;
    }

    @Nullable
    public final List<HallBookBean> component5() {
        return this.recBooks;
    }

    @Nullable
    public final List<DiscoverCategoryInfo> component6() {
        return this.categoryList;
    }

    @NotNull
    public final QueryBooksByTagResponse copy(int isFinished, @Nullable String showSessionId, @Nullable String lastBookId, @Nullable List<HallBookBean> books, @Nullable List<HallBookBean> recBooks, @Nullable List<DiscoverCategoryInfo> categoryList) {
        return new QueryBooksByTagResponse(isFinished, showSessionId, lastBookId, books, recBooks, categoryList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryBooksByTagResponse)) {
            return false;
        }
        QueryBooksByTagResponse queryBooksByTagResponse = (QueryBooksByTagResponse) other;
        return this.isFinished == queryBooksByTagResponse.isFinished && Intrinsics.b(this.showSessionId, queryBooksByTagResponse.showSessionId) && Intrinsics.b(this.lastBookId, queryBooksByTagResponse.lastBookId) && Intrinsics.b(this.books, queryBooksByTagResponse.books) && Intrinsics.b(this.recBooks, queryBooksByTagResponse.recBooks) && Intrinsics.b(this.categoryList, queryBooksByTagResponse.categoryList);
    }

    @Nullable
    public final List<HallBookBean> getBooks() {
        return this.books;
    }

    @Nullable
    public final List<DiscoverCategoryInfo> getCategoryList() {
        return this.categoryList;
    }

    @Nullable
    public final String getLastBookId() {
        return this.lastBookId;
    }

    @Nullable
    public final List<HallBookBean> getRecBooks() {
        return this.recBooks;
    }

    @Nullable
    public final String getShowSessionId() {
        return this.showSessionId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.isFinished) * 31;
        String str = this.showSessionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastBookId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<HallBookBean> list = this.books;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<HallBookBean> list2 = this.recBooks;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<DiscoverCategoryInfo> list3 = this.categoryList;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public final int isFinished() {
        return this.isFinished;
    }

    public final void setFinished(int i2) {
        this.isFinished = i2;
    }

    public final void setLastBookId(@Nullable String str) {
        this.lastBookId = str;
    }

    public final void setShowSessionId(@Nullable String str) {
        this.showSessionId = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.isFinished;
        String str = this.showSessionId;
        String str2 = this.lastBookId;
        List<HallBookBean> list = this.books;
        List<HallBookBean> list2 = this.recBooks;
        List<DiscoverCategoryInfo> list3 = this.categoryList;
        StringBuilder sbN = dv9.n(i2, "QueryBooksByTagResponse(isFinished=", ", showSessionId=", str, ", lastBookId=");
        js1.t(sbN, str2, ", books=", list, ", recBooks=");
        sbN.append(list2);
        sbN.append(", categoryList=");
        sbN.append(list3);
        sbN.append(")");
        return sbN.toString();
    }

    public QueryBooksByTagResponse(int i2, @Nullable String str, @Nullable String str2, @Nullable List<HallBookBean> list, @Nullable List<HallBookBean> list2, @Nullable List<DiscoverCategoryInfo> list3) {
        this.isFinished = i2;
        this.showSessionId = str;
        this.lastBookId = str2;
        this.books = list;
        this.recBooks = list2;
        this.categoryList = list3;
    }

    public QueryBooksByTagResponse() {
        this(0, null, null, null, null, null, 63, null);
    }
}
