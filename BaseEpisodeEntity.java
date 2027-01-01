package com.newleaf.app.android.victor.player.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.database.CountDownEntity;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.do3;
import defpackage.js1;
import defpackage.on4;
import defpackage.qc4;
import defpackage.xz8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\ba\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B÷\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u001a\u0012\b\b\u0002\u0010\"\u001a\u00020\b\u0012\b\b\u0002\u0010$\u001a\u00020#\u0012\b\b\u0002\u0010%\u001a\u00020\b\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u001a\u0012\b\b\u0002\u0010(\u001a\u00020\b\u0012\b\b\u0002\u0010)\u001a\u00020\b\u0012\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0000¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u001f¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0003¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00032\u0006\u00108\u001a\u00020\b¢\u0006\u0004\b9\u0010:J\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=J\r\u0010?\u001a\u00020>¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u001a¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020C2\u0006\u0010A\u001a\u00020\u001a¢\u0006\u0004\bD\u0010EJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010FJ\u000f\u0010G\u001a\u00020\u0003H\u0016¢\u0006\u0004\bG\u00107J\u000f\u0010H\u001a\u00020\u0003H\u0016¢\u0006\u0004\bH\u00107J\u000f\u0010I\u001a\u00020\bH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0003H\u0016¢\u0006\u0004\bK\u00107R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010L\u001a\u0004\bM\u00107\"\u0004\bN\u0010OR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010L\u001a\u0004\bP\u00107\"\u0004\bQ\u0010OR\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010L\u001a\u0004\bR\u00107\"\u0004\bS\u0010OR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010L\u001a\u0004\bT\u00107\"\u0004\bU\u0010OR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010V\u001a\u0004\bW\u0010J\"\u0004\bX\u0010YR\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010V\u001a\u0004\bZ\u0010J\"\u0004\b[\u0010YR\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010V\u001a\u0004\b\u000b\u0010J\"\u0004\b\\\u0010YR\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010V\u001a\u0004\b\f\u0010J\"\u0004\b]\u0010YR\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010V\u001a\u0004\b^\u0010J\"\u0004\b_\u0010YR\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010V\u001a\u0004\b`\u0010J\"\u0004\ba\u0010YR\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010V\u001a\u0004\bb\u0010J\"\u0004\bc\u0010YR\"\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010L\u001a\u0004\bd\u00107\"\u0004\be\u0010OR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010f\u001a\u0004\bg\u0010F\"\u0004\bh\u0010iR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010V\u001a\u0004\bo\u0010J\"\u0004\bp\u0010YR\"\u0010\u0016\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010V\u001a\u0004\bq\u0010J\"\u0004\br\u0010YR\"\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010V\u001a\u0004\bs\u0010J\"\u0004\bt\u0010YR$\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010L\u001a\u0004\bu\u00107\"\u0004\bv\u0010OR\"\u0010\u0019\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010V\u001a\u0004\bw\u0010J\"\u0004\bx\u0010YR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010y\u001a\u0004\bz\u0010B\"\u0004\b{\u0010ER\"\u0010\u001c\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010V\u001a\u0004\b|\u0010J\"\u0004\b}\u0010YR%\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\u001e\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R.\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b \u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u00105\"\u0006\b\u0085\u0001\u0010\u0086\u0001R$\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b!\u0010y\u001a\u0005\b\u0087\u0001\u0010B\"\u0005\b\u0088\u0001\u0010ER#\u0010\"\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b\"\u0010V\u001a\u0004\b\"\u0010J\"\u0005\b\u0089\u0001\u0010YR'\u0010$\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b$\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R$\u0010%\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b%\u0010V\u001a\u0005\b\u008f\u0001\u0010J\"\u0005\b\u0090\u0001\u0010YR$\u0010&\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b&\u0010L\u001a\u0005\b\u0091\u0001\u00107\"\u0005\b\u0092\u0001\u0010OR#\u0010'\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b'\u0010y\u001a\u0004\b'\u0010B\"\u0005\b\u0093\u0001\u0010ER$\u0010(\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b(\u0010V\u001a\u0005\b\u0094\u0001\u0010J\"\u0005\b\u0095\u0001\u0010YR$\u0010)\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b)\u0010V\u001a\u0005\b\u0096\u0001\u0010J\"\u0005\b\u0097\u0001\u0010YR.\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b*\u0010\u0083\u0001\u001a\u0005\b\u0098\u0001\u00105\"\u0006\b\u0099\u0001\u0010\u0086\u0001R)\u0010+\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b+\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R)\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b-\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001¨\u0006¤\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "Lcom/newleaf/app/android/victor/database/CountDownEntity;", "Lon4;", "", "book_id", "t_book_id", "chapter_id", "play_info", "", "like_count", "collect_count", "is_collect", "is_like", "screen_mode", "video_type", "serial_number", "video_pic", "Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "advUnlock", "Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;", "advert", "book_type", "unlockOptimize", "startPlayDuration", "report", "earn_reward_guide", "", "has_unfinished_tasks", "earn_reward_count_down", "", "requestLocalTime", "", "advUnlockChapters", "autoUnlockSwitch", "is_lock", "", "aspectRatio", "viewType", "nativeAdId", "isShowAd", "ad_vip_locked", "vipSneakPeek", "insertScreenAdvChapterId", "hdExperienceWarmUpSec", "Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;", "ad_strategy_report_info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIIILjava/lang/String;Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;IIILjava/lang/String;IZIJLjava/util/List;ZIFILjava/lang/String;ZIILjava/util/List;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;)V", "entity", "copyEntity", "(Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;)Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", "getDecodeInfo", "()Ljava/util/List;", "getEntityUUID", "()Ljava/lang/String;", "bindAdapterPosition", "getForYouEntityUUID", "(I)Ljava/lang/String;", "Lcom/newleaf/app/android/victor/ad/AdReportInfo;", "convertToAdReportInfo", "()Lcom/newleaf/app/android/victor/ad/AdReportInfo;", "Lcom/newleaf/app/android/victor/bean/ReportBean;", "convertEntityToReportConfig", "()Lcom/newleaf/app/android/victor/bean/ReportBean;", "isCollect", "()Z", "", "setCollect", "(Z)V", "()Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "chapterId", "bookId", "serialNumber", "()I", "tBookId", "Ljava/lang/String;", "getBook_id", "setBook_id", "(Ljava/lang/String;)V", "getT_book_id", "setT_book_id", "getChapter_id", "setChapter_id", "getPlay_info", "setPlay_info", "I", "getLike_count", "setLike_count", "(I)V", "getCollect_count", "setCollect_count", "set_collect", "set_like", "getScreen_mode", "setScreen_mode", "getVideo_type", "setVideo_type", "getSerial_number", "setSerial_number", "getVideo_pic", "setVideo_pic", "Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "getAdvUnlock", "setAdvUnlock", "(Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;)V", "Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;", "getAdvert", "()Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;", "setAdvert", "(Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;)V", "getBook_type", "setBook_type", "getUnlockOptimize", "setUnlockOptimize", "getStartPlayDuration", "setStartPlayDuration", "getReport", "setReport", "getEarn_reward_guide", "setEarn_reward_guide", "Z", "getHas_unfinished_tasks", "setHas_unfinished_tasks", "getEarn_reward_count_down", "setEarn_reward_count_down", "J", "getRequestLocalTime", "()J", "setRequestLocalTime", "(J)V", "Ljava/util/List;", "getAdvUnlockChapters", "setAdvUnlockChapters", "(Ljava/util/List;)V", "getAutoUnlockSwitch", "setAutoUnlockSwitch", "set_lock", "F", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "getViewType", "setViewType", "getNativeAdId", "setNativeAdId", "setShowAd", "getAd_vip_locked", "setAd_vip_locked", "getVipSneakPeek", "setVipSneakPeek", "getInsertScreenAdvChapterId", "setInsertScreenAdvChapterId", "Ljava/lang/Integer;", "getHdExperienceWarmUpSec", "()Ljava/lang/Integer;", "setHdExperienceWarmUpSec", "(Ljava/lang/Integer;)V", "Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;", "getAd_strategy_report_info", "()Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;", "setAd_strategy_report_info", "(Lcom/newleaf/app/android/victor/player/bean/AdStrategyReportInfo;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseEpisodeEntity extends CountDownEntity implements on4 {

    @Nullable
    private AdStrategyReportInfo ad_strategy_report_info;
    private int ad_vip_locked;

    @Nullable
    private AdvUnlockEntity advUnlock;

    @SerializedName("adv_unlock_chapters")
    @Nullable
    private List<String> advUnlockChapters;

    @Nullable
    private MapleAdInfo advert;

    @SerializedName("aspect_ratio")
    private float aspectRatio;

    @SerializedName("auto_unlock_switch")
    private boolean autoUnlockSwitch;

    @NotNull
    private String book_id;
    private int book_type;

    @NotNull
    private String chapter_id;
    private int collect_count;
    private int earn_reward_count_down;
    private int earn_reward_guide;
    private boolean has_unfinished_tasks;

    @SerializedName("hd_experience_warm_up_sec")
    @Nullable
    private Integer hdExperienceWarmUpSec;

    @SerializedName("insert_screen_adv_chapter_id")
    @Nullable
    private List<String> insertScreenAdvChapterId;

    @Expose(deserialize = false, serialize = false)
    private boolean isShowAd;
    private int is_collect;
    private int is_like;
    private int is_lock;
    private int like_count;

    @Expose(deserialize = false, serialize = false)
    @NotNull
    private String nativeAdId;

    @Nullable
    private String play_info;

    @Nullable
    private String report;
    private long requestLocalTime;
    private int screen_mode;
    private int serial_number;
    private int startPlayDuration;

    @NotNull
    private String t_book_id;
    private int unlockOptimize;

    @NotNull
    private String video_pic;
    private int video_type;

    @Expose(deserialize = false, serialize = false)
    private int viewType;

    @SerializedName("vip_sneak_peek")
    private int vipSneakPeek;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/newleaf/app/android/victor/player/bean/BaseEpisodeEntity$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PlayInfo>> {
    }

    public /* synthetic */ BaseEpisodeEntity(String str, String str2, String str3, String str4, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str5, AdvUnlockEntity advUnlockEntity, MapleAdInfo mapleAdInfo, int i9, int i10, int i11, String str6, int i12, boolean z, int i13, long j, List list, boolean z2, int i14, float f, int i15, String str7, boolean z3, int i16, int i17, List list2, Integer num, AdStrategyReportInfo adStrategyReportInfo, int i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        this((i18 & 1) != 0 ? "" : str, (i18 & 2) != 0 ? "" : str2, (i18 & 4) != 0 ? "" : str3, (i18 & 8) != 0 ? "" : str4, (i18 & 16) != 0 ? 1 : i2, (i18 & 32) != 0 ? 1 : i3, (i18 & 64) != 0 ? 0 : i4, (i18 & 128) != 0 ? 0 : i5, (i18 & 256) != 0 ? 0 : i6, (i18 & 512) != 0 ? 1 : i7, (i18 & 1024) == 0 ? i8 : 1, (i18 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str5, (i18 & 4096) != 0 ? null : advUnlockEntity, (i18 & 8192) != 0 ? null : mapleAdInfo, (i18 & 16384) != 0 ? 0 : i9, (i18 & 32768) != 0 ? 0 : i10, (i18 & 65536) != 0 ? 0 : i11, (i18 & 131072) != 0 ? "" : str6, (i18 & 262144) != 0 ? 0 : i12, (i18 & 524288) != 0 ? false : z, (i18 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? 0 : i13, (i18 & 2097152) != 0 ? 0L : j, (i18 & 4194304) != 0 ? null : list, (i18 & 8388608) != 0 ? false : z2, (i18 & 16777216) != 0 ? 0 : i14, (i18 & 33554432) != 0 ? 1.78f : f, (i18 & 67108864) != 0 ? 0 : i15, (i18 & 134217728) == 0 ? str7 : "", (i18 & 268435456) != 0 ? false : z3, (i18 & 536870912) != 0 ? 0 : i16, (i18 & 1073741824) != 0 ? 0 : i17, (i18 & Integer.MIN_VALUE) != 0 ? null : list2, (i19 & 1) != 0 ? null : num, (i19 & 2) != 0 ? null : adStrategyReportInfo);
    }

    @Override // defpackage.on4
    @Nullable
    /* JADX INFO: renamed from: advUnlock, reason: from getter */
    public AdvUnlockEntity getAdvUnlock() {
        return this.advUnlock;
    }

    @Override // defpackage.on4
    @NotNull
    /* JADX INFO: renamed from: bookId, reason: from getter */
    public String getBook_id() {
        return this.book_id;
    }

    @Override // defpackage.on4
    @NotNull
    /* JADX INFO: renamed from: chapterId, reason: from getter */
    public String getChapter_id() {
        return this.chapter_id;
    }

    @NotNull
    public final ReportBean convertEntityToReportConfig() {
        ReportBean reportBean = new ReportBean();
        reportBean.setBookId(this.book_id);
        reportBean.setChapterId(this.chapter_id);
        reportBean.setChapterOrderId(Integer.valueOf(this.serial_number));
        reportBean.setTBookId(this.t_book_id);
        return reportBean;
    }

    @NotNull
    public final AdReportInfo convertToAdReportInfo() {
        AdReportInfo adReportInfo = new AdReportInfo();
        adReportInfo.setStoryId(this.book_id);
        adReportInfo.setChapterId(this.chapter_id);
        adReportInfo.setChapOrder(this.serial_number);
        adReportInfo.setTBookId(this.t_book_id);
        return adReportInfo;
    }

    @NotNull
    public final BaseEpisodeEntity copyEntity(@NotNull BaseEpisodeEntity entity) {
        entity.getClass();
        entity.book_id = this.book_id;
        entity.t_book_id = this.t_book_id;
        entity.chapter_id = this.chapter_id;
        entity.play_info = this.play_info;
        entity.like_count = this.like_count;
        entity.collect_count = this.collect_count;
        entity.is_collect = this.is_collect;
        entity.is_like = this.is_like;
        entity.screen_mode = this.screen_mode;
        entity.video_type = this.video_type;
        entity.serial_number = this.serial_number;
        entity.video_pic = this.video_pic;
        entity.advUnlock = this.advUnlock;
        entity.ad_strategy_report_info = this.ad_strategy_report_info;
        entity.book_type = this.book_type;
        entity.unlockOptimize = this.unlockOptimize;
        entity.startPlayDuration = this.startPlayDuration;
        entity.report = this.report;
        entity.earn_reward_guide = this.earn_reward_guide;
        entity.has_unfinished_tasks = this.has_unfinished_tasks;
        entity.earn_reward_count_down = this.earn_reward_count_down;
        entity.requestLocalTime = this.requestLocalTime;
        entity.advUnlockChapters = this.advUnlockChapters;
        entity.autoUnlockSwitch = this.autoUnlockSwitch;
        entity.is_lock = this.is_lock;
        entity.aspectRatio = this.aspectRatio;
        entity.viewType = this.viewType;
        entity.nativeAdId = this.nativeAdId;
        entity.isShowAd = this.isShowAd;
        entity.ad_vip_locked = this.ad_vip_locked;
        entity.vipSneakPeek = this.vipSneakPeek;
        entity.insertScreenAdvChapterId = this.insertScreenAdvChapterId;
        entity.hdExperienceWarmUpSec = this.hdExperienceWarmUpSec;
        return entity;
    }

    @Nullable
    public final AdStrategyReportInfo getAd_strategy_report_info() {
        return this.ad_strategy_report_info;
    }

    public final int getAd_vip_locked() {
        return this.ad_vip_locked;
    }

    @Nullable
    public final AdvUnlockEntity getAdvUnlock() {
        return this.advUnlock;
    }

    @Nullable
    public final List<String> getAdvUnlockChapters() {
        return this.advUnlockChapters;
    }

    @Nullable
    public final MapleAdInfo getAdvert() {
        return this.advert;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getAutoUnlockSwitch() {
        return this.autoUnlockSwitch;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @NotNull
    public final String getChapter_id() {
        return this.chapter_id;
    }

    public final int getCollect_count() {
        return this.collect_count;
    }

    @Nullable
    public final List<PlayInfo> getDecodeInfo() {
        try {
            return (List) qc4.a.fromJson(xz8.z(SBUtil.PRIVATE_KEY_VERSION, this.play_info), new a().getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final int getEarn_reward_count_down() {
        return this.earn_reward_count_down;
    }

    public final int getEarn_reward_guide() {
        return this.earn_reward_guide;
    }

    @NotNull
    public final String getEntityUUID() {
        return js1.i(this.book_id, "_", this.chapter_id);
    }

    @NotNull
    public final String getForYouEntityUUID(int bindAdapterPosition) {
        return bindAdapterPosition + "_" + this.book_id + "_" + this.chapter_id;
    }

    public final boolean getHas_unfinished_tasks() {
        return this.has_unfinished_tasks;
    }

    @Nullable
    public final Integer getHdExperienceWarmUpSec() {
        return this.hdExperienceWarmUpSec;
    }

    @Nullable
    public final List<String> getInsertScreenAdvChapterId() {
        return this.insertScreenAdvChapterId;
    }

    public final int getLike_count() {
        return this.like_count;
    }

    @NotNull
    public final String getNativeAdId() {
        return this.nativeAdId;
    }

    @Nullable
    public final String getPlay_info() {
        return this.play_info;
    }

    @Nullable
    public final String getReport() {
        return this.report;
    }

    public final long getRequestLocalTime() {
        return this.requestLocalTime;
    }

    public final int getScreen_mode() {
        return this.screen_mode;
    }

    public final int getSerial_number() {
        return this.serial_number;
    }

    public final int getStartPlayDuration() {
        return this.startPlayDuration;
    }

    @NotNull
    public final String getT_book_id() {
        return this.t_book_id;
    }

    public final int getUnlockOptimize() {
        return this.unlockOptimize;
    }

    @NotNull
    public final String getVideo_pic() {
        return this.video_pic;
    }

    public final int getVideo_type() {
        return this.video_type;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final int getVipSneakPeek() {
        return this.vipSneakPeek;
    }

    public final boolean isCollect() {
        return this.is_collect == 1;
    }

    /* JADX INFO: renamed from: isShowAd, reason: from getter */
    public final boolean getIsShowAd() {
        return this.isShowAd;
    }

    /* JADX INFO: renamed from: is_collect, reason: from getter */
    public final int getIs_collect() {
        return this.is_collect;
    }

    /* JADX INFO: renamed from: is_like, reason: from getter */
    public final int getIs_like() {
        return this.is_like;
    }

    /* JADX INFO: renamed from: is_lock, reason: from getter */
    public final int getIs_lock() {
        return this.is_lock;
    }

    @Override // defpackage.on4
    public int serialNumber() {
        return this.serial_number;
    }

    public final void setAd_strategy_report_info(@Nullable AdStrategyReportInfo adStrategyReportInfo) {
        this.ad_strategy_report_info = adStrategyReportInfo;
    }

    public final void setAd_vip_locked(int i2) {
        this.ad_vip_locked = i2;
    }

    public final void setAdvUnlock(@Nullable AdvUnlockEntity advUnlockEntity) {
        this.advUnlock = advUnlockEntity;
    }

    public final void setAdvUnlockChapters(@Nullable List<String> list) {
        this.advUnlockChapters = list;
    }

    public final void setAdvert(@Nullable MapleAdInfo mapleAdInfo) {
        this.advert = mapleAdInfo;
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setAutoUnlockSwitch(boolean z) {
        this.autoUnlockSwitch = z;
    }

    public final void setBook_id(@NotNull String str) {
        str.getClass();
        this.book_id = str;
    }

    public final void setBook_type(int i2) {
        this.book_type = i2;
    }

    public final void setChapter_id(@NotNull String str) {
        str.getClass();
        this.chapter_id = str;
    }

    public final void setCollect(boolean isCollect) {
        this.is_collect = isCollect ? 1 : 0;
    }

    public final void setCollect_count(int i2) {
        this.collect_count = i2;
    }

    public final void setEarn_reward_count_down(int i2) {
        this.earn_reward_count_down = i2;
    }

    public final void setEarn_reward_guide(int i2) {
        this.earn_reward_guide = i2;
    }

    public final void setHas_unfinished_tasks(boolean z) {
        this.has_unfinished_tasks = z;
    }

    public final void setHdExperienceWarmUpSec(@Nullable Integer num) {
        this.hdExperienceWarmUpSec = num;
    }

    public final void setInsertScreenAdvChapterId(@Nullable List<String> list) {
        this.insertScreenAdvChapterId = list;
    }

    public final void setLike_count(int i2) {
        this.like_count = i2;
    }

    public final void setNativeAdId(@NotNull String str) {
        str.getClass();
        this.nativeAdId = str;
    }

    public final void setPlay_info(@Nullable String str) {
        this.play_info = str;
    }

    public final void setReport(@Nullable String str) {
        this.report = str;
    }

    public final void setRequestLocalTime(long j) {
        this.requestLocalTime = j;
    }

    public final void setScreen_mode(int i2) {
        this.screen_mode = i2;
    }

    public final void setSerial_number(int i2) {
        this.serial_number = i2;
    }

    public final void setShowAd(boolean z) {
        this.isShowAd = z;
    }

    public final void setStartPlayDuration(int i2) {
        this.startPlayDuration = i2;
    }

    public final void setT_book_id(@NotNull String str) {
        str.getClass();
        this.t_book_id = str;
    }

    public final void setUnlockOptimize(int i2) {
        this.unlockOptimize = i2;
    }

    public final void setVideo_pic(@NotNull String str) {
        str.getClass();
        this.video_pic = str;
    }

    public final void setVideo_type(int i2) {
        this.video_type = i2;
    }

    public final void setViewType(int i2) {
        this.viewType = i2;
    }

    public final void setVipSneakPeek(int i2) {
        this.vipSneakPeek = i2;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    public final void set_like(int i2) {
        this.is_like = i2;
    }

    public final void set_lock(int i2) {
        this.is_lock = i2;
    }

    @Override // defpackage.on4
    @NotNull
    public String tBookId() {
        return this.t_book_id;
    }

    public BaseEpisodeEntity(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @NotNull String str5, @Nullable AdvUnlockEntity advUnlockEntity, @Nullable MapleAdInfo mapleAdInfo, int i9, int i10, int i11, @Nullable String str6, int i12, boolean z, int i13, long j, @Nullable List<String> list, boolean z2, int i14, float f, int i15, @NotNull String str7, boolean z3, int i16, int i17, @Nullable List<String> list2, @Nullable Integer num, @Nullable AdStrategyReportInfo adStrategyReportInfo) {
        do3.r(str, str2, str3, str5, str7);
        this.book_id = str;
        this.t_book_id = str2;
        this.chapter_id = str3;
        this.play_info = str4;
        this.like_count = i2;
        this.collect_count = i3;
        this.is_collect = i4;
        this.is_like = i5;
        this.screen_mode = i6;
        this.video_type = i7;
        this.serial_number = i8;
        this.video_pic = str5;
        this.advUnlock = advUnlockEntity;
        this.advert = mapleAdInfo;
        this.book_type = i9;
        this.unlockOptimize = i10;
        this.startPlayDuration = i11;
        this.report = str6;
        this.earn_reward_guide = i12;
        this.has_unfinished_tasks = z;
        this.earn_reward_count_down = i13;
        this.requestLocalTime = j;
        this.advUnlockChapters = list;
        this.autoUnlockSwitch = z2;
        this.is_lock = i14;
        this.aspectRatio = f;
        this.viewType = i15;
        this.nativeAdId = str7;
        this.isShowAd = z3;
        this.ad_vip_locked = i16;
        this.vipSneakPeek = i17;
        this.insertScreenAdvChapterId = list2;
        this.hdExperienceWarmUpSec = num;
        this.ad_strategy_report_info = adStrategyReportInfo;
    }

    public BaseEpisodeEntity() {
        this(null, null, null, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, 0, 0, 0, null, 0, false, 0, 0L, null, false, 0, 0.0f, 0, null, false, 0, 0, null, null, null, -1, 3, null);
    }
}
