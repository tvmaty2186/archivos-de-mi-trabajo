package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.CanStatisticsWatchTask;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogList;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import defpackage.kn4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BY\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015Jj\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010.R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0018\"\u0004\b1\u00102R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u00106R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b7\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b9\u0010\u001cR\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u00103\u001a\u0004\b:\u0010\u0015¨\u0006;"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/InteractBookDetailV2Bean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lkn4;", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;", "retBook", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogList;", "chapterList", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "recommend", "Lcom/newleaf/app/android/victor/bean/CanStatisticsWatchTask;", "watchVideoCheckList", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;", "series", "Lcom/newleaf/app/android/victor/player/bean/BookDetailRelatedBooks;", "book_related", "<init>", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogList;Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;Ljava/util/List;)V", "getBookDetail", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;", "getRecommendBooks", "()Ljava/util/List;", "component1", "component2", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogList;", "component3", "component4", "component5", "()Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;", "component6", "copy", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogList;Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;Ljava/util/List;)Lcom/newleaf/app/android/victor/player/bean/InteractBookDetailV2Bean;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;", "getRetBook", "setRetBook", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;)V", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogList;", "getChapterList", "setChapterList", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogList;)V", "Ljava/util/List;", "getRecommend", "setRecommend", "(Ljava/util/List;)V", "getWatchVideoCheckList", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;", "getSeries", "getBook_related", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InteractBookDetailV2Bean extends BaseBean implements kn4 {

    @Nullable
    private final List<BookDetailRelatedBooks> book_related;

    @Nullable
    private InteractCatalogList chapterList;

    @Nullable
    private List<HallBookBean> recommend;

    @Nullable
    private InteractPlayletEntity retBook;

    @Nullable
    private final BookDetailSeries series;

    @SerializedName("watch_video_check_list")
    @Nullable
    private final List<CanStatisticsWatchTask> watchVideoCheckList;

    public InteractBookDetailV2Bean(@Nullable InteractPlayletEntity interactPlayletEntity, @Nullable InteractCatalogList interactCatalogList, @Nullable List<HallBookBean> list, @Nullable List<CanStatisticsWatchTask> list2, @Nullable BookDetailSeries bookDetailSeries, @Nullable List<BookDetailRelatedBooks> list3) {
        this.retBook = interactPlayletEntity;
        this.chapterList = interactCatalogList;
        this.recommend = list;
        this.watchVideoCheckList = list2;
        this.series = bookDetailSeries;
        this.book_related = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InteractBookDetailV2Bean copy$default(InteractBookDetailV2Bean interactBookDetailV2Bean, InteractPlayletEntity interactPlayletEntity, InteractCatalogList interactCatalogList, List list, List list2, BookDetailSeries bookDetailSeries, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            interactPlayletEntity = interactBookDetailV2Bean.retBook;
        }
        if ((i2 & 2) != 0) {
            interactCatalogList = interactBookDetailV2Bean.chapterList;
        }
        if ((i2 & 4) != 0) {
            list = interactBookDetailV2Bean.recommend;
        }
        if ((i2 & 8) != 0) {
            list2 = interactBookDetailV2Bean.watchVideoCheckList;
        }
        if ((i2 & 16) != 0) {
            bookDetailSeries = interactBookDetailV2Bean.series;
        }
        if ((i2 & 32) != 0) {
            list3 = interactBookDetailV2Bean.book_related;
        }
        BookDetailSeries bookDetailSeries2 = bookDetailSeries;
        List list4 = list3;
        return interactBookDetailV2Bean.copy(interactPlayletEntity, interactCatalogList, list, list2, bookDetailSeries2, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InteractPlayletEntity getRetBook() {
        return this.retBook;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InteractCatalogList getChapterList() {
        return this.chapterList;
    }

    @Nullable
    public final List<HallBookBean> component3() {
        return this.recommend;
    }

    @Nullable
    public final List<CanStatisticsWatchTask> component4() {
        return this.watchVideoCheckList;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BookDetailSeries getSeries() {
        return this.series;
    }

    @Nullable
    public final List<BookDetailRelatedBooks> component6() {
        return this.book_related;
    }

    @NotNull
    public final InteractBookDetailV2Bean copy(@Nullable InteractPlayletEntity retBook, @Nullable InteractCatalogList chapterList, @Nullable List<HallBookBean> recommend, @Nullable List<CanStatisticsWatchTask> watchVideoCheckList, @Nullable BookDetailSeries series, @Nullable List<BookDetailRelatedBooks> book_related) {
        return new InteractBookDetailV2Bean(retBook, chapterList, recommend, watchVideoCheckList, series, book_related);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractBookDetailV2Bean)) {
            return false;
        }
        InteractBookDetailV2Bean interactBookDetailV2Bean = (InteractBookDetailV2Bean) other;
        return Intrinsics.b(this.retBook, interactBookDetailV2Bean.retBook) && Intrinsics.b(this.chapterList, interactBookDetailV2Bean.chapterList) && Intrinsics.b(this.recommend, interactBookDetailV2Bean.recommend) && Intrinsics.b(this.watchVideoCheckList, interactBookDetailV2Bean.watchVideoCheckList) && Intrinsics.b(this.series, interactBookDetailV2Bean.series) && Intrinsics.b(this.book_related, interactBookDetailV2Bean.book_related);
    }

    @Nullable
    public final List<BookDetailRelatedBooks> getBook_related() {
        return this.book_related;
    }

    @Nullable
    public final InteractCatalogList getChapterList() {
        return this.chapterList;
    }

    @Nullable
    public final List<HallBookBean> getRecommend() {
        return this.recommend;
    }

    @Override // defpackage.kn4
    @Nullable
    public List<HallBookBean> getRecommendBooks() {
        return this.recommend;
    }

    @Nullable
    public final InteractPlayletEntity getRetBook() {
        return this.retBook;
    }

    @Nullable
    public final BookDetailSeries getSeries() {
        return this.series;
    }

    @Nullable
    public final List<CanStatisticsWatchTask> getWatchVideoCheckList() {
        return this.watchVideoCheckList;
    }

    public int hashCode() {
        InteractPlayletEntity interactPlayletEntity = this.retBook;
        int iHashCode = (interactPlayletEntity == null ? 0 : interactPlayletEntity.hashCode()) * 31;
        InteractCatalogList interactCatalogList = this.chapterList;
        int iHashCode2 = (iHashCode + (interactCatalogList == null ? 0 : interactCatalogList.hashCode())) * 31;
        List<HallBookBean> list = this.recommend;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<CanStatisticsWatchTask> list2 = this.watchVideoCheckList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        BookDetailSeries bookDetailSeries = this.series;
        int iHashCode5 = (iHashCode4 + (bookDetailSeries == null ? 0 : bookDetailSeries.hashCode())) * 31;
        List<BookDetailRelatedBooks> list3 = this.book_related;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setChapterList(@Nullable InteractCatalogList interactCatalogList) {
        this.chapterList = interactCatalogList;
    }

    public final void setRecommend(@Nullable List<HallBookBean> list) {
        this.recommend = list;
    }

    public final void setRetBook(@Nullable InteractPlayletEntity interactPlayletEntity) {
        this.retBook = interactPlayletEntity;
    }

    @NotNull
    public String toString() {
        return "InteractBookDetailV2Bean(retBook=" + this.retBook + ", chapterList=" + this.chapterList + ", recommend=" + this.recommend + ", watchVideoCheckList=" + this.watchVideoCheckList + ", series=" + this.series + ", book_related=" + this.book_related + ")";
    }

    @Override // defpackage.kn4
    @Nullable
    public InteractPlayletEntity getBookDetail() {
        return this.retBook;
    }

    public /* synthetic */ InteractBookDetailV2Bean(InteractPlayletEntity interactPlayletEntity, InteractCatalogList interactCatalogList, List list, List list2, BookDetailSeries bookDetailSeries, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(interactPlayletEntity, interactCatalogList, list, list2, (i2 & 16) != 0 ? null : bookDetailSeries, (i2 & 32) != 0 ? null : list3);
    }
}
