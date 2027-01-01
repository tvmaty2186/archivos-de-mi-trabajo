package com.crazymaple.reelshort.common.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0010\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\""}, d2 = {"Lcom/crazymaple/reelshort/common/bean/BookDetailEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookInfo", "Lcom/crazymaple/reelshort/common/bean/BookInfoEntity;", "chapterList", "", "Lcom/crazymaple/reelshort/common/bean/BookCatalog;", "recommend", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "authorsInfo", "Lcom/crazymaple/reelshort/common/bean/AuthorInfoEntity;", "<init>", "(Lcom/crazymaple/reelshort/common/bean/BookInfoEntity;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBookInfo", "()Lcom/crazymaple/reelshort/common/bean/BookInfoEntity;", "getChapterList", "()Ljava/util/List;", "getRecommend", "setRecommend", "(Ljava/util/List;)V", "getAuthorsInfo", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookDetailEntity extends BaseBean {

    @SerializedName("authors_info")
    @Nullable
    private final List<AuthorInfoEntity> authorsInfo;

    @SerializedName(ModuleConfig.BOOK_INFO)
    @Nullable
    private final BookInfoEntity bookInfo;

    @SerializedName("chapter_list")
    @Nullable
    private final List<BookCatalog> chapterList;

    @Nullable
    private List<HallBookBean> recommend;

    public BookDetailEntity(@Nullable BookInfoEntity bookInfoEntity, @Nullable List<BookCatalog> list, @Nullable List<HallBookBean> list2, @Nullable List<AuthorInfoEntity> list3) {
        this.bookInfo = bookInfoEntity;
        this.chapterList = list;
        this.recommend = list2;
        this.authorsInfo = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookDetailEntity copy$default(BookDetailEntity bookDetailEntity, BookInfoEntity bookInfoEntity, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bookInfoEntity = bookDetailEntity.bookInfo;
        }
        if ((i2 & 2) != 0) {
            list = bookDetailEntity.chapterList;
        }
        if ((i2 & 4) != 0) {
            list2 = bookDetailEntity.recommend;
        }
        if ((i2 & 8) != 0) {
            list3 = bookDetailEntity.authorsInfo;
        }
        return bookDetailEntity.copy(bookInfoEntity, list, list2, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BookInfoEntity getBookInfo() {
        return this.bookInfo;
    }

    @Nullable
    public final List<BookCatalog> component2() {
        return this.chapterList;
    }

    @Nullable
    public final List<HallBookBean> component3() {
        return this.recommend;
    }

    @Nullable
    public final List<AuthorInfoEntity> component4() {
        return this.authorsInfo;
    }

    @NotNull
    public final BookDetailEntity copy(@Nullable BookInfoEntity bookInfo, @Nullable List<BookCatalog> chapterList, @Nullable List<HallBookBean> recommend, @Nullable List<AuthorInfoEntity> authorsInfo) {
        return new BookDetailEntity(bookInfo, chapterList, recommend, authorsInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookDetailEntity)) {
            return false;
        }
        BookDetailEntity bookDetailEntity = (BookDetailEntity) other;
        return Intrinsics.b(this.bookInfo, bookDetailEntity.bookInfo) && Intrinsics.b(this.chapterList, bookDetailEntity.chapterList) && Intrinsics.b(this.recommend, bookDetailEntity.recommend) && Intrinsics.b(this.authorsInfo, bookDetailEntity.authorsInfo);
    }

    @Nullable
    public final List<AuthorInfoEntity> getAuthorsInfo() {
        return this.authorsInfo;
    }

    @Nullable
    public final BookInfoEntity getBookInfo() {
        return this.bookInfo;
    }

    @Nullable
    public final List<BookCatalog> getChapterList() {
        return this.chapterList;
    }

    @Nullable
    public final List<HallBookBean> getRecommend() {
        return this.recommend;
    }

    public int hashCode() {
        BookInfoEntity bookInfoEntity = this.bookInfo;
        int iHashCode = (bookInfoEntity == null ? 0 : bookInfoEntity.hashCode()) * 31;
        List<BookCatalog> list = this.chapterList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<HallBookBean> list2 = this.recommend;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AuthorInfoEntity> list3 = this.authorsInfo;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setRecommend(@Nullable List<HallBookBean> list) {
        this.recommend = list;
    }

    @NotNull
    public String toString() {
        return "BookDetailEntity(bookInfo=" + this.bookInfo + ", chapterList=" + this.chapterList + ", recommend=" + this.recommend + ", authorsInfo=" + this.authorsInfo + ")";
    }

    public /* synthetic */ BookDetailEntity(BookInfoEntity bookInfoEntity, List list, List list2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bookInfoEntity, list, list2, (i2 & 8) != 0 ? null : list3);
    }
}
