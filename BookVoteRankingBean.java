package com.newleaf.app.android.victor.common.vote;

import com.cicada.player.utils.webVtt.VttCssStyle;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u00107\u001a\u00020\u0015HÆ\u0003J\u0093\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0014\u00109\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0083\u0004J\n\u0010<\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006>"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/BookVoteRankingBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "count_down", "", "activity_id", "previous_winners", "Lcom/newleaf/app/android/victor/common/vote/VoteWinnerBean;", "episode_list", "Lcom/newleaf/app/android/victor/common/vote/VoteEpisodeBean;", "vote_page", "Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;", "rules", "vote_id", "expired", "", "expired_popup", "Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "error", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lcom/newleaf/app/android/victor/common/vote/VoteWinnerBean;Lcom/newleaf/app/android/victor/common/vote/VoteEpisodeBean;Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;Ljava/lang/String;Ljava/lang/String;ZLcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;I)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getCount_down", "()J", "getActivity_id", "getPrevious_winners", "()Lcom/newleaf/app/android/victor/common/vote/VoteWinnerBean;", "getEpisode_list", "()Lcom/newleaf/app/android/victor/common/vote/VoteEpisodeBean;", "getVote_page", "()Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;", "getRules", "getVote_id", "getExpired", "()Z", "getExpired_popup", "()Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "getError", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookVoteRankingBean extends BaseBean {

    @Nullable
    private final String activity_id;
    private final long count_down;

    @Nullable
    private final VoteEpisodeBean episode_list;
    private final int error;
    private final boolean expired;

    @Nullable
    private final VoteExpiredPopup expired_popup;

    @Nullable
    private final VoteWinnerBean previous_winners;

    @Nullable
    private final String rules;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @Nullable
    private final String vote_id;

    @Nullable
    private final BookVoteBean vote_page;

    public BookVoteRankingBean(@Nullable String str, @Nullable String str2, long j, @Nullable String str3, @Nullable VoteWinnerBean voteWinnerBean, @Nullable VoteEpisodeBean voteEpisodeBean, @Nullable BookVoteBean bookVoteBean, @Nullable String str4, @Nullable String str5, boolean z, @Nullable VoteExpiredPopup voteExpiredPopup, int i2) {
        this.title = str;
        this.subtitle = str2;
        this.count_down = j;
        this.activity_id = str3;
        this.previous_winners = voteWinnerBean;
        this.episode_list = voteEpisodeBean;
        this.vote_page = bookVoteBean;
        this.rules = str4;
        this.vote_id = str5;
        this.expired = z;
        this.expired_popup = voteExpiredPopup;
        this.error = i2;
    }

    public static /* synthetic */ BookVoteRankingBean copy$default(BookVoteRankingBean bookVoteRankingBean, String str, String str2, long j, String str3, VoteWinnerBean voteWinnerBean, VoteEpisodeBean voteEpisodeBean, BookVoteBean bookVoteBean, String str4, String str5, boolean z, VoteExpiredPopup voteExpiredPopup, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = bookVoteRankingBean.title;
        }
        return bookVoteRankingBean.copy(str, (i3 & 2) != 0 ? bookVoteRankingBean.subtitle : str2, (i3 & 4) != 0 ? bookVoteRankingBean.count_down : j, (i3 & 8) != 0 ? bookVoteRankingBean.activity_id : str3, (i3 & 16) != 0 ? bookVoteRankingBean.previous_winners : voteWinnerBean, (i3 & 32) != 0 ? bookVoteRankingBean.episode_list : voteEpisodeBean, (i3 & 64) != 0 ? bookVoteRankingBean.vote_page : bookVoteBean, (i3 & 128) != 0 ? bookVoteRankingBean.rules : str4, (i3 & 256) != 0 ? bookVoteRankingBean.vote_id : str5, (i3 & 512) != 0 ? bookVoteRankingBean.expired : z, (i3 & 1024) != 0 ? bookVoteRankingBean.expired_popup : voteExpiredPopup, (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? bookVoteRankingBean.error : i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final VoteExpiredPopup getExpired_popup() {
        return this.expired_popup;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getError() {
        return this.error;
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
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VoteWinnerBean getPrevious_winners() {
        return this.previous_winners;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VoteEpisodeBean getEpisode_list() {
        return this.episode_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BookVoteBean getVote_page() {
        return this.vote_page;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRules() {
        return this.rules;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @NotNull
    public final BookVoteRankingBean copy(@Nullable String title, @Nullable String subtitle, long count_down, @Nullable String activity_id, @Nullable VoteWinnerBean previous_winners, @Nullable VoteEpisodeBean episode_list, @Nullable BookVoteBean vote_page, @Nullable String rules, @Nullable String vote_id, boolean expired, @Nullable VoteExpiredPopup expired_popup, int error) {
        return new BookVoteRankingBean(title, subtitle, count_down, activity_id, previous_winners, episode_list, vote_page, rules, vote_id, expired, expired_popup, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookVoteRankingBean)) {
            return false;
        }
        BookVoteRankingBean bookVoteRankingBean = (BookVoteRankingBean) other;
        return Intrinsics.b(this.title, bookVoteRankingBean.title) && Intrinsics.b(this.subtitle, bookVoteRankingBean.subtitle) && this.count_down == bookVoteRankingBean.count_down && Intrinsics.b(this.activity_id, bookVoteRankingBean.activity_id) && Intrinsics.b(this.previous_winners, bookVoteRankingBean.previous_winners) && Intrinsics.b(this.episode_list, bookVoteRankingBean.episode_list) && Intrinsics.b(this.vote_page, bookVoteRankingBean.vote_page) && Intrinsics.b(this.rules, bookVoteRankingBean.rules) && Intrinsics.b(this.vote_id, bookVoteRankingBean.vote_id) && this.expired == bookVoteRankingBean.expired && Intrinsics.b(this.expired_popup, bookVoteRankingBean.expired_popup) && this.error == bookVoteRankingBean.error;
    }

    @Nullable
    public final String getActivity_id() {
        return this.activity_id;
    }

    public final long getCount_down() {
        return this.count_down;
    }

    @Nullable
    public final VoteEpisodeBean getEpisode_list() {
        return this.episode_list;
    }

    public final int getError() {
        return this.error;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    @Nullable
    public final VoteExpiredPopup getExpired_popup() {
        return this.expired_popup;
    }

    @Nullable
    public final VoteWinnerBean getPrevious_winners() {
        return this.previous_winners;
    }

    @Nullable
    public final String getRules() {
        return this.rules;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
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
    public final BookVoteBean getVote_page() {
        return this.vote_page;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iC = y02.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.count_down);
        String str3 = this.activity_id;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        VoteWinnerBean voteWinnerBean = this.previous_winners;
        int iHashCode3 = (iHashCode2 + (voteWinnerBean == null ? 0 : voteWinnerBean.hashCode())) * 31;
        VoteEpisodeBean voteEpisodeBean = this.episode_list;
        int iHashCode4 = (iHashCode3 + (voteEpisodeBean == null ? 0 : voteEpisodeBean.hashCode())) * 31;
        BookVoteBean bookVoteBean = this.vote_page;
        int iHashCode5 = (iHashCode4 + (bookVoteBean == null ? 0 : bookVoteBean.hashCode())) * 31;
        String str4 = this.rules;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vote_id;
        int iA = qub.a((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.expired);
        VoteExpiredPopup voteExpiredPopup = this.expired_popup;
        return Integer.hashCode(this.error) + ((iA + (voteExpiredPopup != null ? voteExpiredPopup.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        long j = this.count_down;
        String str3 = this.activity_id;
        VoteWinnerBean voteWinnerBean = this.previous_winners;
        VoteEpisodeBean voteEpisodeBean = this.episode_list;
        BookVoteBean bookVoteBean = this.vote_page;
        String str4 = this.rules;
        String str5 = this.vote_id;
        boolean z = this.expired;
        VoteExpiredPopup voteExpiredPopup = this.expired_popup;
        int i2 = this.error;
        StringBuilder sbO = dv9.o("BookVoteRankingBean(title=", str, ", subtitle=", str2, ", count_down=");
        qub.w(sbO, j, ", activity_id=", str3);
        sbO.append(", previous_winners=");
        sbO.append(voteWinnerBean);
        sbO.append(", episode_list=");
        sbO.append(voteEpisodeBean);
        sbO.append(", vote_page=");
        sbO.append(bookVoteBean);
        sbO.append(", rules=");
        sbO.append(str4);
        sbO.append(", vote_id=");
        sbO.append(str5);
        sbO.append(", expired=");
        sbO.append(z);
        sbO.append(", expired_popup=");
        sbO.append(voteExpiredPopup);
        sbO.append(", error=");
        sbO.append(i2);
        sbO.append(")");
        return sbO.toString();
    }
}
