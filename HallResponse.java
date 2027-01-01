package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001d\u0010J\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rHÆ\u0003J\u001d\u0010K\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\rHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0091\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010N\u001a\u00020,2\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0083\u0004J\n\u0010Q\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010R\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR2\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001aR\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0014\"\u0004\b2\u0010\u0016R\"\u00103\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u00109\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0014\"\u0004\b;\u0010\u0016R\u001e\u0010<\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0014\"\u0004\b>\u0010\u0016R\"\u0010?\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b@\u00105\"\u0004\bA\u00107R \u0010B\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0018\"\u0004\bD\u0010\u001a¨\u0006S"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "hall_id", "", "searchKeywords", "", "searchKeywordList", "", "tabMd5", "searchKeyWordId", "tabList", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/HallChannelDetail;", "Lkotlin/collections/ArrayList;", "lists", "Lcom/newleaf/app/android/victor/hall/bean/HallBookShelf;", "show_session_id", "<init>", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)V", "getHall_id", "()I", "setHall_id", "(I)V", "getSearchKeywords", "()Ljava/lang/String;", "setSearchKeywords", "(Ljava/lang/String;)V", "getSearchKeywordList", "()Ljava/util/List;", "setSearchKeywordList", "(Ljava/util/List;)V", "getTabMd5", "setTabMd5", "getSearchKeyWordId", "setSearchKeyWordId", "getTabList", "()Ljava/util/ArrayList;", "setTabList", "(Ljava/util/ArrayList;)V", "getLists", "setLists", "getShow_session_id", "setShow_session_id", "isNetData", "", "()Z", "setNetData", "(Z)V", "page", "getPage", "setPage", "shelfPageSize", "getShelfPageSize", "()Ljava/lang/Integer;", "setShelfPageSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "shelfTotalNum", "getShelfTotalNum", "setShelfTotalNum", "shelfIsFinished", "getShelfIsFinished", "setShelfIsFinished", "lastShelfId", "getLastShelfId", "setLastShelfId", "shelfOrderMd5", "getShelfOrderMd5", "setShelfOrderMd5", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallResponse extends BaseBean {
    private int hall_id;
    private boolean isNetData;

    @SerializedName("last_bs_id")
    @Nullable
    private Integer lastShelfId;

    @Nullable
    private ArrayList<HallBookShelf> lists;
    private int page;

    @SerializedName("search_keyword_book_id")
    @Nullable
    private String searchKeyWordId;

    @SerializedName("search_keyword_list")
    @Nullable
    private List<String> searchKeywordList;

    @SerializedName("search_keywords")
    @Nullable
    private String searchKeywords;

    @SerializedName("is_finished")
    private int shelfIsFinished;

    @SerializedName("shelf_order_md5")
    @Nullable
    private String shelfOrderMd5;

    @SerializedName("page_size")
    @Nullable
    private Integer shelfPageSize;

    @SerializedName("total_num")
    private int shelfTotalNum;

    @Nullable
    private String show_session_id;

    @SerializedName("tab_list")
    @Nullable
    private ArrayList<HallChannelDetail> tabList;

    @SerializedName("tabs_md5")
    @Nullable
    private String tabMd5;

    public /* synthetic */ HallResponse(int i2, String str, List list, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : list, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? null : arrayList, (i3 & 64) != 0 ? null : arrayList2, (i3 & 128) != 0 ? "" : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallResponse copy$default(HallResponse hallResponse, int i2, String str, List list, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = hallResponse.hall_id;
        }
        if ((i3 & 2) != 0) {
            str = hallResponse.searchKeywords;
        }
        if ((i3 & 4) != 0) {
            list = hallResponse.searchKeywordList;
        }
        if ((i3 & 8) != 0) {
            str2 = hallResponse.tabMd5;
        }
        if ((i3 & 16) != 0) {
            str3 = hallResponse.searchKeyWordId;
        }
        if ((i3 & 32) != 0) {
            arrayList = hallResponse.tabList;
        }
        if ((i3 & 64) != 0) {
            arrayList2 = hallResponse.lists;
        }
        if ((i3 & 128) != 0) {
            str4 = hallResponse.show_session_id;
        }
        ArrayList arrayList3 = arrayList2;
        String str5 = str4;
        String str6 = str3;
        ArrayList arrayList4 = arrayList;
        return hallResponse.copy(i2, str, list, str2, str6, arrayList4, arrayList3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHall_id() {
        return this.hall_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchKeywords() {
        return this.searchKeywords;
    }

    @Nullable
    public final List<String> component3() {
        return this.searchKeywordList;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTabMd5() {
        return this.tabMd5;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchKeyWordId() {
        return this.searchKeyWordId;
    }

    @Nullable
    public final ArrayList<HallChannelDetail> component6() {
        return this.tabList;
    }

    @Nullable
    public final ArrayList<HallBookShelf> component7() {
        return this.lists;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    @NotNull
    public final HallResponse copy(int hall_id, @Nullable String searchKeywords, @Nullable List<String> searchKeywordList, @Nullable String tabMd5, @Nullable String searchKeyWordId, @Nullable ArrayList<HallChannelDetail> tabList, @Nullable ArrayList<HallBookShelf> lists, @Nullable String show_session_id) {
        return new HallResponse(hall_id, searchKeywords, searchKeywordList, tabMd5, searchKeyWordId, tabList, lists, show_session_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallResponse)) {
            return false;
        }
        HallResponse hallResponse = (HallResponse) other;
        return this.hall_id == hallResponse.hall_id && Intrinsics.b(this.searchKeywords, hallResponse.searchKeywords) && Intrinsics.b(this.searchKeywordList, hallResponse.searchKeywordList) && Intrinsics.b(this.tabMd5, hallResponse.tabMd5) && Intrinsics.b(this.searchKeyWordId, hallResponse.searchKeyWordId) && Intrinsics.b(this.tabList, hallResponse.tabList) && Intrinsics.b(this.lists, hallResponse.lists) && Intrinsics.b(this.show_session_id, hallResponse.show_session_id);
    }

    public final int getHall_id() {
        return this.hall_id;
    }

    @Nullable
    public final Integer getLastShelfId() {
        return this.lastShelfId;
    }

    @Nullable
    public final ArrayList<HallBookShelf> getLists() {
        return this.lists;
    }

    public final int getPage() {
        return this.page;
    }

    @Nullable
    public final String getSearchKeyWordId() {
        return this.searchKeyWordId;
    }

    @Nullable
    public final List<String> getSearchKeywordList() {
        return this.searchKeywordList;
    }

    @Nullable
    public final String getSearchKeywords() {
        return this.searchKeywords;
    }

    public final int getShelfIsFinished() {
        return this.shelfIsFinished;
    }

    @Nullable
    public final String getShelfOrderMd5() {
        return this.shelfOrderMd5;
    }

    @Nullable
    public final Integer getShelfPageSize() {
        return this.shelfPageSize;
    }

    public final int getShelfTotalNum() {
        return this.shelfTotalNum;
    }

    @Nullable
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    @Nullable
    public final ArrayList<HallChannelDetail> getTabList() {
        return this.tabList;
    }

    @Nullable
    public final String getTabMd5() {
        return this.tabMd5;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.hall_id) * 31;
        String str = this.searchKeywords;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.searchKeywordList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.tabMd5;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchKeyWordId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<HallChannelDetail> arrayList = this.tabList;
        int iHashCode6 = (iHashCode5 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<HallBookShelf> arrayList2 = this.lists;
        int iHashCode7 = (iHashCode6 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str4 = this.show_session_id;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isNetData, reason: from getter */
    public final boolean getIsNetData() {
        return this.isNetData;
    }

    public final void setHall_id(int i2) {
        this.hall_id = i2;
    }

    public final void setLastShelfId(@Nullable Integer num) {
        this.lastShelfId = num;
    }

    public final void setLists(@Nullable ArrayList<HallBookShelf> arrayList) {
        this.lists = arrayList;
    }

    public final void setNetData(boolean z) {
        this.isNetData = z;
    }

    public final void setPage(int i2) {
        this.page = i2;
    }

    public final void setSearchKeyWordId(@Nullable String str) {
        this.searchKeyWordId = str;
    }

    public final void setSearchKeywordList(@Nullable List<String> list) {
        this.searchKeywordList = list;
    }

    public final void setSearchKeywords(@Nullable String str) {
        this.searchKeywords = str;
    }

    public final void setShelfIsFinished(int i2) {
        this.shelfIsFinished = i2;
    }

    public final void setShelfOrderMd5(@Nullable String str) {
        this.shelfOrderMd5 = str;
    }

    public final void setShelfPageSize(@Nullable Integer num) {
        this.shelfPageSize = num;
    }

    public final void setShelfTotalNum(int i2) {
        this.shelfTotalNum = i2;
    }

    public final void setShow_session_id(@Nullable String str) {
        this.show_session_id = str;
    }

    public final void setTabList(@Nullable ArrayList<HallChannelDetail> arrayList) {
        this.tabList = arrayList;
    }

    public final void setTabMd5(@Nullable String str) {
        this.tabMd5 = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.hall_id;
        String str = this.searchKeywords;
        List<String> list = this.searchKeywordList;
        String str2 = this.tabMd5;
        String str3 = this.searchKeyWordId;
        ArrayList<HallChannelDetail> arrayList = this.tabList;
        ArrayList<HallBookShelf> arrayList2 = this.lists;
        String str4 = this.show_session_id;
        StringBuilder sbN = dv9.n(i2, "HallResponse(hall_id=", ", searchKeywords=", str, ", searchKeywordList=");
        sbN.append(list);
        sbN.append(", tabMd5=");
        sbN.append(str2);
        sbN.append(", searchKeyWordId=");
        sbN.append(str3);
        sbN.append(", tabList=");
        sbN.append(arrayList);
        sbN.append(", lists=");
        sbN.append(arrayList2);
        sbN.append(", show_session_id=");
        sbN.append(str4);
        sbN.append(")");
        return sbN.toString();
    }

    public HallResponse(int i2, @Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable String str3, @Nullable ArrayList<HallChannelDetail> arrayList, @Nullable ArrayList<HallBookShelf> arrayList2, @Nullable String str4) {
        this.hall_id = i2;
        this.searchKeywords = str;
        this.searchKeywordList = list;
        this.tabMd5 = str2;
        this.searchKeyWordId = str3;
        this.tabList = arrayList;
        this.lists = arrayList2;
        this.show_session_id = str4;
        this.isNetData = true;
    }
}
