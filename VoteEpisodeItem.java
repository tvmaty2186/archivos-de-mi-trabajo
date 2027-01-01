package com.newleaf.app.android.victor.common.vote;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0012HÆ\u0003J\u0095\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0014\u00107\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u000109HÖ\u0083\u0004J\n\u0010:\u001a\u00020\nHÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010%R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006<"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteEpisodeItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "t_book_id", "", "book_title", "book_id", "book_pic", "tag", "", "rank", "", "vote", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "book_type", "online_status", "vote_id", "expired", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IILcom/newleaf/app/android/victor/bean/StartPlay;IILjava/lang/String;Z)V", "getT_book_id", "()Ljava/lang/String;", "getBook_title", "getBook_id", "getBook_pic", "getTag", "()Ljava/util/List;", "getRank", "()I", "getVote", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "getBook_type", "getOnline_status", "getVote_id", "setVote_id", "(Ljava/lang/String;)V", "getExpired", "()Z", "setExpired", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteEpisodeItem extends BaseBean {

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;
    private boolean expired;
    private final int online_status;
    private final int rank;

    @Nullable
    private final StartPlay start_play;

    @Nullable
    private final String t_book_id;

    @Nullable
    private final List<String> tag;
    private final int vote;

    @Nullable
    private String vote_id;

    public VoteEpisodeItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<String> list, int i2, int i3, @Nullable StartPlay startPlay, int i4, int i5, @Nullable String str5, boolean z) {
        this.t_book_id = str;
        this.book_title = str2;
        this.book_id = str3;
        this.book_pic = str4;
        this.tag = list;
        this.rank = i2;
        this.vote = i3;
        this.start_play = startPlay;
        this.book_type = i4;
        this.online_status = i5;
        this.vote_id = str5;
        this.expired = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoteEpisodeItem copy$default(VoteEpisodeItem voteEpisodeItem, String str, String str2, String str3, String str4, List list, int i2, int i3, StartPlay startPlay, int i4, int i5, String str5, boolean z, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = voteEpisodeItem.t_book_id;
        }
        if ((i6 & 2) != 0) {
            str2 = voteEpisodeItem.book_title;
        }
        if ((i6 & 4) != 0) {
            str3 = voteEpisodeItem.book_id;
        }
        if ((i6 & 8) != 0) {
            str4 = voteEpisodeItem.book_pic;
        }
        if ((i6 & 16) != 0) {
            list = voteEpisodeItem.tag;
        }
        if ((i6 & 32) != 0) {
            i2 = voteEpisodeItem.rank;
        }
        if ((i6 & 64) != 0) {
            i3 = voteEpisodeItem.vote;
        }
        if ((i6 & 128) != 0) {
            startPlay = voteEpisodeItem.start_play;
        }
        if ((i6 & 256) != 0) {
            i4 = voteEpisodeItem.book_type;
        }
        if ((i6 & 512) != 0) {
            i5 = voteEpisodeItem.online_status;
        }
        if ((i6 & 1024) != 0) {
            str5 = voteEpisodeItem.vote_id;
        }
        if ((i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            z = voteEpisodeItem.expired;
        }
        String str6 = str5;
        boolean z2 = z;
        int i7 = i4;
        int i8 = i5;
        int i9 = i3;
        StartPlay startPlay2 = startPlay;
        List list2 = list;
        int i10 = i2;
        return voteEpisodeItem.copy(str, str2, str3, str4, list2, i10, i9, startPlay2, i7, i8, str6, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getOnline_status() {
        return this.online_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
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

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getVote() {
        return this.vote;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @NotNull
    public final VoteEpisodeItem copy(@Nullable String t_book_id, @Nullable String book_title, @Nullable String book_id, @Nullable String book_pic, @Nullable List<String> tag, int rank, int vote, @Nullable StartPlay start_play, int book_type, int online_status, @Nullable String vote_id, boolean expired) {
        return new VoteEpisodeItem(t_book_id, book_title, book_id, book_pic, tag, rank, vote, start_play, book_type, online_status, vote_id, expired);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteEpisodeItem)) {
            return false;
        }
        VoteEpisodeItem voteEpisodeItem = (VoteEpisodeItem) other;
        return Intrinsics.b(this.t_book_id, voteEpisodeItem.t_book_id) && Intrinsics.b(this.book_title, voteEpisodeItem.book_title) && Intrinsics.b(this.book_id, voteEpisodeItem.book_id) && Intrinsics.b(this.book_pic, voteEpisodeItem.book_pic) && Intrinsics.b(this.tag, voteEpisodeItem.tag) && this.rank == voteEpisodeItem.rank && this.vote == voteEpisodeItem.vote && Intrinsics.b(this.start_play, voteEpisodeItem.start_play) && this.book_type == voteEpisodeItem.book_type && this.online_status == voteEpisodeItem.online_status && Intrinsics.b(this.vote_id, voteEpisodeItem.vote_id) && this.expired == voteEpisodeItem.expired;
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

    public final boolean getExpired() {
        return this.expired;
    }

    public final int getOnline_status() {
        return this.online_status;
    }

    public final int getRank() {
        return this.rank;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<String> getTag() {
        return this.tag;
    }

    public final int getVote() {
        return this.vote;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    public int hashCode() {
        String str = this.t_book_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.book_title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.book_id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.book_pic;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.tag;
        int iD = ij6.d(this.vote, ij6.d(this.rank, (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31, 31), 31);
        StartPlay startPlay = this.start_play;
        int iD2 = ij6.d(this.online_status, ij6.d(this.book_type, (iD + (startPlay == null ? 0 : startPlay.hashCode())) * 31, 31), 31);
        String str5 = this.vote_id;
        return Boolean.hashCode(this.expired) + ((iD2 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final void setExpired(boolean z) {
        this.expired = z;
    }

    public final void setVote_id(@Nullable String str) {
        this.vote_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.t_book_id;
        String str2 = this.book_title;
        String str3 = this.book_id;
        String str4 = this.book_pic;
        List<String> list = this.tag;
        int i2 = this.rank;
        int i3 = this.vote;
        StartPlay startPlay = this.start_play;
        int i4 = this.book_type;
        int i5 = this.online_status;
        String str5 = this.vote_id;
        boolean z = this.expired;
        StringBuilder sbO = dv9.o("VoteEpisodeItem(t_book_id=", str, ", book_title=", str2, ", book_id=");
        dv9.x(sbO, str3, ", book_pic=", str4, ", tag=");
        sbO.append(list);
        sbO.append(", rank=");
        sbO.append(i2);
        sbO.append(", vote=");
        sbO.append(i3);
        sbO.append(", start_play=");
        sbO.append(startPlay);
        sbO.append(", book_type=");
        dv9.r(i4, i5, ", online_status=", ", vote_id=", sbO);
        sbO.append(str5);
        sbO.append(", expired=");
        sbO.append(z);
        sbO.append(")");
        return sbO.toString();
    }
}
