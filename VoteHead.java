package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020\rHÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006."}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteHead;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "count_down", "", "bookPic", "t_book_id", "book_id", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "book_type", "", "moduleName", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/StartPlay;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getCount_down", "()J", "getBookPic", "getT_book_id", "getBook_id", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "getBook_type", "()I", "getModuleName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteHead extends BaseBean {

    @Nullable
    private final String bookPic;

    @Nullable
    private final String book_id;
    private final int book_type;
    private final long count_down;

    @Nullable
    private final String moduleName;

    @Nullable
    private final StartPlay start_play;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String t_book_id;

    @Nullable
    private final String title;

    public /* synthetic */ VoteHead(String str, String str2, long j, String str3, String str4, String str5, StartPlay startPlay, int i2, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0L : j, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? "" : str5, (i3 & 64) != 0 ? null : startPlay, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? "" : str6);
    }

    public static /* synthetic */ VoteHead copy$default(VoteHead voteHead, String str, String str2, long j, String str3, String str4, String str5, StartPlay startPlay, int i2, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = voteHead.title;
        }
        if ((i3 & 2) != 0) {
            str2 = voteHead.subtitle;
        }
        if ((i3 & 4) != 0) {
            j = voteHead.count_down;
        }
        if ((i3 & 8) != 0) {
            str3 = voteHead.bookPic;
        }
        if ((i3 & 16) != 0) {
            str4 = voteHead.t_book_id;
        }
        if ((i3 & 32) != 0) {
            str5 = voteHead.book_id;
        }
        if ((i3 & 64) != 0) {
            startPlay = voteHead.start_play;
        }
        if ((i3 & 128) != 0) {
            i2 = voteHead.book_type;
        }
        if ((i3 & 256) != 0) {
            str6 = voteHead.moduleName;
        }
        int i4 = i2;
        String str7 = str6;
        long j2 = j;
        return voteHead.copy(str, str2, j2, str3, str4, str5, startPlay, i4, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCount_down() {
        return this.count_down;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBookPic() {
        return this.bookPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    public final VoteHead copy(@Nullable String title, @Nullable String subtitle, long count_down, @Nullable String bookPic, @Nullable String t_book_id, @Nullable String book_id, @Nullable StartPlay start_play, int book_type, @Nullable String moduleName) {
        return new VoteHead(title, subtitle, count_down, bookPic, t_book_id, book_id, start_play, book_type, moduleName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteHead)) {
            return false;
        }
        VoteHead voteHead = (VoteHead) other;
        return Intrinsics.b(this.title, voteHead.title) && Intrinsics.b(this.subtitle, voteHead.subtitle) && this.count_down == voteHead.count_down && Intrinsics.b(this.bookPic, voteHead.bookPic) && Intrinsics.b(this.t_book_id, voteHead.t_book_id) && Intrinsics.b(this.book_id, voteHead.book_id) && Intrinsics.b(this.start_play, voteHead.start_play) && this.book_type == voteHead.book_type && Intrinsics.b(this.moduleName, voteHead.moduleName);
    }

    @Nullable
    public final String getBookPic() {
        return this.bookPic;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public final long getCount_down() {
        return this.count_down;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iC = y02.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.count_down);
        String str3 = this.bookPic;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.t_book_id;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.book_id;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        StartPlay startPlay = this.start_play;
        int iD = ij6.d(this.book_type, (iHashCode4 + (startPlay == null ? 0 : startPlay.hashCode())) * 31, 31);
        String str6 = this.moduleName;
        return iD + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        long j = this.count_down;
        String str3 = this.bookPic;
        String str4 = this.t_book_id;
        String str5 = this.book_id;
        StartPlay startPlay = this.start_play;
        int i2 = this.book_type;
        String str6 = this.moduleName;
        StringBuilder sbO = dv9.o("VoteHead(title=", str, ", subtitle=", str2, ", count_down=");
        qub.w(sbO, j, ", bookPic=", str3);
        dv9.x(sbO, ", t_book_id=", str4, ", book_id=", str5);
        sbO.append(", start_play=");
        sbO.append(startPlay);
        sbO.append(", book_type=");
        sbO.append(i2);
        return ij6.q(sbO, ", moduleName=", str6, ")");
    }

    public VoteHead(@Nullable String str, @Nullable String str2, long j, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable StartPlay startPlay, int i2, @Nullable String str6) {
        this.title = str;
        this.subtitle = str2;
        this.count_down = j;
        this.bookPic = str3;
        this.t_book_id = str4;
        this.book_id = str5;
        this.start_play = startPlay;
        this.book_type = i2;
        this.moduleName = str6;
    }

    public VoteHead() {
        this(null, null, 0L, null, null, null, null, 0, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
    }
}
