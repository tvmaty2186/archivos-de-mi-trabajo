package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteWinnerItemV2;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "vote_id", "win_book", "Lcom/newleaf/app/android/victor/common/vote/WinsBook;", "next_season_book", "Lcom/newleaf/app/android/victor/common/vote/PreviewBook;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/common/vote/WinsBook;Lcom/newleaf/app/android/victor/common/vote/PreviewBook;)V", "getTitle", "()Ljava/lang/String;", "getVote_id", "getWin_book", "()Lcom/newleaf/app/android/victor/common/vote/WinsBook;", "getNext_season_book", "()Lcom/newleaf/app/android/victor/common/vote/PreviewBook;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteWinnerItemV2 extends BaseBean {

    @Nullable
    private final PreviewBook next_season_book;

    @Nullable
    private final String title;

    @Nullable
    private final String vote_id;

    @Nullable
    private final WinsBook win_book;

    public VoteWinnerItemV2(@Nullable String str, @Nullable String str2, @Nullable WinsBook winsBook, @Nullable PreviewBook previewBook) {
        this.title = str;
        this.vote_id = str2;
        this.win_book = winsBook;
        this.next_season_book = previewBook;
    }

    public static /* synthetic */ VoteWinnerItemV2 copy$default(VoteWinnerItemV2 voteWinnerItemV2, String str, String str2, WinsBook winsBook, PreviewBook previewBook, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = voteWinnerItemV2.title;
        }
        if ((i2 & 2) != 0) {
            str2 = voteWinnerItemV2.vote_id;
        }
        if ((i2 & 4) != 0) {
            winsBook = voteWinnerItemV2.win_book;
        }
        if ((i2 & 8) != 0) {
            previewBook = voteWinnerItemV2.next_season_book;
        }
        return voteWinnerItemV2.copy(str, str2, winsBook, previewBook);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WinsBook getWin_book() {
        return this.win_book;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PreviewBook getNext_season_book() {
        return this.next_season_book;
    }

    @NotNull
    public final VoteWinnerItemV2 copy(@Nullable String title, @Nullable String vote_id, @Nullable WinsBook win_book, @Nullable PreviewBook next_season_book) {
        return new VoteWinnerItemV2(title, vote_id, win_book, next_season_book);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteWinnerItemV2)) {
            return false;
        }
        VoteWinnerItemV2 voteWinnerItemV2 = (VoteWinnerItemV2) other;
        return Intrinsics.b(this.title, voteWinnerItemV2.title) && Intrinsics.b(this.vote_id, voteWinnerItemV2.vote_id) && Intrinsics.b(this.win_book, voteWinnerItemV2.win_book) && Intrinsics.b(this.next_season_book, voteWinnerItemV2.next_season_book);
    }

    @Nullable
    public final PreviewBook getNext_season_book() {
        return this.next_season_book;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    public final WinsBook getWin_book() {
        return this.win_book;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vote_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        WinsBook winsBook = this.win_book;
        int iHashCode3 = (iHashCode2 + (winsBook == null ? 0 : winsBook.hashCode())) * 31;
        PreviewBook previewBook = this.next_season_book;
        return iHashCode3 + (previewBook != null ? previewBook.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.vote_id;
        WinsBook winsBook = this.win_book;
        PreviewBook previewBook = this.next_season_book;
        StringBuilder sbO = dv9.o("VoteWinnerItemV2(title=", str, ", vote_id=", str2, ", win_book=");
        sbO.append(winsBook);
        sbO.append(", next_season_book=");
        sbO.append(previewBook);
        sbO.append(")");
        return sbO.toString();
    }
}
