package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ja\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\fHÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/RankingPageResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "back_img", "", "title", "copywriting", "time_filter", "", "Lcom/newleaf/app/android/victor/hall/bean/RankingPageFilterTag;", "lists", "Lcom/newleaf/app/android/victor/hall/bean/ItemPageList;", "currentPage", "", "show_session_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/hall/bean/ItemPageList;ILjava/lang/String;)V", "getBack_img", "()Ljava/lang/String;", "getTitle", "getCopywriting", "getTime_filter", "()Ljava/util/List;", "getLists", "()Lcom/newleaf/app/android/victor/hall/bean/ItemPageList;", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "getShow_session_id", "setShow_session_id", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RankingPageResponse extends BaseBean {

    @Nullable
    private final String back_img;

    @Nullable
    private final String copywriting;

    @SerializedName("current_page")
    private int currentPage;

    @Nullable
    private final ItemPageList lists;

    @Nullable
    private String show_session_id;

    @Nullable
    private final List<RankingPageFilterTag> time_filter;

    @Nullable
    private final String title;

    public /* synthetic */ RankingPageResponse(String str, String str2, String str3, List list, ItemPageList itemPageList, int i2, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, (i3 & 16) != 0 ? null : itemPageList, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? "" : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RankingPageResponse copy$default(RankingPageResponse rankingPageResponse, String str, String str2, String str3, List list, ItemPageList itemPageList, int i2, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = rankingPageResponse.back_img;
        }
        if ((i3 & 2) != 0) {
            str2 = rankingPageResponse.title;
        }
        if ((i3 & 4) != 0) {
            str3 = rankingPageResponse.copywriting;
        }
        if ((i3 & 8) != 0) {
            list = rankingPageResponse.time_filter;
        }
        if ((i3 & 16) != 0) {
            itemPageList = rankingPageResponse.lists;
        }
        if ((i3 & 32) != 0) {
            i2 = rankingPageResponse.currentPage;
        }
        if ((i3 & 64) != 0) {
            str4 = rankingPageResponse.show_session_id;
        }
        int i4 = i2;
        String str5 = str4;
        ItemPageList itemPageList2 = itemPageList;
        String str6 = str3;
        return rankingPageResponse.copy(str, str2, str6, list, itemPageList2, i4, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBack_img() {
        return this.back_img;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCopywriting() {
        return this.copywriting;
    }

    @Nullable
    public final List<RankingPageFilterTag> component4() {
        return this.time_filter;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ItemPageList getLists() {
        return this.lists;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCurrentPage() {
        return this.currentPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    @NotNull
    public final RankingPageResponse copy(@Nullable String back_img, @Nullable String title, @Nullable String copywriting, @Nullable List<RankingPageFilterTag> time_filter, @Nullable ItemPageList lists, int currentPage, @Nullable String show_session_id) {
        return new RankingPageResponse(back_img, title, copywriting, time_filter, lists, currentPage, show_session_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankingPageResponse)) {
            return false;
        }
        RankingPageResponse rankingPageResponse = (RankingPageResponse) other;
        return Intrinsics.b(this.back_img, rankingPageResponse.back_img) && Intrinsics.b(this.title, rankingPageResponse.title) && Intrinsics.b(this.copywriting, rankingPageResponse.copywriting) && Intrinsics.b(this.time_filter, rankingPageResponse.time_filter) && Intrinsics.b(this.lists, rankingPageResponse.lists) && this.currentPage == rankingPageResponse.currentPage && Intrinsics.b(this.show_session_id, rankingPageResponse.show_session_id);
    }

    @Nullable
    public final String getBack_img() {
        return this.back_img;
    }

    @Nullable
    public final String getCopywriting() {
        return this.copywriting;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    @Nullable
    public final ItemPageList getLists() {
        return this.lists;
    }

    @Nullable
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    @Nullable
    public final List<RankingPageFilterTag> getTime_filter() {
        return this.time_filter;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.back_img;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.copywriting;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<RankingPageFilterTag> list = this.time_filter;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        ItemPageList itemPageList = this.lists;
        int iD = ij6.d(this.currentPage, (iHashCode4 + (itemPageList == null ? 0 : itemPageList.hashCode())) * 31, 31);
        String str4 = this.show_session_id;
        return iD + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setCurrentPage(int i2) {
        this.currentPage = i2;
    }

    public final void setShow_session_id(@Nullable String str) {
        this.show_session_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.back_img;
        String str2 = this.title;
        String str3 = this.copywriting;
        List<RankingPageFilterTag> list = this.time_filter;
        ItemPageList itemPageList = this.lists;
        int i2 = this.currentPage;
        String str4 = this.show_session_id;
        StringBuilder sbO = dv9.o("RankingPageResponse(back_img=", str, ", title=", str2, ", copywriting=");
        js1.t(sbO, str3, ", time_filter=", list, ", lists=");
        sbO.append(itemPageList);
        sbO.append(", currentPage=");
        sbO.append(i2);
        sbO.append(", show_session_id=");
        return dv9.l(sbO, str4, ")");
    }

    public RankingPageResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<RankingPageFilterTag> list, @Nullable ItemPageList itemPageList, int i2, @Nullable String str4) {
        this.back_img = str;
        this.title = str2;
        this.copywriting = str3;
        this.time_filter = list;
        this.lists = itemPageList;
        this.currentPage = i2;
        this.show_session_id = str4;
    }
}
