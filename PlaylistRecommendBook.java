package com.newleaf.app.android.victor.player.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\t\u00109\u001a\u00020\u000eHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J©\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0005HÆ\u0001J\u0014\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0083\u0004J\n\u0010D\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010E\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001b\"\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001b¨\u0006F"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/PlaylistRecommendBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_type", "", "book_source", "book_title", "book_pic", "special_desc", "chapter_count", "theme", "", "collect_count", "", "read_count", "t_book_id", "screen_mode", "first_chapter_id", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "read_progress", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;JJLjava/lang/String;ILjava/lang/String;Lcom/newleaf/app/android/victor/bean/StartPlay;I)V", "getBook_id", "()Ljava/lang/String;", "getBook_type", "()I", "getBook_source", "getBook_title", "getBook_pic", "getSpecial_desc", "getChapter_count", "getTheme", "()Ljava/util/List;", "getCollect_count", "()J", "getRead_count", "getT_book_id", "getScreen_mode", "setScreen_mode", "(I)V", "getFirst_chapter_id", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getRead_progress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlaylistRecommendBook extends BaseBean {

    @NotNull
    private final String book_id;

    @NotNull
    private final String book_pic;
    private final int book_source;

    @NotNull
    private final String book_title;
    private final int book_type;
    private final int chapter_count;
    private final long collect_count;

    @NotNull
    private final String first_chapter_id;
    private final long read_count;
    private final int read_progress;
    private int screen_mode;

    @NotNull
    private final String special_desc;

    @Nullable
    private StartPlay start_play;

    @NotNull
    private final String t_book_id;

    @Nullable
    private final List<String> theme;

    public /* synthetic */ PlaylistRecommendBook(String str, int i2, int i3, String str2, String str3, String str4, int i4, List list, long j, long j2, String str5, int i5, String str6, StartPlay startPlay, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? 1 : i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? "" : str2, (i7 & 16) != 0 ? "" : str3, (i7 & 32) != 0 ? "" : str4, (i7 & 64) != 0 ? 0 : i4, (i7 & 128) != 0 ? null : list, (i7 & 256) != 0 ? 0L : j, (i7 & 512) == 0 ? j2 : 0L, (i7 & 1024) != 0 ? "" : str5, (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i5, (i7 & 4096) == 0 ? str6 : "", (i7 & 8192) != 0 ? null : startPlay, (i7 & 16384) != 0 ? 0 : i6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getRead_count() {
        return this.read_count;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFirst_chapter_id() {
        return this.first_chapter_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getRead_progress() {
        return this.read_progress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBook_source() {
        return this.book_source;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Nullable
    public final List<String> component8() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCollect_count() {
        return this.collect_count;
    }

    @NotNull
    public final PlaylistRecommendBook copy(@NotNull String book_id, int book_type, int book_source, @NotNull String book_title, @NotNull String book_pic, @NotNull String special_desc, int chapter_count, @Nullable List<String> theme, long collect_count, long read_count, @NotNull String t_book_id, int screen_mode, @NotNull String first_chapter_id, @Nullable StartPlay start_play, int read_progress) {
        do3.r(book_id, book_title, book_pic, special_desc, t_book_id);
        first_chapter_id.getClass();
        return new PlaylistRecommendBook(book_id, book_type, book_source, book_title, book_pic, special_desc, chapter_count, theme, collect_count, read_count, t_book_id, screen_mode, first_chapter_id, start_play, read_progress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaylistRecommendBook)) {
            return false;
        }
        PlaylistRecommendBook playlistRecommendBook = (PlaylistRecommendBook) other;
        return Intrinsics.b(this.book_id, playlistRecommendBook.book_id) && this.book_type == playlistRecommendBook.book_type && this.book_source == playlistRecommendBook.book_source && Intrinsics.b(this.book_title, playlistRecommendBook.book_title) && Intrinsics.b(this.book_pic, playlistRecommendBook.book_pic) && Intrinsics.b(this.special_desc, playlistRecommendBook.special_desc) && this.chapter_count == playlistRecommendBook.chapter_count && Intrinsics.b(this.theme, playlistRecommendBook.theme) && this.collect_count == playlistRecommendBook.collect_count && this.read_count == playlistRecommendBook.read_count && Intrinsics.b(this.t_book_id, playlistRecommendBook.t_book_id) && this.screen_mode == playlistRecommendBook.screen_mode && Intrinsics.b(this.first_chapter_id, playlistRecommendBook.first_chapter_id) && Intrinsics.b(this.start_play, playlistRecommendBook.start_play) && this.read_progress == playlistRecommendBook.read_progress;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final String getBook_pic() {
        return this.book_pic;
    }

    public final int getBook_source() {
        return this.book_source;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    public final long getCollect_count() {
        return this.collect_count;
    }

    @NotNull
    public final String getFirst_chapter_id() {
        return this.first_chapter_id;
    }

    public final long getRead_count() {
        return this.read_count;
    }

    public final int getRead_progress() {
        return this.read_progress;
    }

    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @NotNull
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @NotNull
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<String> getTheme() {
        return this.theme;
    }

    public int hashCode() {
        int iD = ij6.d(this.chapter_count, y02.d(y02.d(y02.d(ij6.d(this.book_source, ij6.d(this.book_type, this.book_id.hashCode() * 31, 31), 31), 31, this.book_title), 31, this.book_pic), 31, this.special_desc), 31);
        List<String> list = this.theme;
        int iD2 = y02.d(ij6.d(this.screen_mode, y02.d(y02.c(y02.c((iD + (list == null ? 0 : list.hashCode())) * 31, 31, this.collect_count), 31, this.read_count), 31, this.t_book_id), 31), 31, this.first_chapter_id);
        StartPlay startPlay = this.start_play;
        return Integer.hashCode(this.read_progress) + ((iD2 + (startPlay != null ? startPlay.hashCode() : 0)) * 31);
    }

    public final void setScreen_mode(int i2) {
        this.screen_mode = i2;
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        int i2 = this.book_type;
        int i3 = this.book_source;
        String str2 = this.book_title;
        String str3 = this.book_pic;
        String str4 = this.special_desc;
        int i4 = this.chapter_count;
        List<String> list = this.theme;
        long j = this.collect_count;
        long j2 = this.read_count;
        String str5 = this.t_book_id;
        int i5 = this.screen_mode;
        String str6 = this.first_chapter_id;
        StartPlay startPlay = this.start_play;
        int i6 = this.read_progress;
        StringBuilder sbL = v10.l(i2, "PlaylistRecommendBook(book_id=", str, ", book_type=", ", book_source=");
        y02.p(i3, ", book_title=", str2, ", book_pic=", sbL);
        dv9.x(sbL, str3, ", special_desc=", str4, ", chapter_count=");
        sbL.append(i4);
        sbL.append(", theme=");
        sbL.append(list);
        sbL.append(", collect_count=");
        sbL.append(j);
        ij6.y(sbL, j2, ", read_count=", ", t_book_id=");
        yz0.l(i5, str5, ", screen_mode=", ", first_chapter_id=", sbL);
        sbL.append(str6);
        sbL.append(", start_play=");
        sbL.append(startPlay);
        sbL.append(", read_progress=");
        return js1.k(sbL, ")", i6);
    }

    public PlaylistRecommendBook(@NotNull String str, int i2, int i3, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i4, @Nullable List<String> list, long j, long j2, @NotNull String str5, int i5, @NotNull String str6, @Nullable StartPlay startPlay, int i6) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.book_id = str;
        this.book_type = i2;
        this.book_source = i3;
        this.book_title = str2;
        this.book_pic = str3;
        this.special_desc = str4;
        this.chapter_count = i4;
        this.theme = list;
        this.collect_count = j;
        this.read_count = j2;
        this.t_book_id = str5;
        this.screen_mode = i5;
        this.first_chapter_id = str6;
        this.start_play = startPlay;
        this.read_progress = i6;
    }

    public PlaylistRecommendBook() {
        this(null, 0, 0, null, null, null, 0, null, 0L, 0L, null, 0, null, null, 0, 32767, null);
    }
}
