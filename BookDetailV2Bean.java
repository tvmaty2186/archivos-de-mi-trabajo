package com.newleaf.app.android.victor.player.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.CanStatisticsWatchTask;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.player.statistics.StatisticsBean;
import defpackage.k5c;
import defpackage.kn4;
import defpackage.qub;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BË\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b*\u0010&J\u0012\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010&J\u0012\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b.\u0010,J\u0012\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b/\u00100J\u0018\u00101\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u0010&J\u0012\u00102\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b?\u0010@Jà\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\bC\u0010>J\u0010\u0010D\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\bD\u0010@J\u001a\u0010H\u001a\u00020G2\b\u0010F\u001a\u0004\u0018\u00010EHÖ\u0003¢\u0006\u0004\bH\u0010IR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010J\u001a\u0004\bK\u0010$\"\u0004\bL\u0010MR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010N\u001a\u0004\bO\u0010)\"\u0004\bP\u0010QR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010R\u001a\u0004\bS\u0010&\"\u0004\bT\u0010UR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010V\u001a\u0004\bW\u0010,R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010R\u001a\u0004\bX\u0010&R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010V\u001a\u0004\bY\u0010,R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010Z\u001a\u0004\b[\u00100R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010R\u001a\u0004\b\\\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010]\u001a\u0004\b^\u00103R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010]\u001a\u0004\b_\u00103R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010`\u001a\u0004\ba\u00106R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010b\u001a\u0004\bc\u00108R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010d\u001a\u0004\be\u0010:R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010f\u001a\u0004\bg\u0010<R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010h\u001a\u0004\bi\u0010>R\u0017\u0010 \u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b \u0010j\u001a\u0004\bk\u0010@¨\u0006l"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/BookDetailV2Bean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lkn4;", "Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;", "retBook", "Lcom/newleaf/app/android/victor/player/bean/CatalogList;", "chapterList", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "recommend", "Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;", "ad_vip", "Lcom/newleaf/app/android/victor/bean/CanStatisticsWatchTask;", "watchVideoCheckList", "adChapterFreeConfig", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;", "series", "Lcom/newleaf/app/android/victor/player/bean/BookDetailRelatedBooks;", "book_related", "", "deeplinkOpt395", "ad_free_status", "Lcom/newleaf/app/android/victor/player/statistics/StatisticsBean;", "playStatistics", "Lcom/newleaf/app/android/victor/player/bean/PlayerPlaylistInfo;", "playlistInfo", "Lcom/newleaf/app/android/victor/player/bean/InsertAdStrategyList;", "insert_ad_strategy_list", "Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;", "ad_strategy_report_info", "", "tv_guidance_link", "tv_guidance_reward", "<init>", "(Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;Lcom/newleaf/app/android/victor/player/bean/CatalogList;Ljava/util/List;Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;Ljava/util/List;Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/player/statistics/StatisticsBean;Lcom/newleaf/app/android/victor/player/bean/PlayerPlaylistInfo;Lcom/newleaf/app/android/victor/player/bean/InsertAdStrategyList;Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;Ljava/lang/String;I)V", "getBookDetail", "()Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;", "getRecommendBooks", "()Ljava/util/List;", "component1", "component2", "()Lcom/newleaf/app/android/victor/player/bean/CatalogList;", "component3", "component4", "()Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;", "component5", "component6", "component7", "()Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;", "component8", "component9", "()Ljava/lang/Integer;", "component10", "component11", "()Lcom/newleaf/app/android/victor/player/statistics/StatisticsBean;", "component12", "()Lcom/newleaf/app/android/victor/player/bean/PlayerPlaylistInfo;", "component13", "()Lcom/newleaf/app/android/victor/player/bean/InsertAdStrategyList;", "component14", "()Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;", "component15", "()Ljava/lang/String;", "component16", "()I", "copy", "(Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;Lcom/newleaf/app/android/victor/player/bean/CatalogList;Ljava/util/List;Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;Ljava/util/List;Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/player/statistics/StatisticsBean;Lcom/newleaf/app/android/victor/player/bean/PlayerPlaylistInfo;Lcom/newleaf/app/android/victor/player/bean/InsertAdStrategyList;Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;Ljava/lang/String;I)Lcom/newleaf/app/android/victor/player/bean/BookDetailV2Bean;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;", "getRetBook", "setRetBook", "(Lcom/newleaf/app/android/victor/player/bean/PlayletEntity;)V", "Lcom/newleaf/app/android/victor/player/bean/CatalogList;", "getChapterList", "setChapterList", "(Lcom/newleaf/app/android/victor/player/bean/CatalogList;)V", "Ljava/util/List;", "getRecommend", "setRecommend", "(Ljava/util/List;)V", "Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;", "getAd_vip", "getWatchVideoCheckList", "getAdChapterFreeConfig", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeries;", "getSeries", "getBook_related", "Ljava/lang/Integer;", "getDeeplinkOpt395", "getAd_free_status", "Lcom/newleaf/app/android/victor/player/statistics/StatisticsBean;", "getPlayStatistics", "Lcom/newleaf/app/android/victor/player/bean/PlayerPlaylistInfo;", "getPlaylistInfo", "Lcom/newleaf/app/android/victor/player/bean/InsertAdStrategyList;", "getInsert_ad_strategy_list", "Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;", "getAd_strategy_report_info", "Ljava/lang/String;", "getTv_guidance_link", "I", "getTv_guidance_reward", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookDetailV2Bean extends BaseBean implements kn4 {

    @SerializedName("ad_chapter_free")
    @Nullable
    private final AdChapterFreeConfig adChapterFreeConfig;

    @Nullable
    private final Integer ad_free_status;

    @Nullable
    private final AdStrategyReportInfo ad_strategy_report_info;

    @Nullable
    private final AdChapterFreeConfig ad_vip;

    @Nullable
    private final List<BookDetailRelatedBooks> book_related;

    @Nullable
    private CatalogList chapterList;

    @SerializedName("deeplink_opt_395")
    @Nullable
    private final Integer deeplinkOpt395;

    @Nullable
    private final InsertAdStrategyList insert_ad_strategy_list;

    @SerializedName("watch_reward_report")
    @Nullable
    private final StatisticsBean playStatistics;

    @SerializedName("playlist_info")
    @Nullable
    private final PlayerPlaylistInfo playlistInfo;

    @Nullable
    private List<HallBookBean> recommend;

    @Nullable
    private PlayletEntity retBook;

    @Nullable
    private final BookDetailSeries series;

    @Nullable
    private final String tv_guidance_link;
    private final int tv_guidance_reward;

    @SerializedName("watch_video_check_list")
    @Nullable
    private final List<CanStatisticsWatchTask> watchVideoCheckList;

    public /* synthetic */ BookDetailV2Bean(PlayletEntity playletEntity, CatalogList catalogList, List list, AdChapterFreeConfig adChapterFreeConfig, List list2, AdChapterFreeConfig adChapterFreeConfig2, BookDetailSeries bookDetailSeries, List list3, Integer num, Integer num2, StatisticsBean statisticsBean, PlayerPlaylistInfo playerPlaylistInfo, InsertAdStrategyList insertAdStrategyList, AdStrategyReportInfo adStrategyReportInfo, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(playletEntity, catalogList, list, adChapterFreeConfig, list2, adChapterFreeConfig2, (i3 & 64) != 0 ? null : bookDetailSeries, (i3 & 128) != 0 ? null : list3, (i3 & 256) != 0 ? null : num, (i3 & 512) != 0 ? null : num2, (i3 & 1024) != 0 ? null : statisticsBean, (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : playerPlaylistInfo, (i3 & 4096) != 0 ? null : insertAdStrategyList, (i3 & 8192) != 0 ? null : adStrategyReportInfo, (i3 & 16384) != 0 ? null : str, (i3 & 32768) != 0 ? 0 : i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlayletEntity getRetBook() {
        return this.retBook;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getAd_free_status() {
        return this.ad_free_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final StatisticsBean getPlayStatistics() {
        return this.playStatistics;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PlayerPlaylistInfo getPlaylistInfo() {
        return this.playlistInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final InsertAdStrategyList getInsert_ad_strategy_list() {
        return this.insert_ad_strategy_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final AdStrategyReportInfo getAd_strategy_report_info() {
        return this.ad_strategy_report_info;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTv_guidance_link() {
        return this.tv_guidance_link;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getTv_guidance_reward() {
        return this.tv_guidance_reward;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CatalogList getChapterList() {
        return this.chapterList;
    }

    @Nullable
    public final List<HallBookBean> component3() {
        return this.recommend;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AdChapterFreeConfig getAd_vip() {
        return this.ad_vip;
    }

    @Nullable
    public final List<CanStatisticsWatchTask> component5() {
        return this.watchVideoCheckList;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AdChapterFreeConfig getAdChapterFreeConfig() {
        return this.adChapterFreeConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BookDetailSeries getSeries() {
        return this.series;
    }

    @Nullable
    public final List<BookDetailRelatedBooks> component8() {
        return this.book_related;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getDeeplinkOpt395() {
        return this.deeplinkOpt395;
    }

    @NotNull
    public final BookDetailV2Bean copy(@Nullable PlayletEntity retBook, @Nullable CatalogList chapterList, @Nullable List<HallBookBean> recommend, @Nullable AdChapterFreeConfig ad_vip, @Nullable List<CanStatisticsWatchTask> watchVideoCheckList, @Nullable AdChapterFreeConfig adChapterFreeConfig, @Nullable BookDetailSeries series, @Nullable List<BookDetailRelatedBooks> book_related, @Nullable Integer deeplinkOpt395, @Nullable Integer ad_free_status, @Nullable StatisticsBean playStatistics, @Nullable PlayerPlaylistInfo playlistInfo, @Nullable InsertAdStrategyList insert_ad_strategy_list, @Nullable AdStrategyReportInfo ad_strategy_report_info, @Nullable String tv_guidance_link, int tv_guidance_reward) {
        return new BookDetailV2Bean(retBook, chapterList, recommend, ad_vip, watchVideoCheckList, adChapterFreeConfig, series, book_related, deeplinkOpt395, ad_free_status, playStatistics, playlistInfo, insert_ad_strategy_list, ad_strategy_report_info, tv_guidance_link, tv_guidance_reward);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookDetailV2Bean)) {
            return false;
        }
        BookDetailV2Bean bookDetailV2Bean = (BookDetailV2Bean) other;
        return Intrinsics.b(this.retBook, bookDetailV2Bean.retBook) && Intrinsics.b(this.chapterList, bookDetailV2Bean.chapterList) && Intrinsics.b(this.recommend, bookDetailV2Bean.recommend) && Intrinsics.b(this.ad_vip, bookDetailV2Bean.ad_vip) && Intrinsics.b(this.watchVideoCheckList, bookDetailV2Bean.watchVideoCheckList) && Intrinsics.b(this.adChapterFreeConfig, bookDetailV2Bean.adChapterFreeConfig) && Intrinsics.b(this.series, bookDetailV2Bean.series) && Intrinsics.b(this.book_related, bookDetailV2Bean.book_related) && Intrinsics.b(this.deeplinkOpt395, bookDetailV2Bean.deeplinkOpt395) && Intrinsics.b(this.ad_free_status, bookDetailV2Bean.ad_free_status) && Intrinsics.b(this.playStatistics, bookDetailV2Bean.playStatistics) && Intrinsics.b(this.playlistInfo, bookDetailV2Bean.playlistInfo) && Intrinsics.b(this.insert_ad_strategy_list, bookDetailV2Bean.insert_ad_strategy_list) && Intrinsics.b(this.ad_strategy_report_info, bookDetailV2Bean.ad_strategy_report_info) && Intrinsics.b(this.tv_guidance_link, bookDetailV2Bean.tv_guidance_link) && this.tv_guidance_reward == bookDetailV2Bean.tv_guidance_reward;
    }

    @Nullable
    public final AdChapterFreeConfig getAdChapterFreeConfig() {
        return this.adChapterFreeConfig;
    }

    @Nullable
    public final Integer getAd_free_status() {
        return this.ad_free_status;
    }

    @Nullable
    public final AdStrategyReportInfo getAd_strategy_report_info() {
        return this.ad_strategy_report_info;
    }

    @Nullable
    public final AdChapterFreeConfig getAd_vip() {
        return this.ad_vip;
    }

    @Nullable
    public final List<BookDetailRelatedBooks> getBook_related() {
        return this.book_related;
    }

    @Nullable
    public final CatalogList getChapterList() {
        return this.chapterList;
    }

    @Nullable
    public final Integer getDeeplinkOpt395() {
        return this.deeplinkOpt395;
    }

    @Nullable
    public final InsertAdStrategyList getInsert_ad_strategy_list() {
        return this.insert_ad_strategy_list;
    }

    @Nullable
    public final StatisticsBean getPlayStatistics() {
        return this.playStatistics;
    }

    @Nullable
    public final PlayerPlaylistInfo getPlaylistInfo() {
        return this.playlistInfo;
    }

    @Nullable
    public final List<HallBookBean> getRecommend() {
        return this.recommend;
    }

    @Override // defpackage.kn4
    @Nullable
    public List<HallBookBean> getRecommendBooks() {
        return this.recommend;
    }

    @Nullable
    public final PlayletEntity getRetBook() {
        return this.retBook;
    }

    @Nullable
    public final BookDetailSeries getSeries() {
        return this.series;
    }

    @Nullable
    public final String getTv_guidance_link() {
        return this.tv_guidance_link;
    }

    public final int getTv_guidance_reward() {
        return this.tv_guidance_reward;
    }

    @Nullable
    public final List<CanStatisticsWatchTask> getWatchVideoCheckList() {
        return this.watchVideoCheckList;
    }

    public int hashCode() {
        PlayletEntity playletEntity = this.retBook;
        int iHashCode = (playletEntity == null ? 0 : playletEntity.hashCode()) * 31;
        CatalogList catalogList = this.chapterList;
        int iHashCode2 = (iHashCode + (catalogList == null ? 0 : catalogList.hashCode())) * 31;
        List<HallBookBean> list = this.recommend;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        AdChapterFreeConfig adChapterFreeConfig = this.ad_vip;
        int iHashCode4 = (iHashCode3 + (adChapterFreeConfig == null ? 0 : adChapterFreeConfig.hashCode())) * 31;
        List<CanStatisticsWatchTask> list2 = this.watchVideoCheckList;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        AdChapterFreeConfig adChapterFreeConfig2 = this.adChapterFreeConfig;
        int iHashCode6 = (iHashCode5 + (adChapterFreeConfig2 == null ? 0 : adChapterFreeConfig2.hashCode())) * 31;
        BookDetailSeries bookDetailSeries = this.series;
        int iHashCode7 = (iHashCode6 + (bookDetailSeries == null ? 0 : bookDetailSeries.hashCode())) * 31;
        List<BookDetailRelatedBooks> list3 = this.book_related;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.deeplinkOpt395;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.ad_free_status;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        StatisticsBean statisticsBean = this.playStatistics;
        int iHashCode11 = (iHashCode10 + (statisticsBean == null ? 0 : statisticsBean.hashCode())) * 31;
        PlayerPlaylistInfo playerPlaylistInfo = this.playlistInfo;
        int iHashCode12 = (iHashCode11 + (playerPlaylistInfo == null ? 0 : playerPlaylistInfo.hashCode())) * 31;
        InsertAdStrategyList insertAdStrategyList = this.insert_ad_strategy_list;
        int iHashCode13 = (iHashCode12 + (insertAdStrategyList == null ? 0 : insertAdStrategyList.hashCode())) * 31;
        AdStrategyReportInfo adStrategyReportInfo = this.ad_strategy_report_info;
        int iHashCode14 = (iHashCode13 + (adStrategyReportInfo == null ? 0 : adStrategyReportInfo.hashCode())) * 31;
        String str = this.tv_guidance_link;
        return Integer.hashCode(this.tv_guidance_reward) + ((iHashCode14 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final void setChapterList(@Nullable CatalogList catalogList) {
        this.chapterList = catalogList;
    }

    public final void setRecommend(@Nullable List<HallBookBean> list) {
        this.recommend = list;
    }

    public final void setRetBook(@Nullable PlayletEntity playletEntity) {
        this.retBook = playletEntity;
    }

    @NotNull
    public String toString() {
        PlayletEntity playletEntity = this.retBook;
        CatalogList catalogList = this.chapterList;
        List<HallBookBean> list = this.recommend;
        AdChapterFreeConfig adChapterFreeConfig = this.ad_vip;
        List<CanStatisticsWatchTask> list2 = this.watchVideoCheckList;
        AdChapterFreeConfig adChapterFreeConfig2 = this.adChapterFreeConfig;
        BookDetailSeries bookDetailSeries = this.series;
        List<BookDetailRelatedBooks> list3 = this.book_related;
        Integer num = this.deeplinkOpt395;
        Integer num2 = this.ad_free_status;
        StatisticsBean statisticsBean = this.playStatistics;
        PlayerPlaylistInfo playerPlaylistInfo = this.playlistInfo;
        InsertAdStrategyList insertAdStrategyList = this.insert_ad_strategy_list;
        AdStrategyReportInfo adStrategyReportInfo = this.ad_strategy_report_info;
        String str = this.tv_guidance_link;
        int i2 = this.tv_guidance_reward;
        StringBuilder sb = new StringBuilder("BookDetailV2Bean(retBook=");
        sb.append(playletEntity);
        sb.append(", chapterList=");
        sb.append(catalogList);
        sb.append(", recommend=");
        sb.append(list);
        sb.append(", ad_vip=");
        sb.append(adChapterFreeConfig);
        sb.append(", watchVideoCheckList=");
        sb.append(list2);
        sb.append(", adChapterFreeConfig=");
        sb.append(adChapterFreeConfig2);
        sb.append(", series=");
        sb.append(bookDetailSeries);
        sb.append(", book_related=");
        sb.append(list3);
        sb.append(", deeplinkOpt395=");
        k5c.u(sb, num, ", ad_free_status=", num2, ", playStatistics=");
        sb.append(statisticsBean);
        sb.append(", playlistInfo=");
        sb.append(playerPlaylistInfo);
        sb.append(", insert_ad_strategy_list=");
        sb.append(insertAdStrategyList);
        sb.append(", ad_strategy_report_info=");
        sb.append(adStrategyReportInfo);
        sb.append(", tv_guidance_link=");
        return qub.e(i2, str, ", tv_guidance_reward=", ")", sb);
    }

    @Override // defpackage.kn4
    @Nullable
    public PlayletEntity getBookDetail() {
        return this.retBook;
    }

    public BookDetailV2Bean(@Nullable PlayletEntity playletEntity, @Nullable CatalogList catalogList, @Nullable List<HallBookBean> list, @Nullable AdChapterFreeConfig adChapterFreeConfig, @Nullable List<CanStatisticsWatchTask> list2, @Nullable AdChapterFreeConfig adChapterFreeConfig2, @Nullable BookDetailSeries bookDetailSeries, @Nullable List<BookDetailRelatedBooks> list3, @Nullable Integer num, @Nullable Integer num2, @Nullable StatisticsBean statisticsBean, @Nullable PlayerPlaylistInfo playerPlaylistInfo, @Nullable InsertAdStrategyList insertAdStrategyList, @Nullable AdStrategyReportInfo adStrategyReportInfo, @Nullable String str, int i2) {
        this.retBook = playletEntity;
        this.chapterList = catalogList;
        this.recommend = list;
        this.ad_vip = adChapterFreeConfig;
        this.watchVideoCheckList = list2;
        this.adChapterFreeConfig = adChapterFreeConfig2;
        this.series = bookDetailSeries;
        this.book_related = list3;
        this.deeplinkOpt395 = num;
        this.ad_free_status = num2;
        this.playStatistics = statisticsBean;
        this.playlistInfo = playerPlaylistInfo;
        this.insert_ad_strategy_list = insertAdStrategyList;
        this.ad_strategy_report_info = adStrategyReportInfo;
        this.tv_guidance_link = str;
        this.tv_guidance_reward = i2;
    }
}
