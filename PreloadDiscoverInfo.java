package com.newleaf.app.android.victor.hall.bean;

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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0019\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÆ\u0003J\u0019\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\fHÆ\u0003Jq\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\fHÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"¨\u00061"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/PreloadDiscoverInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "hallId", "", "searchKeywordList", "", "", "tabsMd5", "searchKeyWordId", "tabList", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/HallChannelDetail;", "Lkotlin/collections/ArrayList;", "bookLists", "", "<init>", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getHallId", "()I", "setHallId", "(I)V", "getSearchKeywordList", "()Ljava/util/List;", "setSearchKeywordList", "(Ljava/util/List;)V", "getTabsMd5", "()Ljava/lang/String;", "setTabsMd5", "(Ljava/lang/String;)V", "getSearchKeyWordId", "setSearchKeyWordId", "getTabList", "()Ljava/util/ArrayList;", "setTabList", "(Ljava/util/ArrayList;)V", "getBookLists", "setBookLists", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreloadDiscoverInfo extends BaseBean {

    @NotNull
    private ArrayList<Object> bookLists;
    private int hallId;

    @Nullable
    private String searchKeyWordId;

    @Nullable
    private List<String> searchKeywordList;

    @NotNull
    private ArrayList<HallChannelDetail> tabList;

    @Nullable
    private String tabsMd5;

    public /* synthetic */ PreloadDiscoverInfo(int i2, List list, String str, String str2, ArrayList arrayList, ArrayList arrayList2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : list, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, arrayList, arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreloadDiscoverInfo copy$default(PreloadDiscoverInfo preloadDiscoverInfo, int i2, List list, String str, String str2, ArrayList arrayList, ArrayList arrayList2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = preloadDiscoverInfo.hallId;
        }
        if ((i3 & 2) != 0) {
            list = preloadDiscoverInfo.searchKeywordList;
        }
        if ((i3 & 4) != 0) {
            str = preloadDiscoverInfo.tabsMd5;
        }
        if ((i3 & 8) != 0) {
            str2 = preloadDiscoverInfo.searchKeyWordId;
        }
        if ((i3 & 16) != 0) {
            arrayList = preloadDiscoverInfo.tabList;
        }
        if ((i3 & 32) != 0) {
            arrayList2 = preloadDiscoverInfo.bookLists;
        }
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = arrayList2;
        return preloadDiscoverInfo.copy(i2, list, str, str2, arrayList3, arrayList4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHallId() {
        return this.hallId;
    }

    @Nullable
    public final List<String> component2() {
        return this.searchKeywordList;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTabsMd5() {
        return this.tabsMd5;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchKeyWordId() {
        return this.searchKeyWordId;
    }

    @NotNull
    public final ArrayList<HallChannelDetail> component5() {
        return this.tabList;
    }

    @NotNull
    public final ArrayList<Object> component6() {
        return this.bookLists;
    }

    @NotNull
    public final PreloadDiscoverInfo copy(int hallId, @Nullable List<String> searchKeywordList, @Nullable String tabsMd5, @Nullable String searchKeyWordId, @NotNull ArrayList<HallChannelDetail> tabList, @NotNull ArrayList<Object> bookLists) {
        tabList.getClass();
        bookLists.getClass();
        return new PreloadDiscoverInfo(hallId, searchKeywordList, tabsMd5, searchKeyWordId, tabList, bookLists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreloadDiscoverInfo)) {
            return false;
        }
        PreloadDiscoverInfo preloadDiscoverInfo = (PreloadDiscoverInfo) other;
        return this.hallId == preloadDiscoverInfo.hallId && Intrinsics.b(this.searchKeywordList, preloadDiscoverInfo.searchKeywordList) && Intrinsics.b(this.tabsMd5, preloadDiscoverInfo.tabsMd5) && Intrinsics.b(this.searchKeyWordId, preloadDiscoverInfo.searchKeyWordId) && Intrinsics.b(this.tabList, preloadDiscoverInfo.tabList) && Intrinsics.b(this.bookLists, preloadDiscoverInfo.bookLists);
    }

    @NotNull
    public final ArrayList<Object> getBookLists() {
        return this.bookLists;
    }

    public final int getHallId() {
        return this.hallId;
    }

    @Nullable
    public final String getSearchKeyWordId() {
        return this.searchKeyWordId;
    }

    @Nullable
    public final List<String> getSearchKeywordList() {
        return this.searchKeywordList;
    }

    @NotNull
    public final ArrayList<HallChannelDetail> getTabList() {
        return this.tabList;
    }

    @Nullable
    public final String getTabsMd5() {
        return this.tabsMd5;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.hallId) * 31;
        List<String> list = this.searchKeywordList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.tabsMd5;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.searchKeyWordId;
        int iHashCode4 = str2 != null ? str2.hashCode() : 0;
        return this.bookLists.hashCode() + ((this.tabList.hashCode() + ((iHashCode3 + iHashCode4) * 31)) * 31);
    }

    public final void setBookLists(@NotNull ArrayList<Object> arrayList) {
        arrayList.getClass();
        this.bookLists = arrayList;
    }

    public final void setHallId(int i2) {
        this.hallId = i2;
    }

    public final void setSearchKeyWordId(@Nullable String str) {
        this.searchKeyWordId = str;
    }

    public final void setSearchKeywordList(@Nullable List<String> list) {
        this.searchKeywordList = list;
    }

    public final void setTabList(@NotNull ArrayList<HallChannelDetail> arrayList) {
        arrayList.getClass();
        this.tabList = arrayList;
    }

    public final void setTabsMd5(@Nullable String str) {
        this.tabsMd5 = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.hallId;
        List<String> list = this.searchKeywordList;
        String str = this.tabsMd5;
        String str2 = this.searchKeyWordId;
        ArrayList<HallChannelDetail> arrayList = this.tabList;
        ArrayList<Object> arrayList2 = this.bookLists;
        StringBuilder sb = new StringBuilder("PreloadDiscoverInfo(hallId=");
        sb.append(i2);
        sb.append(", searchKeywordList=");
        sb.append(list);
        sb.append(", tabsMd5=");
        dv9.x(sb, str, ", searchKeyWordId=", str2, ", tabList=");
        sb.append(arrayList);
        sb.append(", bookLists=");
        sb.append(arrayList2);
        sb.append(")");
        return sb.toString();
    }

    public PreloadDiscoverInfo(int i2, @Nullable List<String> list, @Nullable String str, @Nullable String str2, @NotNull ArrayList<HallChannelDetail> arrayList, @NotNull ArrayList<Object> arrayList2) {
        arrayList.getClass();
        arrayList2.getClass();
        this.hallId = i2;
        this.searchKeywordList = list;
        this.tabsMd5 = str;
        this.searchKeyWordId = str2;
        this.tabList = arrayList;
        this.bookLists = arrayList2;
    }
}
