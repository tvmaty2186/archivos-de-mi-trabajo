package com.newleaf.app.android.victor.common.vote;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010#\u001a\u00020\u0003¢\u0006\u0004\b$\u0010%J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010M\u001a\u00020\u000bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010 HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\"HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003Jï\u0001\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020\u0003HÆ\u0001J\u0014\u0010]\u001a\u00020\u00052\b\u0010^\u001a\u0004\u0018\u00010_HÖ\u0083\u0004J\n\u0010`\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010a\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u0010+R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bB\u0010+R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010'¨\u0006b"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteRankPageResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "error", "", "expired", "", "vote_id", "", "title", "subtitle", "count_down", "", "previousWins", "Lcom/newleaf/app/android/victor/common/vote/VoteWinnerBeanV2;", "currentRanking", "Lcom/newleaf/app/android/victor/common/vote/VoteEpisodeBean;", "rules", "expired_popup", "Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "vote_closed", "closed_popup", "Lcom/newleaf/app/android/victor/common/vote/CloseVotePopup;", "vote_page", "Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;", "myVotes", "Lcom/newleaf/app/android/victor/common/vote/MyVotes;", "voted", "Lcom/newleaf/app/android/victor/common/vote/HistoryVoted;", "web_vote_task_info", "Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "module_name", "top", "Lcom/newleaf/app/android/victor/common/vote/PreviousWinsTopBean;", "result_popup", "Lcom/newleaf/app/android/victor/common/vote/PreviousWinsResultPop;", "task_vote_left", "<init>", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/newleaf/app/android/victor/common/vote/VoteWinnerBeanV2;Lcom/newleaf/app/android/victor/common/vote/VoteEpisodeBean;Ljava/lang/String;Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;ILcom/newleaf/app/android/victor/common/vote/CloseVotePopup;Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;Lcom/newleaf/app/android/victor/common/vote/MyVotes;Lcom/newleaf/app/android/victor/common/vote/HistoryVoted;Lcom/newleaf/app/android/victor/bean/ActivityInfo;Ljava/lang/String;Lcom/newleaf/app/android/victor/common/vote/PreviousWinsTopBean;Lcom/newleaf/app/android/victor/common/vote/PreviousWinsResultPop;I)V", "getError", "()I", "getExpired", "()Z", "getVote_id", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getCount_down", "()J", "getPreviousWins", "()Lcom/newleaf/app/android/victor/common/vote/VoteWinnerBeanV2;", "getCurrentRanking", "()Lcom/newleaf/app/android/victor/common/vote/VoteEpisodeBean;", "getRules", "getExpired_popup", "()Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "getVote_closed", "getClosed_popup", "()Lcom/newleaf/app/android/victor/common/vote/CloseVotePopup;", "getVote_page", "()Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;", "getMyVotes", "()Lcom/newleaf/app/android/victor/common/vote/MyVotes;", "getVoted", "()Lcom/newleaf/app/android/victor/common/vote/HistoryVoted;", "getWeb_vote_task_info", "()Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "getModule_name", "getTop", "()Lcom/newleaf/app/android/victor/common/vote/PreviousWinsTopBean;", "getResult_popup", "()Lcom/newleaf/app/android/victor/common/vote/PreviousWinsResultPop;", "getTask_vote_left", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteRankPageResp extends BaseBean {

    @Nullable
    private final CloseVotePopup closed_popup;
    private final long count_down;

    @Nullable
    private final VoteEpisodeBean currentRanking;
    private final int error;
    private final boolean expired;

    @Nullable
    private final VoteExpiredPopup expired_popup;

    @Nullable
    private final String module_name;

    @Nullable
    private final MyVotes myVotes;

    @Nullable
    private final VoteWinnerBeanV2 previousWins;

    @Nullable
    private final PreviousWinsResultPop result_popup;

    @Nullable
    private final String rules;

    @Nullable
    private final String subtitle;
    private final int task_vote_left;

    @Nullable
    private final String title;

    @Nullable
    private final PreviousWinsTopBean top;
    private final int vote_closed;

    @Nullable
    private final String vote_id;

    @Nullable
    private final BookVoteBean vote_page;

    @Nullable
    private final HistoryVoted voted;

    @Nullable
    private final ActivityInfo web_vote_task_info;

    public /* synthetic */ VoteRankPageResp(int i2, boolean z, String str, String str2, String str3, long j, VoteWinnerBeanV2 voteWinnerBeanV2, VoteEpisodeBean voteEpisodeBean, String str4, VoteExpiredPopup voteExpiredPopup, int i3, CloseVotePopup closeVotePopup, BookVoteBean bookVoteBean, MyVotes myVotes, HistoryVoted historyVoted, ActivityInfo activityInfo, String str5, PreviousWinsTopBean previousWinsTopBean, PreviousWinsResultPop previousWinsResultPop, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, z, str, str2, str3, j, voteWinnerBeanV2, voteEpisodeBean, str4, voteExpiredPopup, i3, closeVotePopup, bookVoteBean, myVotes, historyVoted, activityInfo, str5, (i5 & 131072) != 0 ? null : previousWinsTopBean, (i5 & 262144) != 0 ? null : previousWinsResultPop, i4);
    }

    public static /* synthetic */ VoteRankPageResp copy$default(VoteRankPageResp voteRankPageResp, int i2, boolean z, String str, String str2, String str3, long j, VoteWinnerBeanV2 voteWinnerBeanV2, VoteEpisodeBean voteEpisodeBean, String str4, VoteExpiredPopup voteExpiredPopup, int i3, CloseVotePopup closeVotePopup, BookVoteBean bookVoteBean, MyVotes myVotes, HistoryVoted historyVoted, ActivityInfo activityInfo, String str5, PreviousWinsTopBean previousWinsTopBean, PreviousWinsResultPop previousWinsResultPop, int i4, int i5, Object obj) {
        int i6;
        PreviousWinsResultPop previousWinsResultPop2;
        int i7 = (i5 & 1) != 0 ? voteRankPageResp.error : i2;
        boolean z2 = (i5 & 2) != 0 ? voteRankPageResp.expired : z;
        String str6 = (i5 & 4) != 0 ? voteRankPageResp.vote_id : str;
        String str7 = (i5 & 8) != 0 ? voteRankPageResp.title : str2;
        String str8 = (i5 & 16) != 0 ? voteRankPageResp.subtitle : str3;
        long j2 = (i5 & 32) != 0 ? voteRankPageResp.count_down : j;
        VoteWinnerBeanV2 voteWinnerBeanV3 = (i5 & 64) != 0 ? voteRankPageResp.previousWins : voteWinnerBeanV2;
        VoteEpisodeBean voteEpisodeBean2 = (i5 & 128) != 0 ? voteRankPageResp.currentRanking : voteEpisodeBean;
        String str9 = (i5 & 256) != 0 ? voteRankPageResp.rules : str4;
        VoteExpiredPopup voteExpiredPopup2 = (i5 & 512) != 0 ? voteRankPageResp.expired_popup : voteExpiredPopup;
        int i8 = (i5 & 1024) != 0 ? voteRankPageResp.vote_closed : i3;
        CloseVotePopup closeVotePopup2 = (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? voteRankPageResp.closed_popup : closeVotePopup;
        BookVoteBean bookVoteBean2 = (i5 & 4096) != 0 ? voteRankPageResp.vote_page : bookVoteBean;
        int i9 = i7;
        MyVotes myVotes2 = (i5 & 8192) != 0 ? voteRankPageResp.myVotes : myVotes;
        HistoryVoted historyVoted2 = (i5 & 16384) != 0 ? voteRankPageResp.voted : historyVoted;
        ActivityInfo activityInfo2 = (i5 & 32768) != 0 ? voteRankPageResp.web_vote_task_info : activityInfo;
        String str10 = (i5 & 65536) != 0 ? voteRankPageResp.module_name : str5;
        PreviousWinsTopBean previousWinsTopBean2 = (i5 & 131072) != 0 ? voteRankPageResp.top : previousWinsTopBean;
        PreviousWinsResultPop previousWinsResultPop3 = (i5 & 262144) != 0 ? voteRankPageResp.result_popup : previousWinsResultPop;
        if ((i5 & 524288) != 0) {
            previousWinsResultPop2 = previousWinsResultPop3;
            i6 = voteRankPageResp.task_vote_left;
        } else {
            i6 = i4;
            previousWinsResultPop2 = previousWinsResultPop3;
        }
        return voteRankPageResp.copy(i9, z2, str6, str7, str8, j2, voteWinnerBeanV3, voteEpisodeBean2, str9, voteExpiredPopup2, i8, closeVotePopup2, bookVoteBean2, myVotes2, historyVoted2, activityInfo2, str10, previousWinsTopBean2, previousWinsResultPop2, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getError() {
        return this.error;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final VoteExpiredPopup getExpired_popup() {
        return this.expired_popup;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getVote_closed() {
        return this.vote_closed;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CloseVotePopup getClosed_popup() {
        return this.closed_popup;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final BookVoteBean getVote_page() {
        return this.vote_page;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final MyVotes getMyVotes() {
        return this.myVotes;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final HistoryVoted getVoted() {
        return this.voted;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ActivityInfo getWeb_vote_task_info() {
        return this.web_vote_task_info;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getModule_name() {
        return this.module_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final PreviousWinsTopBean getTop() {
        return this.top;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final PreviousWinsResultPop getResult_popup() {
        return this.result_popup;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getTask_vote_left() {
        return this.task_vote_left;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCount_down() {
        return this.count_down;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VoteWinnerBeanV2 getPreviousWins() {
        return this.previousWins;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final VoteEpisodeBean getCurrentRanking() {
        return this.currentRanking;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRules() {
        return this.rules;
    }

    @NotNull
    public final VoteRankPageResp copy(int error, boolean expired, @Nullable String vote_id, @Nullable String title, @Nullable String subtitle, long count_down, @Nullable VoteWinnerBeanV2 previousWins, @Nullable VoteEpisodeBean currentRanking, @Nullable String rules, @Nullable VoteExpiredPopup expired_popup, int vote_closed, @Nullable CloseVotePopup closed_popup, @Nullable BookVoteBean vote_page, @Nullable MyVotes myVotes, @Nullable HistoryVoted voted, @Nullable ActivityInfo web_vote_task_info, @Nullable String module_name, @Nullable PreviousWinsTopBean top, @Nullable PreviousWinsResultPop result_popup, int task_vote_left) {
        return new VoteRankPageResp(error, expired, vote_id, title, subtitle, count_down, previousWins, currentRanking, rules, expired_popup, vote_closed, closed_popup, vote_page, myVotes, voted, web_vote_task_info, module_name, top, result_popup, task_vote_left);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteRankPageResp)) {
            return false;
        }
        VoteRankPageResp voteRankPageResp = (VoteRankPageResp) other;
        return this.error == voteRankPageResp.error && this.expired == voteRankPageResp.expired && Intrinsics.b(this.vote_id, voteRankPageResp.vote_id) && Intrinsics.b(this.title, voteRankPageResp.title) && Intrinsics.b(this.subtitle, voteRankPageResp.subtitle) && this.count_down == voteRankPageResp.count_down && Intrinsics.b(this.previousWins, voteRankPageResp.previousWins) && Intrinsics.b(this.currentRanking, voteRankPageResp.currentRanking) && Intrinsics.b(this.rules, voteRankPageResp.rules) && Intrinsics.b(this.expired_popup, voteRankPageResp.expired_popup) && this.vote_closed == voteRankPageResp.vote_closed && Intrinsics.b(this.closed_popup, voteRankPageResp.closed_popup) && Intrinsics.b(this.vote_page, voteRankPageResp.vote_page) && Intrinsics.b(this.myVotes, voteRankPageResp.myVotes) && Intrinsics.b(this.voted, voteRankPageResp.voted) && Intrinsics.b(this.web_vote_task_info, voteRankPageResp.web_vote_task_info) && Intrinsics.b(this.module_name, voteRankPageResp.module_name) && Intrinsics.b(this.top, voteRankPageResp.top) && Intrinsics.b(this.result_popup, voteRankPageResp.result_popup) && this.task_vote_left == voteRankPageResp.task_vote_left;
    }

    @Nullable
    public final CloseVotePopup getClosed_popup() {
        return this.closed_popup;
    }

    public final long getCount_down() {
        return this.count_down;
    }

    @Nullable
    public final VoteEpisodeBean getCurrentRanking() {
        return this.currentRanking;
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
    public final String getModule_name() {
        return this.module_name;
    }

    @Nullable
    public final MyVotes getMyVotes() {
        return this.myVotes;
    }

    @Nullable
    public final VoteWinnerBeanV2 getPreviousWins() {
        return this.previousWins;
    }

    @Nullable
    public final PreviousWinsResultPop getResult_popup() {
        return this.result_popup;
    }

    @Nullable
    public final String getRules() {
        return this.rules;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getTask_vote_left() {
        return this.task_vote_left;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final PreviousWinsTopBean getTop() {
        return this.top;
    }

    public final int getVote_closed() {
        return this.vote_closed;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    public final BookVoteBean getVote_page() {
        return this.vote_page;
    }

    @Nullable
    public final HistoryVoted getVoted() {
        return this.voted;
    }

    @Nullable
    public final ActivityInfo getWeb_vote_task_info() {
        return this.web_vote_task_info;
    }

    public int hashCode() {
        int iA = qub.a(Integer.hashCode(this.error) * 31, 31, this.expired);
        String str = this.vote_id;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iC = y02.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.count_down);
        VoteWinnerBeanV2 voteWinnerBeanV2 = this.previousWins;
        int iHashCode3 = (iC + (voteWinnerBeanV2 == null ? 0 : voteWinnerBeanV2.hashCode())) * 31;
        VoteEpisodeBean voteEpisodeBean = this.currentRanking;
        int iHashCode4 = (iHashCode3 + (voteEpisodeBean == null ? 0 : voteEpisodeBean.hashCode())) * 31;
        String str4 = this.rules;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        VoteExpiredPopup voteExpiredPopup = this.expired_popup;
        int iD = ij6.d(this.vote_closed, (iHashCode5 + (voteExpiredPopup == null ? 0 : voteExpiredPopup.hashCode())) * 31, 31);
        CloseVotePopup closeVotePopup = this.closed_popup;
        int iHashCode6 = (iD + (closeVotePopup == null ? 0 : closeVotePopup.hashCode())) * 31;
        BookVoteBean bookVoteBean = this.vote_page;
        int iHashCode7 = (iHashCode6 + (bookVoteBean == null ? 0 : bookVoteBean.hashCode())) * 31;
        MyVotes myVotes = this.myVotes;
        int iHashCode8 = (iHashCode7 + (myVotes == null ? 0 : myVotes.hashCode())) * 31;
        HistoryVoted historyVoted = this.voted;
        int iHashCode9 = (iHashCode8 + (historyVoted == null ? 0 : historyVoted.hashCode())) * 31;
        ActivityInfo activityInfo = this.web_vote_task_info;
        int iHashCode10 = (iHashCode9 + (activityInfo == null ? 0 : activityInfo.hashCode())) * 31;
        String str5 = this.module_name;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PreviousWinsTopBean previousWinsTopBean = this.top;
        int iHashCode12 = (iHashCode11 + (previousWinsTopBean == null ? 0 : previousWinsTopBean.hashCode())) * 31;
        PreviousWinsResultPop previousWinsResultPop = this.result_popup;
        return Integer.hashCode(this.task_vote_left) + ((iHashCode12 + (previousWinsResultPop != null ? previousWinsResultPop.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.error;
        boolean z = this.expired;
        String str = this.vote_id;
        String str2 = this.title;
        String str3 = this.subtitle;
        long j = this.count_down;
        VoteWinnerBeanV2 voteWinnerBeanV2 = this.previousWins;
        VoteEpisodeBean voteEpisodeBean = this.currentRanking;
        String str4 = this.rules;
        VoteExpiredPopup voteExpiredPopup = this.expired_popup;
        int i3 = this.vote_closed;
        CloseVotePopup closeVotePopup = this.closed_popup;
        BookVoteBean bookVoteBean = this.vote_page;
        MyVotes myVotes = this.myVotes;
        HistoryVoted historyVoted = this.voted;
        ActivityInfo activityInfo = this.web_vote_task_info;
        String str5 = this.module_name;
        PreviousWinsTopBean previousWinsTopBean = this.top;
        PreviousWinsResultPop previousWinsResultPop = this.result_popup;
        int i4 = this.task_vote_left;
        StringBuilder sb = new StringBuilder("VoteRankPageResp(error=");
        sb.append(i2);
        sb.append(", expired=");
        sb.append(z);
        sb.append(", vote_id=");
        dv9.x(sb, str, ", title=", str2, ", subtitle=");
        qub.y(sb, str3, ", count_down=", j);
        sb.append(", previousWins=");
        sb.append(voteWinnerBeanV2);
        sb.append(", currentRanking=");
        sb.append(voteEpisodeBean);
        sb.append(", rules=");
        sb.append(str4);
        sb.append(", expired_popup=");
        sb.append(voteExpiredPopup);
        sb.append(", vote_closed=");
        sb.append(i3);
        sb.append(", closed_popup=");
        sb.append(closeVotePopup);
        sb.append(", vote_page=");
        sb.append(bookVoteBean);
        sb.append(", myVotes=");
        sb.append(myVotes);
        sb.append(", voted=");
        sb.append(historyVoted);
        sb.append(", web_vote_task_info=");
        sb.append(activityInfo);
        sb.append(", module_name=");
        sb.append(str5);
        sb.append(", top=");
        sb.append(previousWinsTopBean);
        sb.append(", result_popup=");
        sb.append(previousWinsResultPop);
        sb.append(", task_vote_left=");
        sb.append(i4);
        sb.append(")");
        return sb.toString();
    }

    public VoteRankPageResp(int i2, boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3, long j, @Nullable VoteWinnerBeanV2 voteWinnerBeanV2, @Nullable VoteEpisodeBean voteEpisodeBean, @Nullable String str4, @Nullable VoteExpiredPopup voteExpiredPopup, int i3, @Nullable CloseVotePopup closeVotePopup, @Nullable BookVoteBean bookVoteBean, @Nullable MyVotes myVotes, @Nullable HistoryVoted historyVoted, @Nullable ActivityInfo activityInfo, @Nullable String str5, @Nullable PreviousWinsTopBean previousWinsTopBean, @Nullable PreviousWinsResultPop previousWinsResultPop, int i4) {
        this.error = i2;
        this.expired = z;
        this.vote_id = str;
        this.title = str2;
        this.subtitle = str3;
        this.count_down = j;
        this.previousWins = voteWinnerBeanV2;
        this.currentRanking = voteEpisodeBean;
        this.rules = str4;
        this.expired_popup = voteExpiredPopup;
        this.vote_closed = i3;
        this.closed_popup = closeVotePopup;
        this.vote_page = bookVoteBean;
        this.myVotes = myVotes;
        this.voted = historyVoted;
        this.web_vote_task_info = activityInfo;
        this.module_name = str5;
        this.top = previousWinsTopBean;
        this.result_popup = previousWinsResultPop;
        this.task_vote_left = i4;
    }
}
