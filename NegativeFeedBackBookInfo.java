package com.newleaf.app.android.victor.hall.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b-\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u0099\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0083\u0004J\n\u00106\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00107\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016¨\u00068"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/NegativeFeedBackBookInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookId", "", "bookType", "", "bookGenre", "bookSource", "bookTitle", "bookPic", "pageName", "sceneName", "shelfId", "channelId", "sonChannelId", "chapterId", "chapterOrderId", "<init>", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;I)V", "getBookId", "()Ljava/lang/String;", "getBookType", "()I", "getBookGenre", "getBookSource", "getBookTitle", "getBookPic", "setBookPic", "(Ljava/lang/String;)V", "getPageName", "getSceneName", "getShelfId", "getChannelId", "getSonChannelId", "getChapterId", "getChapterOrderId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NegativeFeedBackBookInfo extends BaseBean {
    private final int bookGenre;

    @Nullable
    private final String bookId;

    @Nullable
    private String bookPic;
    private final int bookSource;

    @Nullable
    private final String bookTitle;
    private final int bookType;
    private final int channelId;

    @Nullable
    private final String chapterId;
    private final int chapterOrderId;

    @Nullable
    private final String pageName;

    @Nullable
    private final String sceneName;
    private final int shelfId;

    @Nullable
    private final String sonChannelId;

    public /* synthetic */ NegativeFeedBackBookInfo(String str, int i2, int i3, int i4, String str2, String str3, String str4, String str5, int i5, int i6, String str6, String str7, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "" : str, (i8 & 2) != 0 ? 0 : i2, (i8 & 4) != 0 ? 0 : i3, (i8 & 8) == 0 ? i4 : 0, (i8 & 16) != 0 ? "" : str2, (i8 & 32) != 0 ? "" : str3, (i8 & 64) != 0 ? "" : str4, (i8 & 128) != 0 ? "" : str5, (i8 & 256) != 0 ? -1 : i5, (i8 & 512) != 0 ? -1 : i6, (i8 & 1024) != 0 ? "" : str6, (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0 ? str7 : "", (i8 & 4096) != 0 ? -1 : i7);
    }

    public static /* synthetic */ NegativeFeedBackBookInfo copy$default(NegativeFeedBackBookInfo negativeFeedBackBookInfo, String str, int i2, int i3, int i4, String str2, String str3, String str4, String str5, int i5, int i6, String str6, String str7, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = negativeFeedBackBookInfo.bookId;
        }
        return negativeFeedBackBookInfo.copy(str, (i8 & 2) != 0 ? negativeFeedBackBookInfo.bookType : i2, (i8 & 4) != 0 ? negativeFeedBackBookInfo.bookGenre : i3, (i8 & 8) != 0 ? negativeFeedBackBookInfo.bookSource : i4, (i8 & 16) != 0 ? negativeFeedBackBookInfo.bookTitle : str2, (i8 & 32) != 0 ? negativeFeedBackBookInfo.bookPic : str3, (i8 & 64) != 0 ? negativeFeedBackBookInfo.pageName : str4, (i8 & 128) != 0 ? negativeFeedBackBookInfo.sceneName : str5, (i8 & 256) != 0 ? negativeFeedBackBookInfo.shelfId : i5, (i8 & 512) != 0 ? negativeFeedBackBookInfo.channelId : i6, (i8 & 1024) != 0 ? negativeFeedBackBookInfo.sonChannelId : str6, (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? negativeFeedBackBookInfo.chapterId : str7, (i8 & 4096) != 0 ? negativeFeedBackBookInfo.chapterOrderId : i7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getChannelId() {
        return this.channelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSonChannelId() {
        return this.sonChannelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getChapterOrderId() {
        return this.chapterOrderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBookType() {
        return this.bookType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBookGenre() {
        return this.bookGenre;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBookSource() {
        return this.bookSource;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBookTitle() {
        return this.bookTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBookPic() {
        return this.bookPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSceneName() {
        return this.sceneName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getShelfId() {
        return this.shelfId;
    }

    @NotNull
    public final NegativeFeedBackBookInfo copy(@Nullable String bookId, int bookType, int bookGenre, int bookSource, @Nullable String bookTitle, @Nullable String bookPic, @Nullable String pageName, @Nullable String sceneName, int shelfId, int channelId, @Nullable String sonChannelId, @Nullable String chapterId, int chapterOrderId) {
        return new NegativeFeedBackBookInfo(bookId, bookType, bookGenre, bookSource, bookTitle, bookPic, pageName, sceneName, shelfId, channelId, sonChannelId, chapterId, chapterOrderId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NegativeFeedBackBookInfo)) {
            return false;
        }
        NegativeFeedBackBookInfo negativeFeedBackBookInfo = (NegativeFeedBackBookInfo) other;
        return Intrinsics.b(this.bookId, negativeFeedBackBookInfo.bookId) && this.bookType == negativeFeedBackBookInfo.bookType && this.bookGenre == negativeFeedBackBookInfo.bookGenre && this.bookSource == negativeFeedBackBookInfo.bookSource && Intrinsics.b(this.bookTitle, negativeFeedBackBookInfo.bookTitle) && Intrinsics.b(this.bookPic, negativeFeedBackBookInfo.bookPic) && Intrinsics.b(this.pageName, negativeFeedBackBookInfo.pageName) && Intrinsics.b(this.sceneName, negativeFeedBackBookInfo.sceneName) && this.shelfId == negativeFeedBackBookInfo.shelfId && this.channelId == negativeFeedBackBookInfo.channelId && Intrinsics.b(this.sonChannelId, negativeFeedBackBookInfo.sonChannelId) && Intrinsics.b(this.chapterId, negativeFeedBackBookInfo.chapterId) && this.chapterOrderId == negativeFeedBackBookInfo.chapterOrderId;
    }

    public final int getBookGenre() {
        return this.bookGenre;
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final String getBookPic() {
        return this.bookPic;
    }

    public final int getBookSource() {
        return this.bookSource;
    }

    @Nullable
    public final String getBookTitle() {
        return this.bookTitle;
    }

    public final int getBookType() {
        return this.bookType;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    public final int getChapterOrderId() {
        return this.chapterOrderId;
    }

    @Nullable
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    public final String getSceneName() {
        return this.sceneName;
    }

    public final int getShelfId() {
        return this.shelfId;
    }

    @Nullable
    public final String getSonChannelId() {
        return this.sonChannelId;
    }

    public int hashCode() {
        String str = this.bookId;
        int iD = ij6.d(this.bookSource, ij6.d(this.bookGenre, ij6.d(this.bookType, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31);
        String str2 = this.bookTitle;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bookPic;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pageName;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sceneName;
        int iD2 = ij6.d(this.channelId, ij6.d(this.shelfId, (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31), 31);
        String str6 = this.sonChannelId;
        int iHashCode4 = (iD2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.chapterId;
        return Integer.hashCode(this.chapterOrderId) + ((iHashCode4 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public final void setBookPic(@Nullable String str) {
        this.bookPic = str;
    }

    @NotNull
    public String toString() {
        String str = this.bookId;
        int i2 = this.bookType;
        int i3 = this.bookGenre;
        int i4 = this.bookSource;
        String str2 = this.bookTitle;
        String str3 = this.bookPic;
        String str4 = this.pageName;
        String str5 = this.sceneName;
        int i5 = this.shelfId;
        int i6 = this.channelId;
        String str6 = this.sonChannelId;
        String str7 = this.chapterId;
        int i7 = this.chapterOrderId;
        StringBuilder sbL = v10.l(i2, "NegativeFeedBackBookInfo(bookId=", str, ", bookType=", ", bookGenre=");
        dv9.r(i3, i4, ", bookSource=", ", bookTitle=", sbL);
        dv9.x(sbL, str2, ", bookPic=", str3, ", pageName=");
        dv9.x(sbL, str4, ", sceneName=", str5, ", shelfId=");
        dv9.r(i5, i6, ", channelId=", ", sonChannelId=", sbL);
        dv9.x(sbL, str6, ", chapterId=", str7, ", chapterOrderId=");
        return js1.k(sbL, ")", i7);
    }

    public NegativeFeedBackBookInfo(@Nullable String str, int i2, int i3, int i4, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i5, int i6, @Nullable String str6, @Nullable String str7, int i7) {
        this.bookId = str;
        this.bookType = i2;
        this.bookGenre = i3;
        this.bookSource = i4;
        this.bookTitle = str2;
        this.bookPic = str3;
        this.pageName = str4;
        this.sceneName = str5;
        this.shelfId = i5;
        this.channelId = i6;
        this.sonChannelId = str6;
        this.chapterId = str7;
        this.chapterOrderId = i7;
    }

    public NegativeFeedBackBookInfo() {
        this(null, 0, 0, 0, null, null, null, null, 0, 0, null, null, 0, 8191, null);
    }
}
