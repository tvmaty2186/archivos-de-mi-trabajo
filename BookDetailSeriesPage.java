package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import defpackage.dv9;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u008b\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u00020\rHÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesPage;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "name", CampaignEx.JSON_KEY_DESC, "series_title", "list", "", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesItem;", "activity", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesActivity;", "page", "", "limit", "total", "is_finished", "voting_for_next_season", "Lcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesActivity;IIIILcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;)V", "getId", "()Ljava/lang/String;", "getName", "getDesc", "getSeries_title", "getList", "()Ljava/util/List;", "getActivity", "()Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesActivity;", "getPage", "()I", "getLimit", "getTotal", "getVoting_for_next_season", "()Lcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookDetailSeriesPage extends BaseBean {

    @Nullable
    private final BookDetailSeriesActivity activity;

    @Nullable
    private final String desc;

    @Nullable
    private final String id;
    private final int is_finished;
    private final int limit;

    @Nullable
    private final List<BookDetailSeriesItem> list;

    @Nullable
    private final String name;
    private final int page;

    @Nullable
    private final String series_title;
    private final int total;

    @Nullable
    private final VoteNextSeasonBean voting_for_next_season;

    public /* synthetic */ BookDetailSeriesPage(String str, String str2, String str3, String str4, List list, BookDetailSeriesActivity bookDetailSeriesActivity, int i2, int i3, int i4, int i5, VoteNextSeasonBean voteNextSeasonBean, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : str, (i6 & 2) != 0 ? null : str2, (i6 & 4) != 0 ? null : str3, (i6 & 8) != 0 ? null : str4, (i6 & 16) != 0 ? null : list, (i6 & 32) != 0 ? null : bookDetailSeriesActivity, (i6 & 64) != 0 ? 1 : i2, (i6 & 128) != 0 ? 0 : i3, (i6 & 256) != 0 ? 0 : i4, (i6 & 512) != 0 ? 0 : i5, voteNextSeasonBean);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookDetailSeriesPage copy$default(BookDetailSeriesPage bookDetailSeriesPage, String str, String str2, String str3, String str4, List list, BookDetailSeriesActivity bookDetailSeriesActivity, int i2, int i3, int i4, int i5, VoteNextSeasonBean voteNextSeasonBean, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = bookDetailSeriesPage.id;
        }
        if ((i6 & 2) != 0) {
            str2 = bookDetailSeriesPage.name;
        }
        if ((i6 & 4) != 0) {
            str3 = bookDetailSeriesPage.desc;
        }
        if ((i6 & 8) != 0) {
            str4 = bookDetailSeriesPage.series_title;
        }
        if ((i6 & 16) != 0) {
            list = bookDetailSeriesPage.list;
        }
        if ((i6 & 32) != 0) {
            bookDetailSeriesActivity = bookDetailSeriesPage.activity;
        }
        if ((i6 & 64) != 0) {
            i2 = bookDetailSeriesPage.page;
        }
        if ((i6 & 128) != 0) {
            i3 = bookDetailSeriesPage.limit;
        }
        if ((i6 & 256) != 0) {
            i4 = bookDetailSeriesPage.total;
        }
        if ((i6 & 512) != 0) {
            i5 = bookDetailSeriesPage.is_finished;
        }
        if ((i6 & 1024) != 0) {
            voteNextSeasonBean = bookDetailSeriesPage.voting_for_next_season;
        }
        int i7 = i5;
        VoteNextSeasonBean voteNextSeasonBean2 = voteNextSeasonBean;
        int i8 = i3;
        int i9 = i4;
        BookDetailSeriesActivity bookDetailSeriesActivity2 = bookDetailSeriesActivity;
        int i10 = i2;
        List list2 = list;
        String str5 = str3;
        return bookDetailSeriesPage.copy(str, str2, str5, str4, list2, bookDetailSeriesActivity2, i10, i8, i9, i7, voteNextSeasonBean2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getIs_finished() {
        return this.is_finished;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final VoteNextSeasonBean getVoting_for_next_season() {
        return this.voting_for_next_season;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSeries_title() {
        return this.series_title;
    }

    @Nullable
    public final List<BookDetailSeriesItem> component5() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BookDetailSeriesActivity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final BookDetailSeriesPage copy(@Nullable String id, @Nullable String name, @Nullable String desc, @Nullable String series_title, @Nullable List<BookDetailSeriesItem> list, @Nullable BookDetailSeriesActivity activity, int page, int limit, int total, int is_finished, @Nullable VoteNextSeasonBean voting_for_next_season) {
        return new BookDetailSeriesPage(id, name, desc, series_title, list, activity, page, limit, total, is_finished, voting_for_next_season);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookDetailSeriesPage)) {
            return false;
        }
        BookDetailSeriesPage bookDetailSeriesPage = (BookDetailSeriesPage) other;
        return Intrinsics.b(this.id, bookDetailSeriesPage.id) && Intrinsics.b(this.name, bookDetailSeriesPage.name) && Intrinsics.b(this.desc, bookDetailSeriesPage.desc) && Intrinsics.b(this.series_title, bookDetailSeriesPage.series_title) && Intrinsics.b(this.list, bookDetailSeriesPage.list) && Intrinsics.b(this.activity, bookDetailSeriesPage.activity) && this.page == bookDetailSeriesPage.page && this.limit == bookDetailSeriesPage.limit && this.total == bookDetailSeriesPage.total && this.is_finished == bookDetailSeriesPage.is_finished && Intrinsics.b(this.voting_for_next_season, bookDetailSeriesPage.voting_for_next_season);
    }

    @Nullable
    public final BookDetailSeriesActivity getActivity() {
        return this.activity;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final int getLimit() {
        return this.limit;
    }

    @Nullable
    public final List<BookDetailSeriesItem> getList() {
        return this.list;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getPage() {
        return this.page;
    }

    @Nullable
    public final String getSeries_title() {
        return this.series_title;
    }

    public final int getTotal() {
        return this.total;
    }

    @Nullable
    public final VoteNextSeasonBean getVoting_for_next_season() {
        return this.voting_for_next_season;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.series_title;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<BookDetailSeriesItem> list = this.list;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        BookDetailSeriesActivity bookDetailSeriesActivity = this.activity;
        int iD = ij6.d(this.is_finished, ij6.d(this.total, ij6.d(this.limit, ij6.d(this.page, (iHashCode5 + (bookDetailSeriesActivity == null ? 0 : bookDetailSeriesActivity.hashCode())) * 31, 31), 31), 31), 31);
        VoteNextSeasonBean voteNextSeasonBean = this.voting_for_next_season;
        return iD + (voteNextSeasonBean != null ? voteNextSeasonBean.hashCode() : 0);
    }

    public final int is_finished() {
        return this.is_finished;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.desc;
        String str4 = this.series_title;
        List<BookDetailSeriesItem> list = this.list;
        BookDetailSeriesActivity bookDetailSeriesActivity = this.activity;
        int i2 = this.page;
        int i3 = this.limit;
        int i4 = this.total;
        int i5 = this.is_finished;
        VoteNextSeasonBean voteNextSeasonBean = this.voting_for_next_season;
        StringBuilder sbO = dv9.o("BookDetailSeriesPage(id=", str, ", name=", str2, ", desc=");
        dv9.x(sbO, str3, ", series_title=", str4, ", list=");
        sbO.append(list);
        sbO.append(", activity=");
        sbO.append(bookDetailSeriesActivity);
        sbO.append(", page=");
        dv9.r(i2, i3, ", limit=", ", total=", sbO);
        dv9.r(i4, i5, ", is_finished=", ", voting_for_next_season=", sbO);
        sbO.append(voteNextSeasonBean);
        sbO.append(")");
        return sbO.toString();
    }

    public BookDetailSeriesPage(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<BookDetailSeriesItem> list, @Nullable BookDetailSeriesActivity bookDetailSeriesActivity, int i2, int i3, int i4, int i5, @Nullable VoteNextSeasonBean voteNextSeasonBean) {
        this.id = str;
        this.name = str2;
        this.desc = str3;
        this.series_title = str4;
        this.list = list;
        this.activity = bookDetailSeriesActivity;
        this.page = i2;
        this.limit = i3;
        this.total = i4;
        this.is_finished = i5;
        this.voting_for_next_season = voteNextSeasonBean;
    }
}
