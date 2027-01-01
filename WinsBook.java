package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/WinsBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_type", "", "book_title", "book_pic", "tag", "", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getBook_id", "()Ljava/lang/String;", "getBook_type", "()I", "getBook_title", "getBook_pic", "getTag", "()Ljava/util/List;", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WinsBook extends BaseBean {

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;

    @Nullable
    private final StartPlay start_play;

    @Nullable
    private final List<String> tag;

    public WinsBook(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable StartPlay startPlay) {
        this.book_id = str;
        this.book_type = i2;
        this.book_title = str2;
        this.book_pic = str3;
        this.tag = list;
        this.start_play = startPlay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WinsBook copy$default(WinsBook winsBook, String str, int i2, String str2, String str3, List list, StartPlay startPlay, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = winsBook.book_id;
        }
        if ((i3 & 2) != 0) {
            i2 = winsBook.book_type;
        }
        if ((i3 & 4) != 0) {
            str2 = winsBook.book_title;
        }
        if ((i3 & 8) != 0) {
            str3 = winsBook.book_pic;
        }
        if ((i3 & 16) != 0) {
            list = winsBook.tag;
        }
        if ((i3 & 32) != 0) {
            startPlay = winsBook.start_play;
        }
        List list2 = list;
        StartPlay startPlay2 = startPlay;
        return winsBook.copy(str, i2, str2, str3, list2, startPlay2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final List<String> component5() {
        return this.tag;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @NotNull
    public final WinsBook copy(@Nullable String book_id, int book_type, @Nullable String book_title, @Nullable String book_pic, @Nullable List<String> tag, @Nullable StartPlay start_play) {
        return new WinsBook(book_id, book_type, book_title, book_pic, tag, start_play);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WinsBook)) {
            return false;
        }
        WinsBook winsBook = (WinsBook) other;
        return Intrinsics.b(this.book_id, winsBook.book_id) && this.book_type == winsBook.book_type && Intrinsics.b(this.book_title, winsBook.book_title) && Intrinsics.b(this.book_pic, winsBook.book_pic) && Intrinsics.b(this.tag, winsBook.tag) && Intrinsics.b(this.start_play, winsBook.start_play);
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

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final List<String> getTag() {
        return this.tag;
    }

    public int hashCode() {
        String str = this.book_id;
        int iD = ij6.d(this.book_type, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.book_title;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.book_pic;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.tag;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        StartPlay startPlay = this.start_play;
        return iHashCode3 + (startPlay != null ? startPlay.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        int i2 = this.book_type;
        String str2 = this.book_title;
        String str3 = this.book_pic;
        List<String> list = this.tag;
        StartPlay startPlay = this.start_play;
        StringBuilder sbL = v10.l(i2, "WinsBook(book_id=", str, ", book_type=", ", book_title=");
        dv9.x(sbL, str2, ", book_pic=", str3, ", tag=");
        sbL.append(list);
        sbL.append(", start_play=");
        sbL.append(startPlay);
        sbL.append(")");
        return sbL.toString();
    }
}
