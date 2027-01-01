package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0083\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u00020\u0006HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/ContinueBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_title", "", "book_pic", "book_type", "", "play_info", "book_id", "chapter_count", "read_progress", "chapter_id", "display_type", "second", "startPlay", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;IILcom/newleaf/app/android/victor/bean/StartPlay;)V", "getBook_title", "()Ljava/lang/String;", "getBook_pic", "getBook_type", "()I", "getPlay_info", "getBook_id", "getChapter_count", "getRead_progress", "getChapter_id", "getDisplay_type", "setDisplay_type", "(I)V", "getSecond", "getStartPlay", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "setStartPlay", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContinueBook extends BaseBean {

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;
    private final int chapter_count;

    @Nullable
    private final String chapter_id;
    private int display_type;

    @Nullable
    private final String play_info;
    private final int read_progress;
    private final int second;

    @SerializedName("start_play")
    @Nullable
    private StartPlay startPlay;

    public /* synthetic */ ContinueBook(String str, String str2, int i2, String str3, String str4, int i3, int i4, String str5, int i5, int i6, StartPlay startPlay, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i7 & 4) != 0 ? 0 : i2, str3, str4, (i7 & 32) != 0 ? 0 : i3, (i7 & 64) != 0 ? 0 : i4, str5, (i7 & 256) != 0 ? 0 : i5, (i7 & 512) != 0 ? 5 : i6, startPlay);
    }

    public static /* synthetic */ ContinueBook copy$default(ContinueBook continueBook, String str, String str2, int i2, String str3, String str4, int i3, int i4, String str5, int i5, int i6, StartPlay startPlay, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = continueBook.book_title;
        }
        if ((i7 & 2) != 0) {
            str2 = continueBook.book_pic;
        }
        if ((i7 & 4) != 0) {
            i2 = continueBook.book_type;
        }
        if ((i7 & 8) != 0) {
            str3 = continueBook.play_info;
        }
        if ((i7 & 16) != 0) {
            str4 = continueBook.book_id;
        }
        if ((i7 & 32) != 0) {
            i3 = continueBook.chapter_count;
        }
        if ((i7 & 64) != 0) {
            i4 = continueBook.read_progress;
        }
        if ((i7 & 128) != 0) {
            str5 = continueBook.chapter_id;
        }
        if ((i7 & 256) != 0) {
            i5 = continueBook.display_type;
        }
        if ((i7 & 512) != 0) {
            i6 = continueBook.second;
        }
        if ((i7 & 1024) != 0) {
            startPlay = continueBook.startPlay;
        }
        int i8 = i6;
        StartPlay startPlay2 = startPlay;
        String str6 = str5;
        int i9 = i5;
        int i10 = i3;
        int i11 = i4;
        String str7 = str4;
        int i12 = i2;
        return continueBook.copy(str, str2, i12, str3, str7, i10, i11, str6, i9, i8, startPlay2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSecond() {
        return this.second;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final StartPlay getStartPlay() {
        return this.startPlay;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlay_info() {
        return this.play_info;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getChapter_count() {
        return this.chapter_count;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRead_progress() {
        return this.read_progress;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getDisplay_type() {
        return this.display_type;
    }

    @NotNull
    public final ContinueBook copy(@Nullable String book_title, @Nullable String book_pic, int book_type, @Nullable String play_info, @Nullable String book_id, int chapter_count, int read_progress, @Nullable String chapter_id, int display_type, int second, @Nullable StartPlay startPlay) {
        return new ContinueBook(book_title, book_pic, book_type, play_info, book_id, chapter_count, read_progress, chapter_id, display_type, second, startPlay);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContinueBook)) {
            return false;
        }
        ContinueBook continueBook = (ContinueBook) other;
        return Intrinsics.b(this.book_title, continueBook.book_title) && Intrinsics.b(this.book_pic, continueBook.book_pic) && this.book_type == continueBook.book_type && Intrinsics.b(this.play_info, continueBook.play_info) && Intrinsics.b(this.book_id, continueBook.book_id) && this.chapter_count == continueBook.chapter_count && this.read_progress == continueBook.read_progress && Intrinsics.b(this.chapter_id, continueBook.chapter_id) && this.display_type == continueBook.display_type && this.second == continueBook.second && Intrinsics.b(this.startPlay, continueBook.startPlay);
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Nullable
    public final String getChapter_id() {
        return this.chapter_id;
    }

    public final int getDisplay_type() {
        return this.display_type;
    }

    @Nullable
    public final String getPlay_info() {
        return this.play_info;
    }

    public final int getRead_progress() {
        return this.read_progress;
    }

    public final int getSecond() {
        return this.second;
    }

    @Nullable
    public final StartPlay getStartPlay() {
        return this.startPlay;
    }

    public int hashCode() {
        String str = this.book_title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.book_pic;
        int iD = ij6.d(this.book_type, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.play_info;
        int iHashCode2 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.book_id;
        int iD2 = ij6.d(this.read_progress, ij6.d(this.chapter_count, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31);
        String str5 = this.chapter_id;
        int iD3 = ij6.d(this.second, ij6.d(this.display_type, (iD2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31), 31);
        StartPlay startPlay = this.startPlay;
        return iD3 + (startPlay != null ? startPlay.hashCode() : 0);
    }

    public final void setDisplay_type(int i2) {
        this.display_type = i2;
    }

    public final void setStartPlay(@Nullable StartPlay startPlay) {
        this.startPlay = startPlay;
    }

    @NotNull
    public String toString() {
        String str = this.book_title;
        String str2 = this.book_pic;
        int i2 = this.book_type;
        String str3 = this.play_info;
        String str4 = this.book_id;
        int i3 = this.chapter_count;
        int i4 = this.read_progress;
        String str5 = this.chapter_id;
        int i5 = this.display_type;
        int i6 = this.second;
        StartPlay startPlay = this.startPlay;
        StringBuilder sbO = dv9.o("ContinueBook(book_title=", str, ", book_pic=", str2, ", book_type=");
        y02.p(i2, ", play_info=", str3, ", book_id=", sbO);
        yz0.l(i3, str4, ", chapter_count=", ", read_progress=", sbO);
        y02.p(i4, ", chapter_id=", str5, ", display_type=", sbO);
        dv9.r(i5, i6, ", second=", ", startPlay=", sbO);
        sbO.append(startPlay);
        sbO.append(")");
        return sbO.toString();
    }

    public ContinueBook(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, int i3, int i4, @Nullable String str5, int i5, int i6, @Nullable StartPlay startPlay) {
        this.book_title = str;
        this.book_pic = str2;
        this.book_type = i2;
        this.play_info = str3;
        this.book_id = str4;
        this.chapter_count = i3;
        this.read_progress = i4;
        this.chapter_id = str5;
        this.display_type = i5;
        this.second = i6;
        this.startPlay = startPlay;
    }
}
