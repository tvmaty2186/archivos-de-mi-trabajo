package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00060"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/ContinueWatchBookInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookId", "", "bookType", "", "bookTitle", "bookPic", "chapterId", "readProgress", "chapterCount", "currentPlaySecond", "totalSecond", "displayType", "hashKey", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;)V", "getBookId", "()Ljava/lang/String;", "getBookType", "()I", "getBookTitle", "getBookPic", "getChapterId", "getReadProgress", "getChapterCount", "getCurrentPlaySecond", "getTotalSecond", "getDisplayType", "getHashKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContinueWatchBookInfo extends BaseBean {

    @SerializedName("book_id")
    @Nullable
    private final String bookId;

    @SerializedName("book_pic")
    @Nullable
    private final String bookPic;

    @SerializedName("book_title")
    @Nullable
    private final String bookTitle;

    @SerializedName("book_type")
    private final int bookType;

    @SerializedName("chapter_count")
    private final int chapterCount;

    @SerializedName("chapter_id")
    @Nullable
    private final String chapterId;

    @SerializedName("current_play_second")
    private final int currentPlaySecond;

    @SerializedName("display_type")
    private final int displayType;

    @SerializedName("hash_key")
    @Nullable
    private final String hashKey;

    @SerializedName("read_progress")
    private final int readProgress;

    @SerializedName("total_second")
    private final int totalSecond;

    public /* synthetic */ ContinueWatchBookInfo(String str, int i2, String str2, String str3, String str4, int i3, int i4, int i5, int i6, int i7, String str5, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "" : str, i2, (i8 & 4) != 0 ? "" : str2, (i8 & 8) != 0 ? "" : str3, (i8 & 16) != 0 ? "" : str4, i3, i4, i5, i6, i7, (i8 & 1024) != 0 ? "" : str5);
    }

    public static /* synthetic */ ContinueWatchBookInfo copy$default(ContinueWatchBookInfo continueWatchBookInfo, String str, int i2, String str2, String str3, String str4, int i3, int i4, int i5, int i6, int i7, String str5, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = continueWatchBookInfo.bookId;
        }
        if ((i8 & 2) != 0) {
            i2 = continueWatchBookInfo.bookType;
        }
        if ((i8 & 4) != 0) {
            str2 = continueWatchBookInfo.bookTitle;
        }
        if ((i8 & 8) != 0) {
            str3 = continueWatchBookInfo.bookPic;
        }
        if ((i8 & 16) != 0) {
            str4 = continueWatchBookInfo.chapterId;
        }
        if ((i8 & 32) != 0) {
            i3 = continueWatchBookInfo.readProgress;
        }
        if ((i8 & 64) != 0) {
            i4 = continueWatchBookInfo.chapterCount;
        }
        if ((i8 & 128) != 0) {
            i5 = continueWatchBookInfo.currentPlaySecond;
        }
        if ((i8 & 256) != 0) {
            i6 = continueWatchBookInfo.totalSecond;
        }
        if ((i8 & 512) != 0) {
            i7 = continueWatchBookInfo.displayType;
        }
        if ((i8 & 1024) != 0) {
            str5 = continueWatchBookInfo.hashKey;
        }
        int i9 = i7;
        String str6 = str5;
        int i10 = i5;
        int i11 = i6;
        int i12 = i3;
        int i13 = i4;
        String str7 = str4;
        String str8 = str2;
        return continueWatchBookInfo.copy(str, i2, str8, str3, str7, i12, i13, i10, i11, i9, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getDisplayType() {
        return this.displayType;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getHashKey() {
        return this.hashKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBookType() {
        return this.bookType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBookTitle() {
        return this.bookTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBookPic() {
        return this.bookPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getReadProgress() {
        return this.readProgress;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getChapterCount() {
        return this.chapterCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCurrentPlaySecond() {
        return this.currentPlaySecond;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTotalSecond() {
        return this.totalSecond;
    }

    @NotNull
    public final ContinueWatchBookInfo copy(@Nullable String bookId, int bookType, @Nullable String bookTitle, @Nullable String bookPic, @Nullable String chapterId, int readProgress, int chapterCount, int currentPlaySecond, int totalSecond, int displayType, @Nullable String hashKey) {
        return new ContinueWatchBookInfo(bookId, bookType, bookTitle, bookPic, chapterId, readProgress, chapterCount, currentPlaySecond, totalSecond, displayType, hashKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContinueWatchBookInfo)) {
            return false;
        }
        ContinueWatchBookInfo continueWatchBookInfo = (ContinueWatchBookInfo) other;
        return Intrinsics.b(this.bookId, continueWatchBookInfo.bookId) && this.bookType == continueWatchBookInfo.bookType && Intrinsics.b(this.bookTitle, continueWatchBookInfo.bookTitle) && Intrinsics.b(this.bookPic, continueWatchBookInfo.bookPic) && Intrinsics.b(this.chapterId, continueWatchBookInfo.chapterId) && this.readProgress == continueWatchBookInfo.readProgress && this.chapterCount == continueWatchBookInfo.chapterCount && this.currentPlaySecond == continueWatchBookInfo.currentPlaySecond && this.totalSecond == continueWatchBookInfo.totalSecond && this.displayType == continueWatchBookInfo.displayType && Intrinsics.b(this.hashKey, continueWatchBookInfo.hashKey);
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final String getBookPic() {
        return this.bookPic;
    }

    @Nullable
    public final String getBookTitle() {
        return this.bookTitle;
    }

    public final int getBookType() {
        return this.bookType;
    }

    public final int getChapterCount() {
        return this.chapterCount;
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    public final int getCurrentPlaySecond() {
        return this.currentPlaySecond;
    }

    public final int getDisplayType() {
        return this.displayType;
    }

    @Nullable
    public final String getHashKey() {
        return this.hashKey;
    }

    public final int getReadProgress() {
        return this.readProgress;
    }

    public final int getTotalSecond() {
        return this.totalSecond;
    }

    public int hashCode() {
        String str = this.bookId;
        int iD = ij6.d(this.bookType, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.bookTitle;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bookPic;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.chapterId;
        int iD2 = ij6.d(this.displayType, ij6.d(this.totalSecond, ij6.d(this.currentPlaySecond, ij6.d(this.chapterCount, ij6.d(this.readProgress, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31), 31), 31), 31);
        String str5 = this.hashKey;
        return iD2 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.bookId;
        int i2 = this.bookType;
        String str2 = this.bookTitle;
        String str3 = this.bookPic;
        String str4 = this.chapterId;
        int i3 = this.readProgress;
        int i4 = this.chapterCount;
        int i5 = this.currentPlaySecond;
        int i6 = this.totalSecond;
        int i7 = this.displayType;
        String str5 = this.hashKey;
        StringBuilder sbL = v10.l(i2, "ContinueWatchBookInfo(bookId=", str, ", bookType=", ", bookTitle=");
        dv9.x(sbL, str2, ", bookPic=", str3, ", chapterId=");
        yz0.l(i3, str4, ", readProgress=", ", chapterCount=", sbL);
        dv9.r(i4, i5, ", currentPlaySecond=", ", totalSecond=", sbL);
        dv9.r(i6, i7, ", displayType=", ", hashKey=", sbL);
        return dv9.l(sbL, str5, ")");
    }

    public ContinueWatchBookInfo(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i3, int i4, int i5, int i6, int i7, @Nullable String str5) {
        this.bookId = str;
        this.bookType = i2;
        this.bookTitle = str2;
        this.bookPic = str3;
        this.chapterId = str4;
        this.readProgress = i3;
        this.chapterCount = i4;
        this.currentPlaySecond = i5;
        this.totalSecond = i6;
        this.displayType = i7;
        this.hashKey = str5;
    }
}
