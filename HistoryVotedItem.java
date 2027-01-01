package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\u008b\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0014\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u000106HÖ\u0083\u0004J\n\u00107\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010#R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00069"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/HistoryVotedItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_title", "", "rank", "", "book_id", "book_pic", "vote", "lead_by", "tag", "", "book_type", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "vote_id", "expired", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;ILcom/newleaf/app/android/victor/bean/StartPlay;Ljava/lang/String;Z)V", "getBook_title", "()Ljava/lang/String;", "getRank", "()I", "getBook_id", "getBook_pic", "getVote", "getLead_by", "getTag", "()Ljava/util/List;", "getBook_type", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "getVote_id", "setVote_id", "(Ljava/lang/String;)V", "getExpired", "()Z", "setExpired", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HistoryVotedItem extends BaseBean {

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;
    private boolean expired;

    @Nullable
    private final String lead_by;
    private final int rank;

    @Nullable
    private final StartPlay start_play;

    @Nullable
    private final List<String> tag;
    private final int vote;

    @Nullable
    private String vote_id;

    public HistoryVotedItem(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3, int i3, @Nullable String str4, @Nullable List<String> list, int i4, @Nullable StartPlay startPlay, @Nullable String str5, boolean z) {
        this.book_title = str;
        this.rank = i2;
        this.book_id = str2;
        this.book_pic = str3;
        this.vote = i3;
        this.lead_by = str4;
        this.tag = list;
        this.book_type = i4;
        this.start_play = startPlay;
        this.vote_id = str5;
        this.expired = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HistoryVotedItem copy$default(HistoryVotedItem historyVotedItem, String str, int i2, String str2, String str3, int i3, String str4, List list, int i4, StartPlay startPlay, String str5, boolean z, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = historyVotedItem.book_title;
        }
        if ((i5 & 2) != 0) {
            i2 = historyVotedItem.rank;
        }
        if ((i5 & 4) != 0) {
            str2 = historyVotedItem.book_id;
        }
        if ((i5 & 8) != 0) {
            str3 = historyVotedItem.book_pic;
        }
        if ((i5 & 16) != 0) {
            i3 = historyVotedItem.vote;
        }
        if ((i5 & 32) != 0) {
            str4 = historyVotedItem.lead_by;
        }
        if ((i5 & 64) != 0) {
            list = historyVotedItem.tag;
        }
        if ((i5 & 128) != 0) {
            i4 = historyVotedItem.book_type;
        }
        if ((i5 & 256) != 0) {
            startPlay = historyVotedItem.start_play;
        }
        if ((i5 & 512) != 0) {
            str5 = historyVotedItem.vote_id;
        }
        if ((i5 & 1024) != 0) {
            z = historyVotedItem.expired;
        }
        String str6 = str5;
        boolean z2 = z;
        int i6 = i4;
        StartPlay startPlay2 = startPlay;
        String str7 = str4;
        List list2 = list;
        int i7 = i3;
        String str8 = str2;
        return historyVotedItem.copy(str, i2, str8, str3, i7, str7, list2, i6, startPlay2, str6, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRank() {
        return this.rank;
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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVote() {
        return this.vote;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLead_by() {
        return this.lead_by;
    }

    @Nullable
    public final List<String> component7() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @NotNull
    public final HistoryVotedItem copy(@Nullable String book_title, int rank, @Nullable String book_id, @Nullable String book_pic, int vote, @Nullable String lead_by, @Nullable List<String> tag, int book_type, @Nullable StartPlay start_play, @Nullable String vote_id, boolean expired) {
        return new HistoryVotedItem(book_title, rank, book_id, book_pic, vote, lead_by, tag, book_type, start_play, vote_id, expired);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryVotedItem)) {
            return false;
        }
        HistoryVotedItem historyVotedItem = (HistoryVotedItem) other;
        return Intrinsics.b(this.book_title, historyVotedItem.book_title) && this.rank == historyVotedItem.rank && Intrinsics.b(this.book_id, historyVotedItem.book_id) && Intrinsics.b(this.book_pic, historyVotedItem.book_pic) && this.vote == historyVotedItem.vote && Intrinsics.b(this.lead_by, historyVotedItem.lead_by) && Intrinsics.b(this.tag, historyVotedItem.tag) && this.book_type == historyVotedItem.book_type && Intrinsics.b(this.start_play, historyVotedItem.start_play) && Intrinsics.b(this.vote_id, historyVotedItem.vote_id) && this.expired == historyVotedItem.expired;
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

    @Nullable
    public final String getLead_by() {
        return this.lead_by;
    }

    public final int getRank() {
        return this.rank;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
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
        String str = this.book_title;
        int iD = ij6.d(this.rank, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.book_id;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.book_pic;
        int iD2 = ij6.d(this.vote, (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.lead_by;
        int iHashCode2 = (iD2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.tag;
        int iD3 = ij6.d(this.book_type, (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31);
        StartPlay startPlay = this.start_play;
        int iHashCode3 = (iD3 + (startPlay == null ? 0 : startPlay.hashCode())) * 31;
        String str5 = this.vote_id;
        return Boolean.hashCode(this.expired) + ((iHashCode3 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final void setExpired(boolean z) {
        this.expired = z;
    }

    public final void setVote_id(@Nullable String str) {
        this.vote_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.book_title;
        int i2 = this.rank;
        String str2 = this.book_id;
        String str3 = this.book_pic;
        int i3 = this.vote;
        String str4 = this.lead_by;
        List<String> list = this.tag;
        int i4 = this.book_type;
        StartPlay startPlay = this.start_play;
        String str5 = this.vote_id;
        boolean z = this.expired;
        StringBuilder sbL = v10.l(i2, "HistoryVotedItem(book_title=", str, ", rank=", ", book_id=");
        dv9.x(sbL, str2, ", book_pic=", str3, ", vote=");
        y02.p(i3, ", lead_by=", str4, ", tag=", sbL);
        sbL.append(list);
        sbL.append(", book_type=");
        sbL.append(i4);
        sbL.append(", start_play=");
        sbL.append(startPlay);
        sbL.append(", vote_id=");
        sbL.append(str5);
        sbL.append(", expired=");
        return js1.l(sbL, z, ")");
    }
}
