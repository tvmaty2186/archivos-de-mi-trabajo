package io.adjoe.sdk.studio;

import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import defpackage.y02;
import io.adjoe.joshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\bm\b\u0087\b\u0018\u00002\u00020\u0001:\u0012\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001B×\u0001\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u001a\u0012\u0006\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010#J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0012\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010#J\u0012\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b1\u0010*J\u0012\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b6\u00105J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010#J\u0012\u00108\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u001aHÆ\u0003¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u001aHÆ\u0003¢\u0006\u0004\b>\u0010;J\u0010\u0010?\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b?\u0010@J\u008a\u0002\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bC\u0010#J\u0010\u0010D\u001a\u00020\tHÖ\u0001¢\u0006\u0004\bD\u0010EJ\u001a\u0010G\u001a\u00020\u001a2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bG\u0010HR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010#\"\u0004\bL\u0010MR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010J\u001a\u0004\bO\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u0010J\u001a\u0004\bS\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bT\u0010J\u001a\u0004\bU\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bV\u0010J\u001a\u0004\bW\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u0010J\u001a\u0004\b\\\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b]\u0010J\u001a\u0004\b^\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010J\u001a\u0004\bc\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bd\u0010J\u001a\u0004\be\u0010#R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bf\u0010Y\u001a\u0004\bg\u0010*R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u00103R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u00105R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bn\u0010l\u001a\u0004\bo\u00105R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bp\u0010J\u001a\u0004\bq\u0010#R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u00109R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\b\u001b\u0010;R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010=\"\u0004\bz\u0010{R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b|\u0010v\u001a\u0004\b\u001e\u0010;R\u0017\u0010\u001f\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b}\u0010~\u001a\u0004\b\u007f\u0010@¨\u0006\u0089\u0001"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign;", "", "", "campaignUUID", "appName", "appDescription", "appID", "installedAt", "uninstalledAt", "", "rewardingExpiresAfter", "rewardingExpiresAt", "campaignExpiresAt", "Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "eventConfig", "appCategory", "campaignType", "featuredPosition", "", "score", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "image", "video", "iconImage", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "promotion", "", "isCompleted", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;", NotificationCompat.CATEGORY_STATUS, "isCpa", "cpa", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;ZLio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;ZF)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "component9", "component10", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "component11", "component12", "component13", "component14", "()Ljava/lang/Float;", "component15", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "component16", "component17", "component18", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "component19", "()Z", "component20", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;", "component21", "component22", "()F", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;ZLio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;ZF)Lio/adjoe/sdk/studio/PlaytimeCampaign;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCampaignUUID", "setCampaignUUID", "(Ljava/lang/String;)V", "b", "getAppName", "c", "getAppDescription", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getAppID", "e", "getInstalledAt", "f", "getUninstalledAt", "g", "Ljava/lang/Integer;", "getRewardingExpiresAfter", "h", "getRewardingExpiresAt", "i", "getCampaignExpiresAt", "j", "Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "getEventConfig", CampaignEx.JSON_KEY_AD_K, "getAppCategory", "l", "getCampaignType", "m", "getFeaturedPosition", "n", "Ljava/lang/Float;", "getScore", "o", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "getImage", "p", "getVideo", CampaignEx.JSON_KEY_AD_Q, "getIconImage", "r", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "getPromotion", "s", "Z", "t", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;", "getStatus", "setStatus", "(Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;)V", "u", "v", "F", "getCpa", "EventConfig", "PlaytimeCampaignStatus", "PlaytimeCashbackConfig", "PlaytimeCashbackReward", "PlaytimeCashbackRewardEvent", "PlaytimeMedia", "PlaytimePromotion", "PlaytimeRewardAction", "PlaytimeRewardActionMultiplier", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeCampaign {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String campaignUUID;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String appName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String appDescription;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String appID;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String installedAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String uninstalledAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Integer rewardingExpiresAfter;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final String rewardingExpiresAt;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final String campaignExpiresAt;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final EventConfig eventConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String appCategory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String campaignType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Integer featuredPosition;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Float score;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final PlaytimeMedia image;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final PlaytimeMedia video;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final String iconImage;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final PlaytimePromotion promotion;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final boolean isCompleted;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public PlaytimeCampaignStatus status;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final boolean isCpa;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final float cpa;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @JsonClass
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0018J\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0012\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0012\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0012\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b'\u0010\u001dJÌ\u0001\u0010(\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b7\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\b;\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b@\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bD\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\"R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\bH\u00104\u001a\u0004\bI\u0010\u0018R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bJ\u0010=\u001a\u0004\bK\u0010\u001dR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bL\u0010=\u001a\u0004\bM\u0010\u001dR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bN\u0010=\u001a\u0004\bO\u0010\u001dR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bP\u0010=\u001a\u0004\bQ\u0010\u001d¨\u0006R"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "", "", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardAction;", "sequentialActions", "bonusActions", "timeBasedActions", "cpaActions", "", "totalCoinsCollected", "totalCoinsPossible", "secondsToNextLevel", "totalOriginalCoinsPossible", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "cashbackReward", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardActionMultiplier;", "multipliersActions", "totalSequentialCoins", "totalOriginalSequentialCoins", "totalBonusCoins", "totalOriginalBonusCoins", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "component9", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getSequentialActions", "b", "getBonusActions", "c", "getTimeBasedActions", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCpaActions", "e", "Ljava/lang/Integer;", "getTotalCoinsCollected", "f", "getTotalCoinsPossible", "g", "getSecondsToNextLevel", "h", "getTotalOriginalCoinsPossible", "i", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "getCashbackReward", "j", "getMultipliersActions", CampaignEx.JSON_KEY_AD_K, "getTotalSequentialCoins", "l", "getTotalOriginalSequentialCoins", "m", "getTotalBonusCoins", "n", "getTotalOriginalBonusCoins", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class EventConfig {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List sequentialActions;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List bonusActions;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final List timeBasedActions;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final List cpaActions;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Integer totalCoinsCollected;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Integer totalCoinsPossible;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Integer secondsToNextLevel;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public final Integer totalOriginalCoinsPossible;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        public final PlaytimeCashbackConfig cashbackReward;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final List multipliersActions;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Integer totalSequentialCoins;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final Integer totalOriginalSequentialCoins;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Integer totalBonusCoins;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final Integer totalOriginalBonusCoins;

        public EventConfig(@NotNull List<PlaytimeRewardAction> list, @NotNull List<PlaytimeRewardAction> list2, @NotNull List<PlaytimeRewardAction> list3, @NotNull List<PlaytimeRewardAction> list4, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable PlaytimeCashbackConfig playtimeCashbackConfig, @NotNull List<PlaytimeRewardActionMultiplier> list5, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable Integer num8) {
            list.getClass();
            list2.getClass();
            list3.getClass();
            list4.getClass();
            list5.getClass();
            this.sequentialActions = list;
            this.bonusActions = list2;
            this.timeBasedActions = list3;
            this.cpaActions = list4;
            this.totalCoinsCollected = num;
            this.totalCoinsPossible = num2;
            this.secondsToNextLevel = num3;
            this.totalOriginalCoinsPossible = num4;
            this.cashbackReward = playtimeCashbackConfig;
            this.multipliersActions = list5;
            this.totalSequentialCoins = num5;
            this.totalOriginalSequentialCoins = num6;
            this.totalBonusCoins = num7;
            this.totalOriginalBonusCoins = num8;
        }

        @NotNull
        public final List<PlaytimeRewardAction> component1() {
            return this.sequentialActions;
        }

        @NotNull
        public final List<PlaytimeRewardActionMultiplier> component10() {
            return this.multipliersActions;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getTotalSequentialCoins() {
            return this.totalSequentialCoins;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getTotalOriginalSequentialCoins() {
            return this.totalOriginalSequentialCoins;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getTotalBonusCoins() {
            return this.totalBonusCoins;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Integer getTotalOriginalBonusCoins() {
            return this.totalOriginalBonusCoins;
        }

        @NotNull
        public final List<PlaytimeRewardAction> component2() {
            return this.bonusActions;
        }

        @NotNull
        public final List<PlaytimeRewardAction> component3() {
            return this.timeBasedActions;
        }

        @NotNull
        public final List<PlaytimeRewardAction> component4() {
            return this.cpaActions;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getTotalCoinsCollected() {
            return this.totalCoinsCollected;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getTotalCoinsPossible() {
            return this.totalCoinsPossible;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getSecondsToNextLevel() {
            return this.secondsToNextLevel;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getTotalOriginalCoinsPossible() {
            return this.totalOriginalCoinsPossible;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final PlaytimeCashbackConfig getCashbackReward() {
            return this.cashbackReward;
        }

        @NotNull
        public final EventConfig copy(@NotNull List<PlaytimeRewardAction> sequentialActions, @NotNull List<PlaytimeRewardAction> bonusActions, @NotNull List<PlaytimeRewardAction> timeBasedActions, @NotNull List<PlaytimeRewardAction> cpaActions, @Nullable Integer totalCoinsCollected, @Nullable Integer totalCoinsPossible, @Nullable Integer secondsToNextLevel, @Nullable Integer totalOriginalCoinsPossible, @Nullable PlaytimeCashbackConfig cashbackReward, @NotNull List<PlaytimeRewardActionMultiplier> multipliersActions, @Nullable Integer totalSequentialCoins, @Nullable Integer totalOriginalSequentialCoins, @Nullable Integer totalBonusCoins, @Nullable Integer totalOriginalBonusCoins) {
            sequentialActions.getClass();
            bonusActions.getClass();
            timeBasedActions.getClass();
            cpaActions.getClass();
            multipliersActions.getClass();
            return new EventConfig(sequentialActions, bonusActions, timeBasedActions, cpaActions, totalCoinsCollected, totalCoinsPossible, secondsToNextLevel, totalOriginalCoinsPossible, cashbackReward, multipliersActions, totalSequentialCoins, totalOriginalSequentialCoins, totalBonusCoins, totalOriginalBonusCoins);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventConfig)) {
                return false;
            }
            EventConfig eventConfig = (EventConfig) other;
            return Intrinsics.b(this.sequentialActions, eventConfig.sequentialActions) && Intrinsics.b(this.bonusActions, eventConfig.bonusActions) && Intrinsics.b(this.timeBasedActions, eventConfig.timeBasedActions) && Intrinsics.b(this.cpaActions, eventConfig.cpaActions) && Intrinsics.b(this.totalCoinsCollected, eventConfig.totalCoinsCollected) && Intrinsics.b(this.totalCoinsPossible, eventConfig.totalCoinsPossible) && Intrinsics.b(this.secondsToNextLevel, eventConfig.secondsToNextLevel) && Intrinsics.b(this.totalOriginalCoinsPossible, eventConfig.totalOriginalCoinsPossible) && Intrinsics.b(this.cashbackReward, eventConfig.cashbackReward) && Intrinsics.b(this.multipliersActions, eventConfig.multipliersActions) && Intrinsics.b(this.totalSequentialCoins, eventConfig.totalSequentialCoins) && Intrinsics.b(this.totalOriginalSequentialCoins, eventConfig.totalOriginalSequentialCoins) && Intrinsics.b(this.totalBonusCoins, eventConfig.totalBonusCoins) && Intrinsics.b(this.totalOriginalBonusCoins, eventConfig.totalOriginalBonusCoins);
        }

        @NotNull
        public final List<PlaytimeRewardAction> getBonusActions() {
            return this.bonusActions;
        }

        @Nullable
        public final PlaytimeCashbackConfig getCashbackReward() {
            return this.cashbackReward;
        }

        @NotNull
        public final List<PlaytimeRewardAction> getCpaActions() {
            return this.cpaActions;
        }

        @NotNull
        public final List<PlaytimeRewardActionMultiplier> getMultipliersActions() {
            return this.multipliersActions;
        }

        @Nullable
        public final Integer getSecondsToNextLevel() {
            return this.secondsToNextLevel;
        }

        @NotNull
        public final List<PlaytimeRewardAction> getSequentialActions() {
            return this.sequentialActions;
        }

        @NotNull
        public final List<PlaytimeRewardAction> getTimeBasedActions() {
            return this.timeBasedActions;
        }

        @Nullable
        public final Integer getTotalBonusCoins() {
            return this.totalBonusCoins;
        }

        @Nullable
        public final Integer getTotalCoinsCollected() {
            return this.totalCoinsCollected;
        }

        @Nullable
        public final Integer getTotalCoinsPossible() {
            return this.totalCoinsPossible;
        }

        @Nullable
        public final Integer getTotalOriginalBonusCoins() {
            return this.totalOriginalBonusCoins;
        }

        @Nullable
        public final Integer getTotalOriginalCoinsPossible() {
            return this.totalOriginalCoinsPossible;
        }

        @Nullable
        public final Integer getTotalOriginalSequentialCoins() {
            return this.totalOriginalSequentialCoins;
        }

        @Nullable
        public final Integer getTotalSequentialCoins() {
            return this.totalSequentialCoins;
        }

        public final int hashCode() {
            int iA = dv9.a(dv9.a(dv9.a(this.sequentialActions.hashCode() * 31, 31, this.bonusActions), 31, this.timeBasedActions), 31, this.cpaActions);
            Integer num = this.totalCoinsCollected;
            int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.totalCoinsPossible;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.secondsToNextLevel;
            int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.totalOriginalCoinsPossible;
            int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
            PlaytimeCashbackConfig playtimeCashbackConfig = this.cashbackReward;
            int iA2 = dv9.a((iHashCode4 + (playtimeCashbackConfig == null ? 0 : playtimeCashbackConfig.hashCode())) * 31, 31, this.multipliersActions);
            Integer num5 = this.totalSequentialCoins;
            int iHashCode5 = (iA2 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.totalOriginalSequentialCoins;
            int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
            Integer num7 = this.totalBonusCoins;
            int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
            Integer num8 = this.totalOriginalBonusCoins;
            return iHashCode7 + (num8 != null ? num8.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("EventConfig(sequentialActions=");
            sb.append(this.sequentialActions);
            sb.append(", bonusActions=");
            sb.append(this.bonusActions);
            sb.append(", timeBasedActions=");
            sb.append(this.timeBasedActions);
            sb.append(", cpaActions=");
            sb.append(this.cpaActions);
            sb.append(", totalCoinsCollected=");
            sb.append(this.totalCoinsCollected);
            sb.append(", totalCoinsPossible=");
            sb.append(this.totalCoinsPossible);
            sb.append(", secondsToNextLevel=");
            sb.append(this.secondsToNextLevel);
            sb.append(", totalOriginalCoinsPossible=");
            sb.append(this.totalOriginalCoinsPossible);
            sb.append(", cashbackReward=");
            sb.append(this.cashbackReward);
            sb.append(", multipliersActions=");
            sb.append(this.multipliersActions);
            sb.append(", totalSequentialCoins=");
            sb.append(this.totalSequentialCoins);
            sb.append(", totalOriginalSequentialCoins=");
            sb.append(this.totalOriginalSequentialCoins);
            sb.append(", totalBonusCoins=");
            sb.append(this.totalBonusCoins);
            sb.append(", totalOriginalBonusCoins=");
            return qub.i(sb, this.totalOriginalBonusCoins, ')');
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.adjoe.sdk.studio.PlaytimeCampaign$PlaytimeCampaignStatus[], still in use, count: 1, list:
      (r0v1 io.adjoe.sdk.studio.PlaytimeCampaign$PlaytimeCampaignStatus[]) from 0x002e: INVOKE (r0v1 io.adjoe.sdk.studio.PlaytimeCampaign$PlaytimeCampaignStatus[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:47)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCampaignStatus;", "", "AVAIlABLE", "PENDING", "INSTALLED", "FAILED", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PlaytimeCampaignStatus {
        AVAIlABLE,
        PENDING,
        INSTALLED,
        FAILED;

        public static final /* synthetic */ EnumEntries b;

        static {
            b = kotlin.enums.a.a(playtimeCampaignStatusArr);
        }

        public PlaytimeCampaignStatus() {
            super(str, i);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static PlaytimeCampaignStatus valueOf(String str) {
            return (PlaytimeCampaignStatus) Enum.valueOf(PlaytimeCampaignStatus.class, str);
        }

        public static PlaytimeCampaignStatus[] values() {
            return (PlaytimeCampaignStatus[]) a.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @JsonClass
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014JX\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\u0014¨\u0006/"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "", "", "exchangeRate", "", "cashbackDescription", "maxLimitPerCampaignUSD", "maxLimitPerCampaignCoins", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "completedRewards", "pendingRewards", "<init>", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;)V", "component1", "()Ljava/lang/Float;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "component6", "copy", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackConfig;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Float;", "getExchangeRate", "b", "Ljava/lang/String;", "getCashbackDescription", "c", "getMaxLimitPerCampaignUSD", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMaxLimitPerCampaignCoins", "e", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "getCompletedRewards", "f", "getPendingRewards", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeCashbackConfig {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Float exchangeRate;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String cashbackDescription;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Float maxLimitPerCampaignUSD;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Float maxLimitPerCampaignCoins;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final PlaytimeCashbackReward completedRewards;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final PlaytimeCashbackReward pendingRewards;

        public PlaytimeCashbackConfig(@Nullable Float f, @Nullable String str, @Nullable Float f2, @Nullable Float f3, @Nullable PlaytimeCashbackReward playtimeCashbackReward, @Nullable PlaytimeCashbackReward playtimeCashbackReward2) {
            this.exchangeRate = f;
            this.cashbackDescription = str;
            this.maxLimitPerCampaignUSD = f2;
            this.maxLimitPerCampaignCoins = f3;
            this.completedRewards = playtimeCashbackReward;
            this.pendingRewards = playtimeCashbackReward2;
        }

        public static PlaytimeCashbackConfig copy$default(PlaytimeCashbackConfig playtimeCashbackConfig, Float f, String str, Float f2, Float f3, PlaytimeCashbackReward playtimeCashbackReward, PlaytimeCashbackReward playtimeCashbackReward2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f = playtimeCashbackConfig.exchangeRate;
            }
            if ((i2 & 2) != 0) {
                str = playtimeCashbackConfig.cashbackDescription;
            }
            if ((i2 & 4) != 0) {
                f2 = playtimeCashbackConfig.maxLimitPerCampaignUSD;
            }
            if ((i2 & 8) != 0) {
                f3 = playtimeCashbackConfig.maxLimitPerCampaignCoins;
            }
            if ((i2 & 16) != 0) {
                playtimeCashbackReward = playtimeCashbackConfig.completedRewards;
            }
            if ((i2 & 32) != 0) {
                playtimeCashbackReward2 = playtimeCashbackConfig.pendingRewards;
            }
            PlaytimeCashbackReward playtimeCashbackReward3 = playtimeCashbackReward2;
            playtimeCashbackConfig.getClass();
            PlaytimeCashbackReward playtimeCashbackReward4 = playtimeCashbackReward;
            Float f4 = f2;
            return new PlaytimeCashbackConfig(f, str, f4, f3, playtimeCashbackReward4, playtimeCashbackReward3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Float getExchangeRate() {
            return this.exchangeRate;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCashbackDescription() {
            return this.cashbackDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getMaxLimitPerCampaignUSD() {
            return this.maxLimitPerCampaignUSD;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Float getMaxLimitPerCampaignCoins() {
            return this.maxLimitPerCampaignCoins;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PlaytimeCashbackReward getCompletedRewards() {
            return this.completedRewards;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final PlaytimeCashbackReward getPendingRewards() {
            return this.pendingRewards;
        }

        @NotNull
        public final PlaytimeCashbackConfig copy(@Nullable Float exchangeRate, @Nullable String cashbackDescription, @Nullable Float maxLimitPerCampaignUSD, @Nullable Float maxLimitPerCampaignCoins, @Nullable PlaytimeCashbackReward completedRewards, @Nullable PlaytimeCashbackReward pendingRewards) {
            return new PlaytimeCashbackConfig(exchangeRate, cashbackDescription, maxLimitPerCampaignUSD, maxLimitPerCampaignCoins, completedRewards, pendingRewards);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeCashbackConfig)) {
                return false;
            }
            PlaytimeCashbackConfig playtimeCashbackConfig = (PlaytimeCashbackConfig) other;
            return Intrinsics.b(this.exchangeRate, playtimeCashbackConfig.exchangeRate) && Intrinsics.b(this.cashbackDescription, playtimeCashbackConfig.cashbackDescription) && Intrinsics.b(this.maxLimitPerCampaignUSD, playtimeCashbackConfig.maxLimitPerCampaignUSD) && Intrinsics.b(this.maxLimitPerCampaignCoins, playtimeCashbackConfig.maxLimitPerCampaignCoins) && Intrinsics.b(this.completedRewards, playtimeCashbackConfig.completedRewards) && Intrinsics.b(this.pendingRewards, playtimeCashbackConfig.pendingRewards);
        }

        @Nullable
        public final String getCashbackDescription() {
            return this.cashbackDescription;
        }

        @Nullable
        public final PlaytimeCashbackReward getCompletedRewards() {
            return this.completedRewards;
        }

        @Nullable
        public final Float getExchangeRate() {
            return this.exchangeRate;
        }

        @Nullable
        public final Float getMaxLimitPerCampaignCoins() {
            return this.maxLimitPerCampaignCoins;
        }

        @Nullable
        public final Float getMaxLimitPerCampaignUSD() {
            return this.maxLimitPerCampaignUSD;
        }

        @Nullable
        public final PlaytimeCashbackReward getPendingRewards() {
            return this.pendingRewards;
        }

        public final int hashCode() {
            Float f = this.exchangeRate;
            int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
            String str = this.cashbackDescription;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Float f2 = this.maxLimitPerCampaignUSD;
            int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
            Float f3 = this.maxLimitPerCampaignCoins;
            int iHashCode4 = (iHashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
            PlaytimeCashbackReward playtimeCashbackReward = this.completedRewards;
            int iHashCode5 = (iHashCode4 + (playtimeCashbackReward == null ? 0 : playtimeCashbackReward.hashCode())) * 31;
            PlaytimeCashbackReward playtimeCashbackReward2 = this.pendingRewards;
            return iHashCode5 + (playtimeCashbackReward2 != null ? playtimeCashbackReward2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "PlaytimeCashbackConfig(exchangeRate=" + this.exchangeRate + ", cashbackDescription=" + this.cashbackDescription + ", maxLimitPerCampaignUSD=" + this.maxLimitPerCampaignUSD + ", maxLimitPerCampaignCoins=" + this.maxLimitPerCampaignCoins + ", completedRewards=" + this.completedRewards + ", pendingRewards=" + this.pendingRewards + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @JsonClass
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "", "", "totalCoins", "", "Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackRewardEvent;", "events", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackReward;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "getTotalCoins", "b", "Ljava/util/List;", "getEvents", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeCashbackReward {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Integer totalCoins;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List events;

        public PlaytimeCashbackReward(@Nullable Integer num, @NotNull List<PlaytimeCashbackRewardEvent> list) {
            list.getClass();
            this.totalCoins = num;
            this.events = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PlaytimeCashbackReward copy$default(PlaytimeCashbackReward playtimeCashbackReward, Integer num, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = playtimeCashbackReward.totalCoins;
            }
            if ((i2 & 2) != 0) {
                list = playtimeCashbackReward.events;
            }
            return playtimeCashbackReward.copy(num, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getTotalCoins() {
            return this.totalCoins;
        }

        @NotNull
        public final List<PlaytimeCashbackRewardEvent> component2() {
            return this.events;
        }

        @NotNull
        public final PlaytimeCashbackReward copy(@Nullable Integer totalCoins, @NotNull List<PlaytimeCashbackRewardEvent> events) {
            events.getClass();
            return new PlaytimeCashbackReward(totalCoins, events);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeCashbackReward)) {
                return false;
            }
            PlaytimeCashbackReward playtimeCashbackReward = (PlaytimeCashbackReward) other;
            return Intrinsics.b(this.totalCoins, playtimeCashbackReward.totalCoins) && Intrinsics.b(this.events, playtimeCashbackReward.events);
        }

        @NotNull
        public final List<PlaytimeCashbackRewardEvent> getEvents() {
            return this.events;
        }

        @Nullable
        public final Integer getTotalCoins() {
            return this.totalCoins;
        }

        public final int hashCode() {
            Integer num = this.totalCoins;
            return this.events.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaytimeCashbackReward(totalCoins=");
            sb.append(this.totalCoins);
            sb.append(", events=");
            return jl5.k(sb, this.events, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @JsonClass
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackRewardEvent;", "", "", "coins", "", "processAt", "receivedAt", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeCashbackRewardEvent;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "getCoins", "b", "Ljava/lang/String;", "getProcessAt", "c", "getReceivedAt", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeCashbackRewardEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Integer coins;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String processAt;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String receivedAt;

        public PlaytimeCashbackRewardEvent(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
            this.coins = num;
            this.processAt = str;
            this.receivedAt = str2;
        }

        public static PlaytimeCashbackRewardEvent copy$default(PlaytimeCashbackRewardEvent playtimeCashbackRewardEvent, Integer num, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = playtimeCashbackRewardEvent.coins;
            }
            if ((i2 & 2) != 0) {
                str = playtimeCashbackRewardEvent.processAt;
            }
            if ((i2 & 4) != 0) {
                str2 = playtimeCashbackRewardEvent.receivedAt;
            }
            playtimeCashbackRewardEvent.getClass();
            return new PlaytimeCashbackRewardEvent(num, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getCoins() {
            return this.coins;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProcessAt() {
            return this.processAt;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReceivedAt() {
            return this.receivedAt;
        }

        @NotNull
        public final PlaytimeCashbackRewardEvent copy(@Nullable Integer coins, @Nullable String processAt, @Nullable String receivedAt) {
            return new PlaytimeCashbackRewardEvent(coins, processAt, receivedAt);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeCashbackRewardEvent)) {
                return false;
            }
            PlaytimeCashbackRewardEvent playtimeCashbackRewardEvent = (PlaytimeCashbackRewardEvent) other;
            return Intrinsics.b(this.coins, playtimeCashbackRewardEvent.coins) && Intrinsics.b(this.processAt, playtimeCashbackRewardEvent.processAt) && Intrinsics.b(this.receivedAt, playtimeCashbackRewardEvent.receivedAt);
        }

        @Nullable
        public final Integer getCoins() {
            return this.coins;
        }

        @Nullable
        public final String getProcessAt() {
            return this.processAt;
        }

        @Nullable
        public final String getReceivedAt() {
            return this.receivedAt;
        }

        public final int hashCode() {
            Integer num = this.coins;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.processAt;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.receivedAt;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaytimeCashbackRewardEvent(coins=");
            sb.append(this.coins);
            sb.append(", processAt=");
            sb.append(this.processAt);
            sb.append(", receivedAt=");
            return ij6.i(')', this.receivedAt, sb);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @JsonClass
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "", "", TJAdUnitConstants.String.PORTRAIT, TJAdUnitConstants.String.LANDSCAPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeMedia;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPortrait", "b", "getLandscape", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeMedia {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String portrait;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String landscape;

        public PlaytimeMedia(@Nullable String str, @Nullable String str2) {
            this.portrait = str;
            this.landscape = str2;
        }

        public static PlaytimeMedia copy$default(PlaytimeMedia playtimeMedia, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = playtimeMedia.portrait;
            }
            if ((i2 & 2) != 0) {
                str2 = playtimeMedia.landscape;
            }
            playtimeMedia.getClass();
            return new PlaytimeMedia(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPortrait() {
            return this.portrait;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLandscape() {
            return this.landscape;
        }

        @NotNull
        public final PlaytimeMedia copy(@Nullable String portrait, @Nullable String landscape) {
            return new PlaytimeMedia(portrait, landscape);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeMedia)) {
                return false;
            }
            PlaytimeMedia playtimeMedia = (PlaytimeMedia) other;
            return Intrinsics.b(this.portrait, playtimeMedia.portrait) && Intrinsics.b(this.landscape, playtimeMedia.landscape);
        }

        @Nullable
        public final String getLandscape() {
            return this.landscape;
        }

        @Nullable
        public final String getPortrait() {
            return this.portrait;
        }

        public final int hashCode() {
            String str = this.portrait;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.landscape;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaytimeMedia(portrait=");
            sb.append(this.portrait);
            sb.append(", landscape=");
            return ij6.i(')', this.landscape, sb);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @JsonClass
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010\r¨\u0006,"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "", "", "name", "promotionDescription", "", "boostFactor", "startTime", "endTime", "targetingType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Float;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimePromotion;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "getPromotionDescription", "c", "Ljava/lang/Float;", "getBoostFactor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getStartTime", "e", "getEndTime", "f", "getTargetingType", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimePromotion {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String promotionDescription;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Float boostFactor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String startTime;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String endTime;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final String targetingType;

        public PlaytimePromotion(@Nullable String str, @Nullable String str2, @Nullable Float f, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.name = str;
            this.promotionDescription = str2;
            this.boostFactor = f;
            this.startTime = str3;
            this.endTime = str4;
            this.targetingType = str5;
        }

        public static PlaytimePromotion copy$default(PlaytimePromotion playtimePromotion, String str, String str2, Float f, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = playtimePromotion.name;
            }
            if ((i2 & 2) != 0) {
                str2 = playtimePromotion.promotionDescription;
            }
            if ((i2 & 4) != 0) {
                f = playtimePromotion.boostFactor;
            }
            if ((i2 & 8) != 0) {
                str3 = playtimePromotion.startTime;
            }
            if ((i2 & 16) != 0) {
                str4 = playtimePromotion.endTime;
            }
            if ((i2 & 32) != 0) {
                str5 = playtimePromotion.targetingType;
            }
            String str6 = str5;
            playtimePromotion.getClass();
            String str7 = str4;
            Float f2 = f;
            return new PlaytimePromotion(str, str2, f2, str3, str7, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPromotionDescription() {
            return this.promotionDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getBoostFactor() {
            return this.boostFactor;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStartTime() {
            return this.startTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTargetingType() {
            return this.targetingType;
        }

        @NotNull
        public final PlaytimePromotion copy(@Nullable String name, @Nullable String promotionDescription, @Nullable Float boostFactor, @Nullable String startTime, @Nullable String endTime, @Nullable String targetingType) {
            return new PlaytimePromotion(name, promotionDescription, boostFactor, startTime, endTime, targetingType);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimePromotion)) {
                return false;
            }
            PlaytimePromotion playtimePromotion = (PlaytimePromotion) other;
            return Intrinsics.b(this.name, playtimePromotion.name) && Intrinsics.b(this.promotionDescription, playtimePromotion.promotionDescription) && Intrinsics.b(this.boostFactor, playtimePromotion.boostFactor) && Intrinsics.b(this.startTime, playtimePromotion.startTime) && Intrinsics.b(this.endTime, playtimePromotion.endTime) && Intrinsics.b(this.targetingType, playtimePromotion.targetingType);
        }

        @Nullable
        public final Float getBoostFactor() {
            return this.boostFactor;
        }

        @Nullable
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getPromotionDescription() {
            return this.promotionDescription;
        }

        @Nullable
        public final String getStartTime() {
            return this.startTime;
        }

        @Nullable
        public final String getTargetingType() {
            return this.targetingType;
        }

        public final int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.promotionDescription;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Float f = this.boostFactor;
            int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
            String str3 = this.startTime;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.endTime;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.targetingType;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaytimePromotion(name=");
            sb.append(this.name);
            sb.append(", promotionDescription=");
            sb.append(this.promotionDescription);
            sb.append(", boostFactor=");
            sb.append(this.boostFactor);
            sb.append(", startTime=");
            sb.append(this.startTime);
            sb.append(", endTime=");
            sb.append(this.endTime);
            sb.append(", targetingType=");
            return ij6.i(')', this.targetingType, sb);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @JsonClass
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b@\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0017JÀ\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0017J\u0010\u0010,\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b,\u0010\u001eJ\u001a\u0010.\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b9\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u00101\u001a\u0004\b@\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bA\u00106\u001a\u0004\bB\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bD\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bE\u00106\u001a\u0004\bF\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bG\u00106\u001a\u0004\bH\u0010\u001aR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bI\u00106\u001a\u0004\bJ\u0010\u001aR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b\u0011\u0010&R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bM\u0010L\u001a\u0004\b\u0012\u0010&R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bN\u00101\u001a\u0004\bO\u0010\u0017¨\u0006P"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardAction;", "", "", "name", "taskDescription", "", AppLovinEventTypes.USER_COMPLETED_LEVEL, "taskType", "playDuration", "amount", "rewardedAt", "rewardsCount", "completedRewards", "timedCoinsDuration", "timedCoins", "originalCoins", "", "isTimed", "isRewardedForPromotion", "boosterExpiresAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "()I", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/lang/Boolean;", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardAction;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "getTaskDescription", "c", "Ljava/lang/Integer;", "getLevel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTaskType", "e", "getPlayDuration", "f", "I", "getAmount", "g", "getRewardedAt", "h", "getRewardsCount", "i", "getCompletedRewards", "j", "getTimedCoinsDuration", CampaignEx.JSON_KEY_AD_K, "getTimedCoins", "l", "getOriginalCoins", "m", "Ljava/lang/Boolean;", "n", "o", "getBoosterExpiresAt", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeRewardAction {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String taskDescription;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Integer level;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String taskType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Integer playDuration;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final int amount;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String rewardedAt;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public final Integer rewardsCount;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        public final Integer completedRewards;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Integer timedCoinsDuration;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Integer timedCoins;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final Integer originalCoins;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Boolean isTimed;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final Boolean isRewardedForPromotion;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final String boosterExpiresAt;

        public PlaytimeRewardAction(@Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull String str3, @Nullable Integer num2, int i2, @Nullable String str4, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str5) {
            str3.getClass();
            this.name = str;
            this.taskDescription = str2;
            this.level = num;
            this.taskType = str3;
            this.playDuration = num2;
            this.amount = i2;
            this.rewardedAt = str4;
            this.rewardsCount = num3;
            this.completedRewards = num4;
            this.timedCoinsDuration = num5;
            this.timedCoins = num6;
            this.originalCoins = num7;
            this.isTimed = bool;
            this.isRewardedForPromotion = bool2;
            this.boosterExpiresAt = str5;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Integer getTimedCoinsDuration() {
            return this.timedCoinsDuration;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getTimedCoins() {
            return this.timedCoins;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getOriginalCoins() {
            return this.originalCoins;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Boolean getIsTimed() {
            return this.isTimed;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Boolean getIsRewardedForPromotion() {
            return this.isRewardedForPromotion;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getBoosterExpiresAt() {
            return this.boosterExpiresAt;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTaskDescription() {
            return this.taskDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getLevel() {
            return this.level;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTaskType() {
            return this.taskType;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getPlayDuration() {
            return this.playDuration;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getAmount() {
            return this.amount;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getRewardedAt() {
            return this.rewardedAt;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getRewardsCount() {
            return this.rewardsCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Integer getCompletedRewards() {
            return this.completedRewards;
        }

        @NotNull
        public final PlaytimeRewardAction copy(@Nullable String name, @Nullable String taskDescription, @Nullable Integer level, @NotNull String taskType, @Nullable Integer playDuration, int amount, @Nullable String rewardedAt, @Nullable Integer rewardsCount, @Nullable Integer completedRewards, @Nullable Integer timedCoinsDuration, @Nullable Integer timedCoins, @Nullable Integer originalCoins, @Nullable Boolean isTimed, @Nullable Boolean isRewardedForPromotion, @Nullable String boosterExpiresAt) {
            taskType.getClass();
            return new PlaytimeRewardAction(name, taskDescription, level, taskType, playDuration, amount, rewardedAt, rewardsCount, completedRewards, timedCoinsDuration, timedCoins, originalCoins, isTimed, isRewardedForPromotion, boosterExpiresAt);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeRewardAction)) {
                return false;
            }
            PlaytimeRewardAction playtimeRewardAction = (PlaytimeRewardAction) other;
            return Intrinsics.b(this.name, playtimeRewardAction.name) && Intrinsics.b(this.taskDescription, playtimeRewardAction.taskDescription) && Intrinsics.b(this.level, playtimeRewardAction.level) && Intrinsics.b(this.taskType, playtimeRewardAction.taskType) && Intrinsics.b(this.playDuration, playtimeRewardAction.playDuration) && this.amount == playtimeRewardAction.amount && Intrinsics.b(this.rewardedAt, playtimeRewardAction.rewardedAt) && Intrinsics.b(this.rewardsCount, playtimeRewardAction.rewardsCount) && Intrinsics.b(this.completedRewards, playtimeRewardAction.completedRewards) && Intrinsics.b(this.timedCoinsDuration, playtimeRewardAction.timedCoinsDuration) && Intrinsics.b(this.timedCoins, playtimeRewardAction.timedCoins) && Intrinsics.b(this.originalCoins, playtimeRewardAction.originalCoins) && Intrinsics.b(this.isTimed, playtimeRewardAction.isTimed) && Intrinsics.b(this.isRewardedForPromotion, playtimeRewardAction.isRewardedForPromotion) && Intrinsics.b(this.boosterExpiresAt, playtimeRewardAction.boosterExpiresAt);
        }

        public final int getAmount() {
            return this.amount;
        }

        @Nullable
        public final String getBoosterExpiresAt() {
            return this.boosterExpiresAt;
        }

        @Nullable
        public final Integer getCompletedRewards() {
            return this.completedRewards;
        }

        @Nullable
        public final Integer getLevel() {
            return this.level;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final Integer getOriginalCoins() {
            return this.originalCoins;
        }

        @Nullable
        public final Integer getPlayDuration() {
            return this.playDuration;
        }

        @Nullable
        public final String getRewardedAt() {
            return this.rewardedAt;
        }

        @Nullable
        public final Integer getRewardsCount() {
            return this.rewardsCount;
        }

        @Nullable
        public final String getTaskDescription() {
            return this.taskDescription;
        }

        @NotNull
        public final String getTaskType() {
            return this.taskType;
        }

        @Nullable
        public final Integer getTimedCoins() {
            return this.timedCoins;
        }

        @Nullable
        public final Integer getTimedCoinsDuration() {
            return this.timedCoinsDuration;
        }

        public final int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.taskDescription;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.level;
            int iD = y02.d((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.taskType);
            Integer num2 = this.playDuration;
            int iD2 = ij6.d(this.amount, (iD + (num2 == null ? 0 : num2.hashCode())) * 31, 31);
            String str3 = this.rewardedAt;
            int iHashCode3 = (iD2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num3 = this.rewardsCount;
            int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.completedRewards;
            int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.timedCoinsDuration;
            int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.timedCoins;
            int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
            Integer num7 = this.originalCoins;
            int iHashCode8 = (iHashCode7 + (num7 == null ? 0 : num7.hashCode())) * 31;
            Boolean bool = this.isTimed;
            int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isRewardedForPromotion;
            int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str4 = this.boosterExpiresAt;
            return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
        }

        @Nullable
        public final Boolean isRewardedForPromotion() {
            return this.isRewardedForPromotion;
        }

        @Nullable
        public final Boolean isTimed() {
            return this.isTimed;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaytimeRewardAction(name=");
            sb.append(this.name);
            sb.append(", taskDescription=");
            sb.append(this.taskDescription);
            sb.append(", level=");
            sb.append(this.level);
            sb.append(", taskType=");
            sb.append(this.taskType);
            sb.append(", playDuration=");
            sb.append(this.playDuration);
            sb.append(", amount=");
            sb.append(this.amount);
            sb.append(", rewardedAt=");
            sb.append(this.rewardedAt);
            sb.append(", rewardsCount=");
            sb.append(this.rewardsCount);
            sb.append(", completedRewards=");
            sb.append(this.completedRewards);
            sb.append(", timedCoinsDuration=");
            sb.append(this.timedCoinsDuration);
            sb.append(", timedCoins=");
            sb.append(this.timedCoins);
            sb.append(", originalCoins=");
            sb.append(this.originalCoins);
            sb.append(", isTimed=");
            sb.append(this.isTimed);
            sb.append(", isRewardedForPromotion=");
            sb.append(this.isRewardedForPromotion);
            sb.append(", boosterExpiresAt=");
            return ij6.i(')', this.boosterExpiresAt, sb);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @JsonClass
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010JX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010\u0010¨\u0006+"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardActionMultiplier;", "", "", "eventName", "eventDescription", "", "multiplierFactorPercentage", "multiplierLevels", NotificationCompat.CATEGORY_STATUS, "usedLevels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lio/adjoe/sdk/studio/PlaytimeCampaign$PlaytimeRewardActionMultiplier;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEventName", "b", "getEventDescription", "c", "Ljava/lang/Integer;", "getMultiplierFactorPercentage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMultiplierLevels", "e", "getStatus", "f", "getUsedLevels", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaytimeRewardActionMultiplier {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String eventName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String eventDescription;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Integer multiplierFactorPercentage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Integer multiplierLevels;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String status;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Integer usedLevels;

        public PlaytimeRewardActionMultiplier(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable String str3, @Nullable Integer num3) {
            this.eventName = str;
            this.eventDescription = str2;
            this.multiplierFactorPercentage = num;
            this.multiplierLevels = num2;
            this.status = str3;
            this.usedLevels = num3;
        }

        public static PlaytimeRewardActionMultiplier copy$default(PlaytimeRewardActionMultiplier playtimeRewardActionMultiplier, String str, String str2, Integer num, Integer num2, String str3, Integer num3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = playtimeRewardActionMultiplier.eventName;
            }
            if ((i2 & 2) != 0) {
                str2 = playtimeRewardActionMultiplier.eventDescription;
            }
            if ((i2 & 4) != 0) {
                num = playtimeRewardActionMultiplier.multiplierFactorPercentage;
            }
            if ((i2 & 8) != 0) {
                num2 = playtimeRewardActionMultiplier.multiplierLevels;
            }
            if ((i2 & 16) != 0) {
                str3 = playtimeRewardActionMultiplier.status;
            }
            if ((i2 & 32) != 0) {
                num3 = playtimeRewardActionMultiplier.usedLevels;
            }
            Integer num4 = num3;
            playtimeRewardActionMultiplier.getClass();
            String str4 = str3;
            Integer num5 = num;
            return new PlaytimeRewardActionMultiplier(str, str2, num5, num2, str4, num4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEventDescription() {
            return this.eventDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getMultiplierFactorPercentage() {
            return this.multiplierFactorPercentage;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getMultiplierLevels() {
            return this.multiplierLevels;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getUsedLevels() {
            return this.usedLevels;
        }

        @NotNull
        public final PlaytimeRewardActionMultiplier copy(@Nullable String eventName, @Nullable String eventDescription, @Nullable Integer multiplierFactorPercentage, @Nullable Integer multiplierLevels, @Nullable String status, @Nullable Integer usedLevels) {
            return new PlaytimeRewardActionMultiplier(eventName, eventDescription, multiplierFactorPercentage, multiplierLevels, status, usedLevels);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaytimeRewardActionMultiplier)) {
                return false;
            }
            PlaytimeRewardActionMultiplier playtimeRewardActionMultiplier = (PlaytimeRewardActionMultiplier) other;
            return Intrinsics.b(this.eventName, playtimeRewardActionMultiplier.eventName) && Intrinsics.b(this.eventDescription, playtimeRewardActionMultiplier.eventDescription) && Intrinsics.b(this.multiplierFactorPercentage, playtimeRewardActionMultiplier.multiplierFactorPercentage) && Intrinsics.b(this.multiplierLevels, playtimeRewardActionMultiplier.multiplierLevels) && Intrinsics.b(this.status, playtimeRewardActionMultiplier.status) && Intrinsics.b(this.usedLevels, playtimeRewardActionMultiplier.usedLevels);
        }

        @Nullable
        public final String getEventDescription() {
            return this.eventDescription;
        }

        @Nullable
        public final String getEventName() {
            return this.eventName;
        }

        @Nullable
        public final Integer getMultiplierFactorPercentage() {
            return this.multiplierFactorPercentage;
        }

        @Nullable
        public final Integer getMultiplierLevels() {
            return this.multiplierLevels;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        public final Integer getUsedLevels() {
            return this.usedLevels;
        }

        public final int hashCode() {
            String str = this.eventName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eventDescription;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.multiplierFactorPercentage;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.multiplierLevels;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str3 = this.status;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num3 = this.usedLevels;
            return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaytimeRewardActionMultiplier(eventName=");
            sb.append(this.eventName);
            sb.append(", eventDescription=");
            sb.append(this.eventDescription);
            sb.append(", multiplierFactorPercentage=");
            sb.append(this.multiplierFactorPercentage);
            sb.append(", multiplierLevels=");
            sb.append(this.multiplierLevels);
            sb.append(", status=");
            sb.append(this.status);
            sb.append(", usedLevels=");
            return qub.i(sb, this.usedLevels, ')');
        }
    }

    public PlaytimeCampaign(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable String str7, @Nullable String str8, @Nullable EventConfig eventConfig, @Nullable String str9, @Nullable String str10, @Nullable Integer num2, @Nullable Float f, @Nullable PlaytimeMedia playtimeMedia, @Nullable PlaytimeMedia playtimeMedia2, @Nullable String str11, @Nullable PlaytimePromotion playtimePromotion, boolean z, @NotNull PlaytimeCampaignStatus playtimeCampaignStatus, boolean z2, float f2) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        playtimeCampaignStatus.getClass();
        this.campaignUUID = str;
        this.appName = str2;
        this.appDescription = str3;
        this.appID = str4;
        this.installedAt = str5;
        this.uninstalledAt = str6;
        this.rewardingExpiresAfter = num;
        this.rewardingExpiresAt = str7;
        this.campaignExpiresAt = str8;
        this.eventConfig = eventConfig;
        this.appCategory = str9;
        this.campaignType = str10;
        this.featuredPosition = num2;
        this.score = f;
        this.image = playtimeMedia;
        this.video = playtimeMedia2;
        this.iconImage = str11;
        this.promotion = playtimePromotion;
        this.isCompleted = z;
        this.status = playtimeCampaignStatus;
        this.isCpa = z2;
        this.cpa = f2;
    }

    public static /* synthetic */ PlaytimeCampaign copy$default(PlaytimeCampaign playtimeCampaign, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, EventConfig eventConfig, String str9, String str10, Integer num2, Float f, PlaytimeMedia playtimeMedia, PlaytimeMedia playtimeMedia2, String str11, PlaytimePromotion playtimePromotion, boolean z, PlaytimeCampaignStatus playtimeCampaignStatus, boolean z2, float f2, int i2, Object obj) {
        float f3;
        boolean z3;
        String str12 = (i2 & 1) != 0 ? playtimeCampaign.campaignUUID : str;
        String str13 = (i2 & 2) != 0 ? playtimeCampaign.appName : str2;
        String str14 = (i2 & 4) != 0 ? playtimeCampaign.appDescription : str3;
        String str15 = (i2 & 8) != 0 ? playtimeCampaign.appID : str4;
        String str16 = (i2 & 16) != 0 ? playtimeCampaign.installedAt : str5;
        String str17 = (i2 & 32) != 0 ? playtimeCampaign.uninstalledAt : str6;
        Integer num3 = (i2 & 64) != 0 ? playtimeCampaign.rewardingExpiresAfter : num;
        String str18 = (i2 & 128) != 0 ? playtimeCampaign.rewardingExpiresAt : str7;
        String str19 = (i2 & 256) != 0 ? playtimeCampaign.campaignExpiresAt : str8;
        EventConfig eventConfig2 = (i2 & 512) != 0 ? playtimeCampaign.eventConfig : eventConfig;
        String str20 = (i2 & 1024) != 0 ? playtimeCampaign.appCategory : str9;
        String str21 = (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? playtimeCampaign.campaignType : str10;
        Integer num4 = (i2 & 4096) != 0 ? playtimeCampaign.featuredPosition : num2;
        Float f4 = (i2 & 8192) != 0 ? playtimeCampaign.score : f;
        String str22 = str12;
        PlaytimeMedia playtimeMedia3 = (i2 & 16384) != 0 ? playtimeCampaign.image : playtimeMedia;
        PlaytimeMedia playtimeMedia4 = (i2 & 32768) != 0 ? playtimeCampaign.video : playtimeMedia2;
        String str23 = (i2 & 65536) != 0 ? playtimeCampaign.iconImage : str11;
        PlaytimePromotion playtimePromotion2 = (i2 & 131072) != 0 ? playtimeCampaign.promotion : playtimePromotion;
        boolean z4 = (i2 & 262144) != 0 ? playtimeCampaign.isCompleted : z;
        PlaytimeCampaignStatus playtimeCampaignStatus2 = (i2 & 524288) != 0 ? playtimeCampaign.status : playtimeCampaignStatus;
        boolean z5 = (i2 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? playtimeCampaign.isCpa : z2;
        if ((i2 & 2097152) != 0) {
            z3 = z5;
            f3 = playtimeCampaign.cpa;
        } else {
            f3 = f2;
            z3 = z5;
        }
        return playtimeCampaign.copy(str22, str13, str14, str15, str16, str17, num3, str18, str19, eventConfig2, str20, str21, num4, f4, playtimeMedia3, playtimeMedia4, str23, playtimePromotion2, z4, playtimeCampaignStatus2, z3, f3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCampaignUUID() {
        return this.campaignUUID;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final EventConfig getEventConfig() {
        return this.eventConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAppCategory() {
        return this.appCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCampaignType() {
        return this.campaignType;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getFeaturedPosition() {
        return this.featuredPosition;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Float getScore() {
        return this.score;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final PlaytimeMedia getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final PlaytimeMedia getVideo() {
        return this.video;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getIconImage() {
        return this.iconImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final PlaytimePromotion getPromotion() {
        return this.promotion;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final PlaytimeCampaignStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsCpa() {
        return this.isCpa;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final float getCpa() {
        return this.cpa;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppDescription() {
        return this.appDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppID() {
        return this.appID;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInstalledAt() {
        return this.installedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUninstalledAt() {
        return this.uninstalledAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getRewardingExpiresAfter() {
        return this.rewardingExpiresAfter;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRewardingExpiresAt() {
        return this.rewardingExpiresAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCampaignExpiresAt() {
        return this.campaignExpiresAt;
    }

    @NotNull
    public final PlaytimeCampaign copy(@Nullable String campaignUUID, @NotNull String appName, @NotNull String appDescription, @NotNull String appID, @Nullable String installedAt, @Nullable String uninstalledAt, @Nullable Integer rewardingExpiresAfter, @Nullable String rewardingExpiresAt, @Nullable String campaignExpiresAt, @Nullable EventConfig eventConfig, @Nullable String appCategory, @Nullable String campaignType, @Nullable Integer featuredPosition, @Nullable Float score, @Nullable PlaytimeMedia image, @Nullable PlaytimeMedia video, @Nullable String iconImage, @Nullable PlaytimePromotion promotion, boolean isCompleted, @NotNull PlaytimeCampaignStatus status, boolean isCpa, float cpa) {
        appName.getClass();
        appDescription.getClass();
        appID.getClass();
        status.getClass();
        return new PlaytimeCampaign(campaignUUID, appName, appDescription, appID, installedAt, uninstalledAt, rewardingExpiresAfter, rewardingExpiresAt, campaignExpiresAt, eventConfig, appCategory, campaignType, featuredPosition, score, image, video, iconImage, promotion, isCompleted, status, isCpa, cpa);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeCampaign)) {
            return false;
        }
        PlaytimeCampaign playtimeCampaign = (PlaytimeCampaign) other;
        return Intrinsics.b(this.campaignUUID, playtimeCampaign.campaignUUID) && Intrinsics.b(this.appName, playtimeCampaign.appName) && Intrinsics.b(this.appDescription, playtimeCampaign.appDescription) && Intrinsics.b(this.appID, playtimeCampaign.appID) && Intrinsics.b(this.installedAt, playtimeCampaign.installedAt) && Intrinsics.b(this.uninstalledAt, playtimeCampaign.uninstalledAt) && Intrinsics.b(this.rewardingExpiresAfter, playtimeCampaign.rewardingExpiresAfter) && Intrinsics.b(this.rewardingExpiresAt, playtimeCampaign.rewardingExpiresAt) && Intrinsics.b(this.campaignExpiresAt, playtimeCampaign.campaignExpiresAt) && Intrinsics.b(this.eventConfig, playtimeCampaign.eventConfig) && Intrinsics.b(this.appCategory, playtimeCampaign.appCategory) && Intrinsics.b(this.campaignType, playtimeCampaign.campaignType) && Intrinsics.b(this.featuredPosition, playtimeCampaign.featuredPosition) && Intrinsics.b(this.score, playtimeCampaign.score) && Intrinsics.b(this.image, playtimeCampaign.image) && Intrinsics.b(this.video, playtimeCampaign.video) && Intrinsics.b(this.iconImage, playtimeCampaign.iconImage) && Intrinsics.b(this.promotion, playtimeCampaign.promotion) && this.isCompleted == playtimeCampaign.isCompleted && this.status == playtimeCampaign.status && this.isCpa == playtimeCampaign.isCpa && Float.compare(this.cpa, playtimeCampaign.cpa) == 0;
    }

    @Nullable
    public final String getAppCategory() {
        return this.appCategory;
    }

    @NotNull
    public final String getAppDescription() {
        return this.appDescription;
    }

    @NotNull
    public final String getAppID() {
        return this.appID;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @Nullable
    public final String getCampaignExpiresAt() {
        return this.campaignExpiresAt;
    }

    @Nullable
    public final String getCampaignType() {
        return this.campaignType;
    }

    @Nullable
    public final String getCampaignUUID() {
        return this.campaignUUID;
    }

    public final float getCpa() {
        return this.cpa;
    }

    @Nullable
    public final EventConfig getEventConfig() {
        return this.eventConfig;
    }

    @Nullable
    public final Integer getFeaturedPosition() {
        return this.featuredPosition;
    }

    @Nullable
    public final String getIconImage() {
        return this.iconImage;
    }

    @Nullable
    public final PlaytimeMedia getImage() {
        return this.image;
    }

    @Nullable
    public final String getInstalledAt() {
        return this.installedAt;
    }

    @Nullable
    public final PlaytimePromotion getPromotion() {
        return this.promotion;
    }

    @Nullable
    public final Integer getRewardingExpiresAfter() {
        return this.rewardingExpiresAfter;
    }

    @Nullable
    public final String getRewardingExpiresAt() {
        return this.rewardingExpiresAt;
    }

    @Nullable
    public final Float getScore() {
        return this.score;
    }

    @NotNull
    public final PlaytimeCampaignStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getUninstalledAt() {
        return this.uninstalledAt;
    }

    @Nullable
    public final PlaytimeMedia getVideo() {
        return this.video;
    }

    public final int hashCode() {
        String str = this.campaignUUID;
        int iD = y02.d(y02.d(y02.d((str == null ? 0 : str.hashCode()) * 31, 31, this.appName), 31, this.appDescription), 31, this.appID);
        String str2 = this.installedAt;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uninstalledAt;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.rewardingExpiresAfter;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.rewardingExpiresAt;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.campaignExpiresAt;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        EventConfig eventConfig = this.eventConfig;
        int iHashCode6 = (iHashCode5 + (eventConfig == null ? 0 : eventConfig.hashCode())) * 31;
        String str6 = this.appCategory;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.campaignType;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.featuredPosition;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f = this.score;
        int iHashCode10 = (iHashCode9 + (f == null ? 0 : f.hashCode())) * 31;
        PlaytimeMedia playtimeMedia = this.image;
        int iHashCode11 = (iHashCode10 + (playtimeMedia == null ? 0 : playtimeMedia.hashCode())) * 31;
        PlaytimeMedia playtimeMedia2 = this.video;
        int iHashCode12 = (iHashCode11 + (playtimeMedia2 == null ? 0 : playtimeMedia2.hashCode())) * 31;
        String str8 = this.iconImage;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PlaytimePromotion playtimePromotion = this.promotion;
        return Float.hashCode(this.cpa) + qub.a((this.status.hashCode() + qub.a((iHashCode13 + (playtimePromotion != null ? playtimePromotion.hashCode() : 0)) * 31, 31, this.isCompleted)) * 31, 31, this.isCpa);
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final boolean isCpa() {
        return this.isCpa;
    }

    public final void setCampaignUUID(@Nullable String str) {
        this.campaignUUID = str;
    }

    public final void setStatus(@NotNull PlaytimeCampaignStatus playtimeCampaignStatus) {
        playtimeCampaignStatus.getClass();
        this.status = playtimeCampaignStatus;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeCampaign(campaignUUID=");
        sb.append(this.campaignUUID);
        sb.append(", appName=");
        sb.append(this.appName);
        sb.append(", appDescription=");
        sb.append(this.appDescription);
        sb.append(", appID=");
        sb.append(this.appID);
        sb.append(", installedAt=");
        sb.append(this.installedAt);
        sb.append(", uninstalledAt=");
        sb.append(this.uninstalledAt);
        sb.append(", rewardingExpiresAfter=");
        sb.append(this.rewardingExpiresAfter);
        sb.append(", rewardingExpiresAt=");
        sb.append(this.rewardingExpiresAt);
        sb.append(", campaignExpiresAt=");
        sb.append(this.campaignExpiresAt);
        sb.append(", eventConfig=");
        sb.append(this.eventConfig);
        sb.append(", appCategory=");
        sb.append(this.appCategory);
        sb.append(", campaignType=");
        sb.append(this.campaignType);
        sb.append(", featuredPosition=");
        sb.append(this.featuredPosition);
        sb.append(", score=");
        sb.append(this.score);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(", video=");
        sb.append(this.video);
        sb.append(", iconImage=");
        sb.append(this.iconImage);
        sb.append(", promotion=");
        sb.append(this.promotion);
        sb.append(", isCompleted=");
        sb.append(this.isCompleted);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", isCpa=");
        sb.append(this.isCpa);
        sb.append(", cpa=");
        return ij6.p(sb, this.cpa, ')');
    }
}
