package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.BannerDetail;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\u008f\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\rHÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u00020\rHÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001e¨\u00065"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "name", CampaignEx.JSON_KEY_DESC, "season_name", "activity", "Lcom/newleaf/app/android/victor/bean/BannerDetail;", "list", "", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesItem;", "count", "", "sort_name", "series_title", "season_short_name", "season_no", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/BannerDetail;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getName", "getDesc", "getSeason_name", "getActivity", "()Lcom/newleaf/app/android/victor/bean/BannerDetail;", "getList", "()Ljava/util/List;", "getCount", "()I", "getSort_name", "getSeries_title", "getSeason_short_name", "getSeason_no", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookDetailSeries extends BaseBean {

    @Nullable
    private final BannerDetail activity;
    private final int count;

    @Nullable
    private final String desc;

    @Nullable
    private final String id;

    @Nullable
    private final List<BookDetailSeriesItem> list;

    @Nullable
    private final String name;

    @Nullable
    private final String season_name;
    private final int season_no;

    @Nullable
    private final String season_short_name;

    @Nullable
    private final String series_title;

    @SerializedName("book_name")
    @Nullable
    private final String sort_name;

    public /* synthetic */ BookDetailSeries(String str, String str2, String str3, String str4, BannerDetail bannerDetail, List list, int i2, String str5, String str6, String str7, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : str3, (i4 & 8) != 0 ? null : str4, (i4 & 16) != 0 ? null : bannerDetail, (i4 & 32) != 0 ? null : list, i2, (i4 & 128) != 0 ? null : str5, (i4 & 256) != 0 ? null : str6, (i4 & 512) != 0 ? null : str7, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookDetailSeries copy$default(BookDetailSeries bookDetailSeries, String str, String str2, String str3, String str4, BannerDetail bannerDetail, List list, int i2, String str5, String str6, String str7, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = bookDetailSeries.id;
        }
        if ((i4 & 2) != 0) {
            str2 = bookDetailSeries.name;
        }
        if ((i4 & 4) != 0) {
            str3 = bookDetailSeries.desc;
        }
        if ((i4 & 8) != 0) {
            str4 = bookDetailSeries.season_name;
        }
        if ((i4 & 16) != 0) {
            bannerDetail = bookDetailSeries.activity;
        }
        if ((i4 & 32) != 0) {
            list = bookDetailSeries.list;
        }
        if ((i4 & 64) != 0) {
            i2 = bookDetailSeries.count;
        }
        if ((i4 & 128) != 0) {
            str5 = bookDetailSeries.sort_name;
        }
        if ((i4 & 256) != 0) {
            str6 = bookDetailSeries.series_title;
        }
        if ((i4 & 512) != 0) {
            str7 = bookDetailSeries.season_short_name;
        }
        if ((i4 & 1024) != 0) {
            i3 = bookDetailSeries.season_no;
        }
        String str8 = str7;
        int i5 = i3;
        String str9 = str5;
        String str10 = str6;
        List list2 = list;
        int i6 = i2;
        BannerDetail bannerDetail2 = bannerDetail;
        String str11 = str3;
        return bookDetailSeries.copy(str, str2, str11, str4, bannerDetail2, list2, i6, str9, str10, str8, i5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSeason_short_name() {
        return this.season_short_name;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSeason_no() {
        return this.season_no;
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
    public final String getSeason_name() {
        return this.season_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BannerDetail getActivity() {
        return this.activity;
    }

    @Nullable
    public final List<BookDetailSeriesItem> component6() {
        return this.list;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSort_name() {
        return this.sort_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSeries_title() {
        return this.series_title;
    }

    @NotNull
    public final BookDetailSeries copy(@Nullable String id, @Nullable String name, @Nullable String desc, @Nullable String season_name, @Nullable BannerDetail activity, @Nullable List<BookDetailSeriesItem> list, int count, @Nullable String sort_name, @Nullable String series_title, @Nullable String season_short_name, int season_no) {
        return new BookDetailSeries(id, name, desc, season_name, activity, list, count, sort_name, series_title, season_short_name, season_no);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookDetailSeries)) {
            return false;
        }
        BookDetailSeries bookDetailSeries = (BookDetailSeries) other;
        return Intrinsics.b(this.id, bookDetailSeries.id) && Intrinsics.b(this.name, bookDetailSeries.name) && Intrinsics.b(this.desc, bookDetailSeries.desc) && Intrinsics.b(this.season_name, bookDetailSeries.season_name) && Intrinsics.b(this.activity, bookDetailSeries.activity) && Intrinsics.b(this.list, bookDetailSeries.list) && this.count == bookDetailSeries.count && Intrinsics.b(this.sort_name, bookDetailSeries.sort_name) && Intrinsics.b(this.series_title, bookDetailSeries.series_title) && Intrinsics.b(this.season_short_name, bookDetailSeries.season_short_name) && this.season_no == bookDetailSeries.season_no;
    }

    @Nullable
    public final BannerDetail getActivity() {
        return this.activity;
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<BookDetailSeriesItem> getList() {
        return this.list;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSeason_name() {
        return this.season_name;
    }

    public final int getSeason_no() {
        return this.season_no;
    }

    @Nullable
    public final String getSeason_short_name() {
        return this.season_short_name;
    }

    @Nullable
    public final String getSeries_title() {
        return this.series_title;
    }

    @Nullable
    public final String getSort_name() {
        return this.sort_name;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.season_name;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        BannerDetail bannerDetail = this.activity;
        int iHashCode5 = (iHashCode4 + (bannerDetail == null ? 0 : bannerDetail.hashCode())) * 31;
        List<BookDetailSeriesItem> list = this.list;
        int iD = ij6.d(this.count, (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31, 31);
        String str5 = this.sort_name;
        int iHashCode6 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.series_title;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.season_short_name;
        return Integer.hashCode(this.season_no) + ((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.desc;
        String str4 = this.season_name;
        BannerDetail bannerDetail = this.activity;
        List<BookDetailSeriesItem> list = this.list;
        int i2 = this.count;
        String str5 = this.sort_name;
        String str6 = this.series_title;
        String str7 = this.season_short_name;
        int i3 = this.season_no;
        StringBuilder sbO = dv9.o("BookDetailSeries(id=", str, ", name=", str2, ", desc=");
        dv9.x(sbO, str3, ", season_name=", str4, ", activity=");
        sbO.append(bannerDetail);
        sbO.append(", list=");
        sbO.append(list);
        sbO.append(", count=");
        y02.p(i2, ", sort_name=", str5, ", series_title=", sbO);
        dv9.x(sbO, str6, ", season_short_name=", str7, ", season_no=");
        return js1.k(sbO, ")", i3);
    }

    public BookDetailSeries(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable BannerDetail bannerDetail, @Nullable List<BookDetailSeriesItem> list, int i2, @Nullable String str5, @Nullable String str6, @Nullable String str7, int i3) {
        this.id = str;
        this.name = str2;
        this.desc = str3;
        this.season_name = str4;
        this.activity = bannerDetail;
        this.list = list;
        this.count = i2;
        this.sort_name = str5;
        this.series_title = str6;
        this.season_short_name = str7;
        this.season_no = i3;
    }
}
