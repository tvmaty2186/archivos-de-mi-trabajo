package com.newleaf.app.android.victor.profile.ugcPlayList.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u001f\u001a\u00020 J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003Js\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001J\u0014\u0010+\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020\rHÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u00060"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/UgcDraftBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookId", "", "pic", "title", "tagList", "", "Lcom/newleaf/app/android/victor/hall/bean/TagBean;", CampaignEx.JSON_KEY_DESC, "bookMark", "Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "readEpisode", "", "chapterCount", "bookStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;III)V", "getBookId", "()Ljava/lang/String;", "getPic", "getTitle", "getTagList", "()Ljava/util/List;", "getDesc", "getBookMark", "()Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "getReadEpisode", "()I", "getChapterCount", "getBookStatus", "isOffline", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UgcDraftBook extends BaseBean {

    @NotNull
    private final String bookId;

    @Nullable
    private final BookMarkInfo bookMark;
    private final int bookStatus;
    private final int chapterCount;

    @Nullable
    private final String desc;

    @Nullable
    private final String pic;
    private final int readEpisode;

    @Nullable
    private final List<TagBean> tagList;

    @Nullable
    private final String title;

    public /* synthetic */ UgcDraftBook(String str, String str2, String str3, List list, String str4, BookMarkInfo bookMarkInfo, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i5 & 2) != 0 ? null : str2, (i5 & 4) != 0 ? null : str3, (i5 & 8) != 0 ? null : list, (i5 & 16) != 0 ? null : str4, (i5 & 32) != 0 ? null : bookMarkInfo, (i5 & 64) != 0 ? 0 : i2, (i5 & 128) != 0 ? 0 : i3, (i5 & 256) != 0 ? 0 : i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UgcDraftBook copy$default(UgcDraftBook ugcDraftBook, String str, String str2, String str3, List list, String str4, BookMarkInfo bookMarkInfo, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = ugcDraftBook.bookId;
        }
        if ((i5 & 2) != 0) {
            str2 = ugcDraftBook.pic;
        }
        if ((i5 & 4) != 0) {
            str3 = ugcDraftBook.title;
        }
        if ((i5 & 8) != 0) {
            list = ugcDraftBook.tagList;
        }
        if ((i5 & 16) != 0) {
            str4 = ugcDraftBook.desc;
        }
        if ((i5 & 32) != 0) {
            bookMarkInfo = ugcDraftBook.bookMark;
        }
        if ((i5 & 64) != 0) {
            i2 = ugcDraftBook.readEpisode;
        }
        if ((i5 & 128) != 0) {
            i3 = ugcDraftBook.chapterCount;
        }
        if ((i5 & 256) != 0) {
            i4 = ugcDraftBook.bookStatus;
        }
        int i6 = i3;
        int i7 = i4;
        BookMarkInfo bookMarkInfo2 = bookMarkInfo;
        int i8 = i2;
        String str5 = str4;
        String str6 = str3;
        return ugcDraftBook.copy(str, str2, str6, list, str5, bookMarkInfo2, i8, i6, i7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<TagBean> component4() {
        return this.tagList;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BookMarkInfo getBookMark() {
        return this.bookMark;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getReadEpisode() {
        return this.readEpisode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getChapterCount() {
        return this.chapterCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getBookStatus() {
        return this.bookStatus;
    }

    @NotNull
    public final UgcDraftBook copy(@NotNull String bookId, @Nullable String pic, @Nullable String title, @Nullable List<TagBean> tagList, @Nullable String desc, @Nullable BookMarkInfo bookMark, int readEpisode, int chapterCount, int bookStatus) {
        bookId.getClass();
        return new UgcDraftBook(bookId, pic, title, tagList, desc, bookMark, readEpisode, chapterCount, bookStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UgcDraftBook)) {
            return false;
        }
        UgcDraftBook ugcDraftBook = (UgcDraftBook) other;
        return Intrinsics.b(this.bookId, ugcDraftBook.bookId) && Intrinsics.b(this.pic, ugcDraftBook.pic) && Intrinsics.b(this.title, ugcDraftBook.title) && Intrinsics.b(this.tagList, ugcDraftBook.tagList) && Intrinsics.b(this.desc, ugcDraftBook.desc) && Intrinsics.b(this.bookMark, ugcDraftBook.bookMark) && this.readEpisode == ugcDraftBook.readEpisode && this.chapterCount == ugcDraftBook.chapterCount && this.bookStatus == ugcDraftBook.bookStatus;
    }

    @NotNull
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final BookMarkInfo getBookMark() {
        return this.bookMark;
    }

    public final int getBookStatus() {
        return this.bookStatus;
    }

    public final int getChapterCount() {
        return this.chapterCount;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    public final int getReadEpisode() {
        return this.readEpisode;
    }

    @Nullable
    public final List<TagBean> getTagList() {
        return this.tagList;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.bookId.hashCode() * 31;
        String str = this.pic;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TagBean> list = this.tagList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BookMarkInfo bookMarkInfo = this.bookMark;
        return Integer.hashCode(this.bookStatus) + ij6.d(this.chapterCount, ij6.d(this.readEpisode, (iHashCode5 + (bookMarkInfo != null ? bookMarkInfo.hashCode() : 0)) * 31, 31), 31);
    }

    public final boolean isOffline() {
        return this.bookStatus == 2;
    }

    @NotNull
    public String toString() {
        String str = this.bookId;
        String str2 = this.pic;
        String str3 = this.title;
        List<TagBean> list = this.tagList;
        String str4 = this.desc;
        BookMarkInfo bookMarkInfo = this.bookMark;
        int i2 = this.readEpisode;
        int i3 = this.chapterCount;
        int i4 = this.bookStatus;
        StringBuilder sbO = dv9.o("UgcDraftBook(bookId=", str, ", pic=", str2, ", title=");
        js1.t(sbO, str3, ", tagList=", list, ", desc=");
        sbO.append(str4);
        sbO.append(", bookMark=");
        sbO.append(bookMarkInfo);
        sbO.append(", readEpisode=");
        dv9.r(i2, i3, ", chapterCount=", ", bookStatus=", sbO);
        return js1.k(sbO, ")", i4);
    }

    public UgcDraftBook(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable List<TagBean> list, @Nullable String str4, @Nullable BookMarkInfo bookMarkInfo, int i2, int i3, int i4) {
        str.getClass();
        this.bookId = str;
        this.pic = str2;
        this.title = str3;
        this.tagList = list;
        this.desc = str4;
        this.bookMark = bookMarkInfo;
        this.readEpisode = i2;
        this.chapterCount = i3;
        this.bookStatus = i4;
    }
}
