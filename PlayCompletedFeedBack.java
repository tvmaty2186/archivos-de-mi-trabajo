package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedBack;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isShow", "", "completedBook", "Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedBack$CompleteBook;", "<init>", "(ILcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedBack$CompleteBook;)V", "()I", "getCompletedBook", "()Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedBack$CompleteBook;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CompleteBook", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayCompletedFeedBack extends BaseBean {

    @NotNull
    private final CompleteBook completedBook;
    private final int isShow;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedBack$CompleteBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookId", "", "bookTitle", "bookPic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookId", "()Ljava/lang/String;", "getBookTitle", "getBookPic", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CompleteBook extends BaseBean {

        @SerializedName("book_id")
        @NotNull
        private final String bookId;

        @SerializedName("book_pic")
        @NotNull
        private final String bookPic;

        @SerializedName("book_title")
        @NotNull
        private final String bookTitle;

        public CompleteBook(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            qub.D(str, str2, str3);
            this.bookId = str;
            this.bookTitle = str2;
            this.bookPic = str3;
        }

        public static /* synthetic */ CompleteBook copy$default(CompleteBook completeBook, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = completeBook.bookId;
            }
            if ((i2 & 2) != 0) {
                str2 = completeBook.bookTitle;
            }
            if ((i2 & 4) != 0) {
                str3 = completeBook.bookPic;
            }
            return completeBook.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBookId() {
            return this.bookId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBookTitle() {
            return this.bookTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBookPic() {
            return this.bookPic;
        }

        @NotNull
        public final CompleteBook copy(@NotNull String bookId, @NotNull String bookTitle, @NotNull String bookPic) {
            bookId.getClass();
            bookTitle.getClass();
            bookPic.getClass();
            return new CompleteBook(bookId, bookTitle, bookPic);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompleteBook)) {
                return false;
            }
            CompleteBook completeBook = (CompleteBook) other;
            return Intrinsics.b(this.bookId, completeBook.bookId) && Intrinsics.b(this.bookTitle, completeBook.bookTitle) && Intrinsics.b(this.bookPic, completeBook.bookPic);
        }

        @NotNull
        public final String getBookId() {
            return this.bookId;
        }

        @NotNull
        public final String getBookPic() {
            return this.bookPic;
        }

        @NotNull
        public final String getBookTitle() {
            return this.bookTitle;
        }

        public int hashCode() {
            return this.bookPic.hashCode() + y02.d(this.bookId.hashCode() * 31, 31, this.bookTitle);
        }

        @NotNull
        public String toString() {
            String str = this.bookId;
            String str2 = this.bookTitle;
            return dv9.l(dv9.o("CompleteBook(bookId=", str, ", bookTitle=", str2, ", bookPic="), this.bookPic, ")");
        }
    }

    public PlayCompletedFeedBack(int i2, @NotNull CompleteBook completeBook) {
        completeBook.getClass();
        this.isShow = i2;
        this.completedBook = completeBook;
    }

    public static /* synthetic */ PlayCompletedFeedBack copy$default(PlayCompletedFeedBack playCompletedFeedBack, int i2, CompleteBook completeBook, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = playCompletedFeedBack.isShow;
        }
        if ((i3 & 2) != 0) {
            completeBook = playCompletedFeedBack.completedBook;
        }
        return playCompletedFeedBack.copy(i2, completeBook);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsShow() {
        return this.isShow;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CompleteBook getCompletedBook() {
        return this.completedBook;
    }

    @NotNull
    public final PlayCompletedFeedBack copy(int isShow, @NotNull CompleteBook completedBook) {
        completedBook.getClass();
        return new PlayCompletedFeedBack(isShow, completedBook);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayCompletedFeedBack)) {
            return false;
        }
        PlayCompletedFeedBack playCompletedFeedBack = (PlayCompletedFeedBack) other;
        return this.isShow == playCompletedFeedBack.isShow && Intrinsics.b(this.completedBook, playCompletedFeedBack.completedBook);
    }

    @NotNull
    public final CompleteBook getCompletedBook() {
        return this.completedBook;
    }

    public int hashCode() {
        return this.completedBook.hashCode() + (Integer.hashCode(this.isShow) * 31);
    }

    public final int isShow() {
        return this.isShow;
    }

    @NotNull
    public String toString() {
        return "PlayCompletedFeedBack(isShow=" + this.isShow + ", completedBook=" + this.completedBook + ")";
    }
}
