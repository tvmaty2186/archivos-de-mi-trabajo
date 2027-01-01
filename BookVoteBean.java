package com.newleaf.app.android.victor.common.vote;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bJ\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001c\u001a\u00020\n\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0006\u0010!\u001a\u00020\n\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\n¢\u0006\u0004\b'\u0010(J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0007HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010V\u001a\u00020\nHÆ\u0003J\u0011\u0010W\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\t\u0010d\u001a\u00020\nHÆ\u0003J\t\u0010e\u001a\u00020\u001eHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010 HÆ\u0003J\t\u0010g\u001a\u00020\nHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010$HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\nHÆ\u0003JÅ\u0002\u0010l\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\nHÆ\u0001J\u0014\u0010m\u001a\u00020\u001e2\b\u0010n\u001a\u0004\u0018\u00010oHÖ\u0083\u0004J\n\u0010p\u001a\u00020\nHÖ\u0081\u0004J\n\u0010q\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010*R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010*R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010*R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u001c\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bB\u00101R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010!\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bG\u00101R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010*\"\u0004\bI\u0010JR\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010*R\u0011\u0010&\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bP\u00101¨\u0006r"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "activity_id", "", "title", "subtitle", "count_down", "", "book_pic", "daily_left", "", "recommend", "", "Lcom/newleaf/app/android/victor/common/vote/VoteCommend;", "guide_gems_title", "guide_gems_subtitle", "guide_subscribe_title", "guide_subscribe_subtitle", "share_url", "share_text", "ranking", "Lcom/newleaf/app/android/victor/common/vote/VoteBar;", "number_votes", "vote_lead", "t_book_id", "book_id", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "book_type", "expired", "", "expired_popup", "Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "online_status", "vote_id", "web_vote_task_info", "Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "module_name", "task_vote_left", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/common/vote/VoteBar;Lcom/newleaf/app/android/victor/common/vote/VoteBar;Lcom/newleaf/app/android/victor/common/vote/VoteBar;Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/StartPlay;IZLcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;ILjava/lang/String;Lcom/newleaf/app/android/victor/bean/ActivityInfo;Ljava/lang/String;I)V", "getActivity_id", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getCount_down", "()J", "getBook_pic", "getDaily_left", "()I", "getRecommend", "()Ljava/util/List;", "getGuide_gems_title", "getGuide_gems_subtitle", "getGuide_subscribe_title", "getGuide_subscribe_subtitle", "getShare_url", "getShare_text", "getRanking", "()Lcom/newleaf/app/android/victor/common/vote/VoteBar;", "getNumber_votes", "getVote_lead", "getT_book_id", "getBook_id", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "getBook_type", "getExpired", "()Z", "getExpired_popup", "()Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "getOnline_status", "getVote_id", "setVote_id", "(Ljava/lang/String;)V", "getWeb_vote_task_info", "()Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "setWeb_vote_task_info", "(Lcom/newleaf/app/android/victor/bean/ActivityInfo;)V", "getModule_name", "getTask_vote_left", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookVoteBean extends BaseBean {

    @Nullable
    private final String activity_id;

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;
    private final int book_type;
    private final long count_down;
    private final int daily_left;
    private final boolean expired;

    @Nullable
    private final VoteExpiredPopup expired_popup;

    @Nullable
    private final String guide_gems_subtitle;

    @Nullable
    private final String guide_gems_title;

    @Nullable
    private final String guide_subscribe_subtitle;

    @Nullable
    private final String guide_subscribe_title;

    @NotNull
    private final String module_name;

    @Nullable
    private final VoteBar number_votes;
    private final int online_status;

    @Nullable
    private final VoteBar ranking;

    @Nullable
    private final List<VoteCommend> recommend;

    @Nullable
    private final String share_text;

    @Nullable
    private final String share_url;

    @Nullable
    private final StartPlay start_play;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String t_book_id;
    private final int task_vote_left;

    @Nullable
    private final String title;

    @Nullable
    private String vote_id;

    @Nullable
    private final VoteBar vote_lead;

    @Nullable
    private ActivityInfo web_vote_task_info;

    public BookVoteBean(@Nullable String str, @Nullable String str2, @Nullable String str3, long j, @Nullable String str4, int i2, @Nullable List<VoteCommend> list, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable VoteBar voteBar, @Nullable VoteBar voteBar2, @Nullable VoteBar voteBar3, @Nullable String str11, @Nullable String str12, @Nullable StartPlay startPlay, int i3, boolean z, @Nullable VoteExpiredPopup voteExpiredPopup, int i4, @Nullable String str13, @Nullable ActivityInfo activityInfo, @NotNull String str14, int i5) {
        str14.getClass();
        this.activity_id = str;
        this.title = str2;
        this.subtitle = str3;
        this.count_down = j;
        this.book_pic = str4;
        this.daily_left = i2;
        this.recommend = list;
        this.guide_gems_title = str5;
        this.guide_gems_subtitle = str6;
        this.guide_subscribe_title = str7;
        this.guide_subscribe_subtitle = str8;
        this.share_url = str9;
        this.share_text = str10;
        this.ranking = voteBar;
        this.number_votes = voteBar2;
        this.vote_lead = voteBar3;
        this.t_book_id = str11;
        this.book_id = str12;
        this.start_play = startPlay;
        this.book_type = i3;
        this.expired = z;
        this.expired_popup = voteExpiredPopup;
        this.online_status = i4;
        this.vote_id = str13;
        this.web_vote_task_info = activityInfo;
        this.module_name = str14;
        this.task_vote_left = i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookVoteBean copy$default(BookVoteBean bookVoteBean, String str, String str2, String str3, long j, String str4, int i2, List list, String str5, String str6, String str7, String str8, String str9, String str10, VoteBar voteBar, VoteBar voteBar2, VoteBar voteBar3, String str11, String str12, StartPlay startPlay, int i3, boolean z, VoteExpiredPopup voteExpiredPopup, int i4, String str13, ActivityInfo activityInfo, String str14, int i5, int i6, Object obj) {
        int i7;
        String str15;
        String str16 = (i6 & 1) != 0 ? bookVoteBean.activity_id : str;
        String str17 = (i6 & 2) != 0 ? bookVoteBean.title : str2;
        String str18 = (i6 & 4) != 0 ? bookVoteBean.subtitle : str3;
        long j2 = (i6 & 8) != 0 ? bookVoteBean.count_down : j;
        String str19 = (i6 & 16) != 0 ? bookVoteBean.book_pic : str4;
        int i8 = (i6 & 32) != 0 ? bookVoteBean.daily_left : i2;
        List list2 = (i6 & 64) != 0 ? bookVoteBean.recommend : list;
        String str20 = (i6 & 128) != 0 ? bookVoteBean.guide_gems_title : str5;
        String str21 = (i6 & 256) != 0 ? bookVoteBean.guide_gems_subtitle : str6;
        String str22 = (i6 & 512) != 0 ? bookVoteBean.guide_subscribe_title : str7;
        String str23 = (i6 & 1024) != 0 ? bookVoteBean.guide_subscribe_subtitle : str8;
        String str24 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? bookVoteBean.share_url : str9;
        String str25 = (i6 & 4096) != 0 ? bookVoteBean.share_text : str10;
        String str26 = str16;
        VoteBar voteBar4 = (i6 & 8192) != 0 ? bookVoteBean.ranking : voteBar;
        VoteBar voteBar5 = (i6 & 16384) != 0 ? bookVoteBean.number_votes : voteBar2;
        VoteBar voteBar6 = (i6 & 32768) != 0 ? bookVoteBean.vote_lead : voteBar3;
        String str27 = (i6 & 65536) != 0 ? bookVoteBean.t_book_id : str11;
        String str28 = (i6 & 131072) != 0 ? bookVoteBean.book_id : str12;
        StartPlay startPlay2 = (i6 & 262144) != 0 ? bookVoteBean.start_play : startPlay;
        int i9 = (i6 & 524288) != 0 ? bookVoteBean.book_type : i3;
        boolean z2 = (i6 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? bookVoteBean.expired : z;
        VoteExpiredPopup voteExpiredPopup2 = (i6 & 2097152) != 0 ? bookVoteBean.expired_popup : voteExpiredPopup;
        int i10 = (i6 & 4194304) != 0 ? bookVoteBean.online_status : i4;
        String str29 = (i6 & 8388608) != 0 ? bookVoteBean.vote_id : str13;
        ActivityInfo activityInfo2 = (i6 & 16777216) != 0 ? bookVoteBean.web_vote_task_info : activityInfo;
        String str30 = (i6 & 33554432) != 0 ? bookVoteBean.module_name : str14;
        if ((i6 & 67108864) != 0) {
            str15 = str30;
            i7 = bookVoteBean.task_vote_left;
        } else {
            i7 = i5;
            str15 = str30;
        }
        return bookVoteBean.copy(str26, str17, str18, j2, str19, i8, list2, str20, str21, str22, str23, str24, str25, voteBar4, voteBar5, voteBar6, str27, str28, startPlay2, i9, z2, voteExpiredPopup2, i10, str29, activityInfo2, str15, i7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGuide_subscribe_title() {
        return this.guide_subscribe_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getGuide_subscribe_subtitle() {
        return this.guide_subscribe_subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getShare_url() {
        return this.share_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getShare_text() {
        return this.share_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final VoteBar getRanking() {
        return this.ranking;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final VoteBar getNumber_votes() {
        return this.number_votes;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final VoteBar getVote_lead() {
        return this.vote_lead;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final VoteExpiredPopup getExpired_popup() {
        return this.expired_popup;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getOnline_status() {
        return this.online_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final ActivityInfo getWeb_vote_task_info() {
        return this.web_vote_task_info;
    }

    @NotNull
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getModule_name() {
        return this.module_name;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getTask_vote_left() {
        return this.task_vote_left;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCount_down() {
        return this.count_down;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDaily_left() {
        return this.daily_left;
    }

    @Nullable
    public final List<VoteCommend> component7() {
        return this.recommend;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGuide_gems_title() {
        return this.guide_gems_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGuide_gems_subtitle() {
        return this.guide_gems_subtitle;
    }

    @NotNull
    public final BookVoteBean copy(@Nullable String activity_id, @Nullable String title, @Nullable String subtitle, long count_down, @Nullable String book_pic, int daily_left, @Nullable List<VoteCommend> recommend, @Nullable String guide_gems_title, @Nullable String guide_gems_subtitle, @Nullable String guide_subscribe_title, @Nullable String guide_subscribe_subtitle, @Nullable String share_url, @Nullable String share_text, @Nullable VoteBar ranking, @Nullable VoteBar number_votes, @Nullable VoteBar vote_lead, @Nullable String t_book_id, @Nullable String book_id, @Nullable StartPlay start_play, int book_type, boolean expired, @Nullable VoteExpiredPopup expired_popup, int online_status, @Nullable String vote_id, @Nullable ActivityInfo web_vote_task_info, @NotNull String module_name, int task_vote_left) {
        module_name.getClass();
        return new BookVoteBean(activity_id, title, subtitle, count_down, book_pic, daily_left, recommend, guide_gems_title, guide_gems_subtitle, guide_subscribe_title, guide_subscribe_subtitle, share_url, share_text, ranking, number_votes, vote_lead, t_book_id, book_id, start_play, book_type, expired, expired_popup, online_status, vote_id, web_vote_task_info, module_name, task_vote_left);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookVoteBean)) {
            return false;
        }
        BookVoteBean bookVoteBean = (BookVoteBean) other;
        return Intrinsics.b(this.activity_id, bookVoteBean.activity_id) && Intrinsics.b(this.title, bookVoteBean.title) && Intrinsics.b(this.subtitle, bookVoteBean.subtitle) && this.count_down == bookVoteBean.count_down && Intrinsics.b(this.book_pic, bookVoteBean.book_pic) && this.daily_left == bookVoteBean.daily_left && Intrinsics.b(this.recommend, bookVoteBean.recommend) && Intrinsics.b(this.guide_gems_title, bookVoteBean.guide_gems_title) && Intrinsics.b(this.guide_gems_subtitle, bookVoteBean.guide_gems_subtitle) && Intrinsics.b(this.guide_subscribe_title, bookVoteBean.guide_subscribe_title) && Intrinsics.b(this.guide_subscribe_subtitle, bookVoteBean.guide_subscribe_subtitle) && Intrinsics.b(this.share_url, bookVoteBean.share_url) && Intrinsics.b(this.share_text, bookVoteBean.share_text) && Intrinsics.b(this.ranking, bookVoteBean.ranking) && Intrinsics.b(this.number_votes, bookVoteBean.number_votes) && Intrinsics.b(this.vote_lead, bookVoteBean.vote_lead) && Intrinsics.b(this.t_book_id, bookVoteBean.t_book_id) && Intrinsics.b(this.book_id, bookVoteBean.book_id) && Intrinsics.b(this.start_play, bookVoteBean.start_play) && this.book_type == bookVoteBean.book_type && this.expired == bookVoteBean.expired && Intrinsics.b(this.expired_popup, bookVoteBean.expired_popup) && this.online_status == bookVoteBean.online_status && Intrinsics.b(this.vote_id, bookVoteBean.vote_id) && Intrinsics.b(this.web_vote_task_info, bookVoteBean.web_vote_task_info) && Intrinsics.b(this.module_name, bookVoteBean.module_name) && this.task_vote_left == bookVoteBean.task_vote_left;
    }

    @Nullable
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final String getBook_pic() {
        return this.book_pic;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public final long getCount_down() {
        return this.count_down;
    }

    public final int getDaily_left() {
        return this.daily_left;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    @Nullable
    public final VoteExpiredPopup getExpired_popup() {
        return this.expired_popup;
    }

    @Nullable
    public final String getGuide_gems_subtitle() {
        return this.guide_gems_subtitle;
    }

    @Nullable
    public final String getGuide_gems_title() {
        return this.guide_gems_title;
    }

    @Nullable
    public final String getGuide_subscribe_subtitle() {
        return this.guide_subscribe_subtitle;
    }

    @Nullable
    public final String getGuide_subscribe_title() {
        return this.guide_subscribe_title;
    }

    @NotNull
    public final String getModule_name() {
        return this.module_name;
    }

    @Nullable
    public final VoteBar getNumber_votes() {
        return this.number_votes;
    }

    public final int getOnline_status() {
        return this.online_status;
    }

    @Nullable
    public final VoteBar getRanking() {
        return this.ranking;
    }

    @Nullable
    public final List<VoteCommend> getRecommend() {
        return this.recommend;
    }

    @Nullable
    public final String getShare_text() {
        return this.share_text;
    }

    @Nullable
    public final String getShare_url() {
        return this.share_url;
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

    public final int getTask_vote_left() {
        return this.task_vote_left;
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
    public final VoteBar getVote_lead() {
        return this.vote_lead;
    }

    @Nullable
    public final ActivityInfo getWeb_vote_task_info() {
        return this.web_vote_task_info;
    }

    public int hashCode() {
        String str = this.activity_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iC = y02.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.count_down);
        String str4 = this.book_pic;
        int iD = ij6.d(this.daily_left, (iC + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        List<VoteCommend> list = this.recommend;
        int iHashCode3 = (iD + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.guide_gems_title;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.guide_gems_subtitle;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.guide_subscribe_title;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.guide_subscribe_subtitle;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.share_url;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.share_text;
        int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        VoteBar voteBar = this.ranking;
        int iHashCode10 = (iHashCode9 + (voteBar == null ? 0 : voteBar.hashCode())) * 31;
        VoteBar voteBar2 = this.number_votes;
        int iHashCode11 = (iHashCode10 + (voteBar2 == null ? 0 : voteBar2.hashCode())) * 31;
        VoteBar voteBar3 = this.vote_lead;
        int iHashCode12 = (iHashCode11 + (voteBar3 == null ? 0 : voteBar3.hashCode())) * 31;
        String str11 = this.t_book_id;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.book_id;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        StartPlay startPlay = this.start_play;
        int iA = qub.a(ij6.d(this.book_type, (iHashCode14 + (startPlay == null ? 0 : startPlay.hashCode())) * 31, 31), 31, this.expired);
        VoteExpiredPopup voteExpiredPopup = this.expired_popup;
        int iD2 = ij6.d(this.online_status, (iA + (voteExpiredPopup == null ? 0 : voteExpiredPopup.hashCode())) * 31, 31);
        String str13 = this.vote_id;
        int iHashCode15 = (iD2 + (str13 == null ? 0 : str13.hashCode())) * 31;
        ActivityInfo activityInfo = this.web_vote_task_info;
        return Integer.hashCode(this.task_vote_left) + y02.d((iHashCode15 + (activityInfo != null ? activityInfo.hashCode() : 0)) * 31, 31, this.module_name);
    }

    public final void setVote_id(@Nullable String str) {
        this.vote_id = str;
    }

    public final void setWeb_vote_task_info(@Nullable ActivityInfo activityInfo) {
        this.web_vote_task_info = activityInfo;
    }

    @NotNull
    public String toString() {
        String str = this.activity_id;
        String str2 = this.title;
        String str3 = this.subtitle;
        long j = this.count_down;
        String str4 = this.book_pic;
        int i2 = this.daily_left;
        List<VoteCommend> list = this.recommend;
        String str5 = this.guide_gems_title;
        String str6 = this.guide_gems_subtitle;
        String str7 = this.guide_subscribe_title;
        String str8 = this.guide_subscribe_subtitle;
        String str9 = this.share_url;
        String str10 = this.share_text;
        VoteBar voteBar = this.ranking;
        VoteBar voteBar2 = this.number_votes;
        VoteBar voteBar3 = this.vote_lead;
        String str11 = this.t_book_id;
        String str12 = this.book_id;
        StartPlay startPlay = this.start_play;
        int i3 = this.book_type;
        boolean z = this.expired;
        VoteExpiredPopup voteExpiredPopup = this.expired_popup;
        int i4 = this.online_status;
        String str13 = this.vote_id;
        ActivityInfo activityInfo = this.web_vote_task_info;
        String str14 = this.module_name;
        int i5 = this.task_vote_left;
        StringBuilder sbO = dv9.o("BookVoteBean(activity_id=", str, ", title=", str2, ", subtitle=");
        qub.y(sbO, str3, ", count_down=", j);
        do3.p(i2, ", book_pic=", str4, ", daily_left=", sbO);
        sbO.append(", recommend=");
        sbO.append(list);
        sbO.append(", guide_gems_title=");
        sbO.append(str5);
        dv9.x(sbO, ", guide_gems_subtitle=", str6, ", guide_subscribe_title=", str7);
        dv9.x(sbO, ", guide_subscribe_subtitle=", str8, ", share_url=", str9);
        sbO.append(", share_text=");
        sbO.append(str10);
        sbO.append(", ranking=");
        sbO.append(voteBar);
        sbO.append(", number_votes=");
        sbO.append(voteBar2);
        sbO.append(", vote_lead=");
        sbO.append(voteBar3);
        dv9.x(sbO, ", t_book_id=", str11, ", book_id=", str12);
        sbO.append(", start_play=");
        sbO.append(startPlay);
        sbO.append(", book_type=");
        sbO.append(i3);
        sbO.append(", expired=");
        sbO.append(z);
        sbO.append(", expired_popup=");
        sbO.append(voteExpiredPopup);
        v10.r(i4, ", online_status=", ", vote_id=", str13, sbO);
        sbO.append(", web_vote_task_info=");
        sbO.append(activityInfo);
        sbO.append(", module_name=");
        sbO.append(str14);
        return v10.i(sbO, ", task_vote_left=", i5, ")");
    }
}
