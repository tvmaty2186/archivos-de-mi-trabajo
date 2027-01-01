package com.newleaf.app.android.victor.fcm;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\bR\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B©\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J«\u0002\u0010V\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010ZHÖ\u0083\u0004J\n\u0010[\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\\\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010#R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010#R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010!R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010!R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010!R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010!¨\u0006]"}, d2 = {"Lcom/newleaf/app/android/victor/fcm/FcmPushParam;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "messageId", "", "fromType", "", "jumpType", "bookId", "bookType", "chapterId", "url", "shelfId", "activityVersion", "activityId", "jumpShelfId", "rankingPeriod", "shelfName", "ruleStyle", "rankingRule", "bookShelfType", "hallChannelId", "backChannelId", "hallChannelId2", "backChannelId2", "reportInfo", "backPage", "pushFlag", "voteId", "rankId", "playlistId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getFromType", "()I", "getJumpType", "getBookId", "getBookType", "getChapterId", "getUrl", "getShelfId", "getActivityVersion", "getActivityId", "getJumpShelfId", "getRankingPeriod", "getShelfName", "getRuleStyle", "getRankingRule", "getBookShelfType", "getHallChannelId", "getBackChannelId", "getHallChannelId2", "getBackChannelId2", "getReportInfo", "getBackPage", "getPushFlag", "getVoteId", "getRankId", "getPlaylistId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FcmPushParam extends BaseBean {

    @Nullable
    private final String activityId;

    @Nullable
    private final String activityVersion;
    private final int backChannelId;

    @Nullable
    private final String backChannelId2;
    private final int backPage;

    @Nullable
    private final String bookId;

    @Nullable
    private final String bookShelfType;
    private final int bookType;

    @Nullable
    private final String chapterId;
    private final int fromType;
    private final int hallChannelId;

    @Nullable
    private final String hallChannelId2;
    private final int jumpShelfId;

    @Nullable
    private final String jumpType;

    @NotNull
    private final String messageId;

    @Nullable
    private final String playlistId;

    @Nullable
    private final String pushFlag;

    @Nullable
    private final String rankId;
    private final int rankingPeriod;
    private final int rankingRule;

    @Nullable
    private final String reportInfo;
    private final int ruleStyle;
    private final int shelfId;

    @Nullable
    private final String shelfName;

    @Nullable
    private final String url;

    @Nullable
    private final String voteId;

    public /* synthetic */ FcmPushParam(String str, int i2, String str2, String str3, int i3, String str4, String str5, int i4, String str6, String str7, int i5, int i6, String str8, int i7, int i8, String str9, int i9, int i10, String str10, String str11, String str12, int i11, String str13, String str14, String str15, String str16, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? 0 : i2, (i12 & 4) != 0 ? null : str2, (i12 & 8) != 0 ? null : str3, (i12 & 16) != 0 ? 0 : i3, (i12 & 32) != 0 ? null : str4, (i12 & 64) != 0 ? null : str5, (i12 & 128) != 0 ? 0 : i4, (i12 & 256) != 0 ? null : str6, (i12 & 512) != 0 ? null : str7, (i12 & 1024) != 0 ? 0 : i5, (i12 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i6, (i12 & 4096) != 0 ? null : str8, (i12 & 8192) != 0 ? 19 : i7, (i12 & 16384) != 0 ? 87 : i8, (i12 & 32768) != 0 ? null : str9, (i12 & 65536) != 0 ? -1 : i9, (i12 & 131072) == 0 ? i10 : -1, (i12 & 262144) != 0 ? null : str10, (i12 & 524288) != 0 ? null : str11, (i12 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : str12, (i12 & 2097152) != 0 ? 0 : i11, (i12 & 4194304) != 0 ? null : str13, (i12 & 8388608) != 0 ? null : str14, (i12 & 16777216) != 0 ? null : str15, (i12 & 33554432) != 0 ? null : str16);
    }

    public static /* synthetic */ FcmPushParam copy$default(FcmPushParam fcmPushParam, String str, int i2, String str2, String str3, int i3, String str4, String str5, int i4, String str6, String str7, int i5, int i6, String str8, int i7, int i8, String str9, int i9, int i10, String str10, String str11, String str12, int i11, String str13, String str14, String str15, String str16, int i12, Object obj) {
        String str17;
        String str18;
        String str19 = (i12 & 1) != 0 ? fcmPushParam.messageId : str;
        int i13 = (i12 & 2) != 0 ? fcmPushParam.fromType : i2;
        String str20 = (i12 & 4) != 0 ? fcmPushParam.jumpType : str2;
        String str21 = (i12 & 8) != 0 ? fcmPushParam.bookId : str3;
        int i14 = (i12 & 16) != 0 ? fcmPushParam.bookType : i3;
        String str22 = (i12 & 32) != 0 ? fcmPushParam.chapterId : str4;
        String str23 = (i12 & 64) != 0 ? fcmPushParam.url : str5;
        int i15 = (i12 & 128) != 0 ? fcmPushParam.shelfId : i4;
        String str24 = (i12 & 256) != 0 ? fcmPushParam.activityVersion : str6;
        String str25 = (i12 & 512) != 0 ? fcmPushParam.activityId : str7;
        int i16 = (i12 & 1024) != 0 ? fcmPushParam.jumpShelfId : i5;
        int i17 = (i12 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? fcmPushParam.rankingPeriod : i6;
        String str26 = (i12 & 4096) != 0 ? fcmPushParam.shelfName : str8;
        int i18 = (i12 & 8192) != 0 ? fcmPushParam.ruleStyle : i7;
        String str27 = str19;
        int i19 = (i12 & 16384) != 0 ? fcmPushParam.rankingRule : i8;
        String str28 = (i12 & 32768) != 0 ? fcmPushParam.bookShelfType : str9;
        int i20 = (i12 & 65536) != 0 ? fcmPushParam.hallChannelId : i9;
        int i21 = (i12 & 131072) != 0 ? fcmPushParam.backChannelId : i10;
        String str29 = (i12 & 262144) != 0 ? fcmPushParam.hallChannelId2 : str10;
        String str30 = (i12 & 524288) != 0 ? fcmPushParam.backChannelId2 : str11;
        String str31 = (i12 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? fcmPushParam.reportInfo : str12;
        int i22 = (i12 & 2097152) != 0 ? fcmPushParam.backPage : i11;
        String str32 = (i12 & 4194304) != 0 ? fcmPushParam.pushFlag : str13;
        String str33 = (i12 & 8388608) != 0 ? fcmPushParam.voteId : str14;
        String str34 = (i12 & 16777216) != 0 ? fcmPushParam.rankId : str15;
        if ((i12 & 33554432) != 0) {
            str18 = str34;
            str17 = fcmPushParam.playlistId;
        } else {
            str17 = str16;
            str18 = str34;
        }
        return fcmPushParam.copy(str27, i13, str20, str21, i14, str22, str23, i15, str24, str25, i16, i17, str26, i18, i19, str28, i20, i21, str29, str30, str31, i22, str32, str33, str18, str17);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getJumpShelfId() {
        return this.jumpShelfId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getRankingPeriod() {
        return this.rankingPeriod;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getShelfName() {
        return this.shelfName;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getRuleStyle() {
        return this.ruleStyle;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getRankingRule() {
        return this.rankingRule;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getBookShelfType() {
        return this.bookShelfType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getHallChannelId() {
        return this.hallChannelId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getBackChannelId() {
        return this.backChannelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getHallChannelId2() {
        return this.hallChannelId2;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFromType() {
        return this.fromType;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getBackChannelId2() {
        return this.backChannelId2;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getReportInfo() {
        return this.reportInfo;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getBackPage() {
        return this.backPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPushFlag() {
        return this.pushFlag;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getVoteId() {
        return this.voteId;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getRankId() {
        return this.rankId;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getPlaylistId() {
        return this.playlistId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJumpType() {
        return this.jumpType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBookType() {
        return this.bookType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getShelfId() {
        return this.shelfId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActivityVersion() {
        return this.activityVersion;
    }

    @NotNull
    public final FcmPushParam copy(@NotNull String messageId, int fromType, @Nullable String jumpType, @Nullable String bookId, int bookType, @Nullable String chapterId, @Nullable String url, int shelfId, @Nullable String activityVersion, @Nullable String activityId, int jumpShelfId, int rankingPeriod, @Nullable String shelfName, int ruleStyle, int rankingRule, @Nullable String bookShelfType, int hallChannelId, int backChannelId, @Nullable String hallChannelId2, @Nullable String backChannelId2, @Nullable String reportInfo, int backPage, @Nullable String pushFlag, @Nullable String voteId, @Nullable String rankId, @Nullable String playlistId) {
        messageId.getClass();
        return new FcmPushParam(messageId, fromType, jumpType, bookId, bookType, chapterId, url, shelfId, activityVersion, activityId, jumpShelfId, rankingPeriod, shelfName, ruleStyle, rankingRule, bookShelfType, hallChannelId, backChannelId, hallChannelId2, backChannelId2, reportInfo, backPage, pushFlag, voteId, rankId, playlistId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FcmPushParam)) {
            return false;
        }
        FcmPushParam fcmPushParam = (FcmPushParam) other;
        return Intrinsics.b(this.messageId, fcmPushParam.messageId) && this.fromType == fcmPushParam.fromType && Intrinsics.b(this.jumpType, fcmPushParam.jumpType) && Intrinsics.b(this.bookId, fcmPushParam.bookId) && this.bookType == fcmPushParam.bookType && Intrinsics.b(this.chapterId, fcmPushParam.chapterId) && Intrinsics.b(this.url, fcmPushParam.url) && this.shelfId == fcmPushParam.shelfId && Intrinsics.b(this.activityVersion, fcmPushParam.activityVersion) && Intrinsics.b(this.activityId, fcmPushParam.activityId) && this.jumpShelfId == fcmPushParam.jumpShelfId && this.rankingPeriod == fcmPushParam.rankingPeriod && Intrinsics.b(this.shelfName, fcmPushParam.shelfName) && this.ruleStyle == fcmPushParam.ruleStyle && this.rankingRule == fcmPushParam.rankingRule && Intrinsics.b(this.bookShelfType, fcmPushParam.bookShelfType) && this.hallChannelId == fcmPushParam.hallChannelId && this.backChannelId == fcmPushParam.backChannelId && Intrinsics.b(this.hallChannelId2, fcmPushParam.hallChannelId2) && Intrinsics.b(this.backChannelId2, fcmPushParam.backChannelId2) && Intrinsics.b(this.reportInfo, fcmPushParam.reportInfo) && this.backPage == fcmPushParam.backPage && Intrinsics.b(this.pushFlag, fcmPushParam.pushFlag) && Intrinsics.b(this.voteId, fcmPushParam.voteId) && Intrinsics.b(this.rankId, fcmPushParam.rankId) && Intrinsics.b(this.playlistId, fcmPushParam.playlistId);
    }

    @Nullable
    public final String getActivityId() {
        return this.activityId;
    }

    @Nullable
    public final String getActivityVersion() {
        return this.activityVersion;
    }

    public final int getBackChannelId() {
        return this.backChannelId;
    }

    @Nullable
    public final String getBackChannelId2() {
        return this.backChannelId2;
    }

    public final int getBackPage() {
        return this.backPage;
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final String getBookShelfType() {
        return this.bookShelfType;
    }

    public final int getBookType() {
        return this.bookType;
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    public final int getFromType() {
        return this.fromType;
    }

    public final int getHallChannelId() {
        return this.hallChannelId;
    }

    @Nullable
    public final String getHallChannelId2() {
        return this.hallChannelId2;
    }

    public final int getJumpShelfId() {
        return this.jumpShelfId;
    }

    @Nullable
    public final String getJumpType() {
        return this.jumpType;
    }

    @NotNull
    public final String getMessageId() {
        return this.messageId;
    }

    @Nullable
    public final String getPlaylistId() {
        return this.playlistId;
    }

    @Nullable
    public final String getPushFlag() {
        return this.pushFlag;
    }

    @Nullable
    public final String getRankId() {
        return this.rankId;
    }

    public final int getRankingPeriod() {
        return this.rankingPeriod;
    }

    public final int getRankingRule() {
        return this.rankingRule;
    }

    @Nullable
    public final String getReportInfo() {
        return this.reportInfo;
    }

    public final int getRuleStyle() {
        return this.ruleStyle;
    }

    public final int getShelfId() {
        return this.shelfId;
    }

    @Nullable
    public final String getShelfName() {
        return this.shelfName;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final String getVoteId() {
        return this.voteId;
    }

    public int hashCode() {
        int iD = ij6.d(this.fromType, this.messageId.hashCode() * 31, 31);
        String str = this.jumpType;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bookId;
        int iD2 = ij6.d(this.bookType, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.chapterId;
        int iHashCode2 = (iD2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int iD3 = ij6.d(this.shelfId, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.activityVersion;
        int iHashCode3 = (iD3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.activityId;
        int iD4 = ij6.d(this.rankingPeriod, ij6.d(this.jumpShelfId, (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31);
        String str7 = this.shelfName;
        int iD5 = ij6.d(this.rankingRule, ij6.d(this.ruleStyle, (iD4 + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31);
        String str8 = this.bookShelfType;
        int iD6 = ij6.d(this.backChannelId, ij6.d(this.hallChannelId, (iD5 + (str8 == null ? 0 : str8.hashCode())) * 31, 31), 31);
        String str9 = this.hallChannelId2;
        int iHashCode4 = (iD6 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.backChannelId2;
        int iHashCode5 = (iHashCode4 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.reportInfo;
        int iD7 = ij6.d(this.backPage, (iHashCode5 + (str11 == null ? 0 : str11.hashCode())) * 31, 31);
        String str12 = this.pushFlag;
        int iHashCode6 = (iD7 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.voteId;
        int iHashCode7 = (iHashCode6 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.rankId;
        int iHashCode8 = (iHashCode7 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.playlistId;
        return iHashCode8 + (str15 != null ? str15.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.messageId;
        int i2 = this.fromType;
        String str2 = this.jumpType;
        String str3 = this.bookId;
        int i3 = this.bookType;
        String str4 = this.chapterId;
        String str5 = this.url;
        int i4 = this.shelfId;
        String str6 = this.activityVersion;
        String str7 = this.activityId;
        int i5 = this.jumpShelfId;
        int i6 = this.rankingPeriod;
        String str8 = this.shelfName;
        int i7 = this.ruleStyle;
        int i8 = this.rankingRule;
        String str9 = this.bookShelfType;
        int i9 = this.hallChannelId;
        int i10 = this.backChannelId;
        String str10 = this.hallChannelId2;
        String str11 = this.backChannelId2;
        String str12 = this.reportInfo;
        int i11 = this.backPage;
        String str13 = this.pushFlag;
        String str14 = this.voteId;
        String str15 = this.rankId;
        String str16 = this.playlistId;
        StringBuilder sbL = v10.l(i2, "FcmPushParam(messageId=", str, ", fromType=", ", jumpType=");
        dv9.x(sbL, str2, ", bookId=", str3, ", bookType=");
        y02.p(i3, ", chapterId=", str4, ", url=", sbL);
        yz0.l(i4, str5, ", shelfId=", ", activityVersion=", sbL);
        dv9.x(sbL, str6, ", activityId=", str7, ", jumpShelfId=");
        dv9.r(i5, i6, ", rankingPeriod=", ", shelfName=", sbL);
        yz0.l(i7, str8, ", ruleStyle=", ", rankingRule=", sbL);
        y02.p(i8, ", bookShelfType=", str9, ", hallChannelId=", sbL);
        dv9.r(i9, i10, ", backChannelId=", ", hallChannelId2=", sbL);
        dv9.x(sbL, str10, ", backChannelId2=", str11, ", reportInfo=");
        yz0.l(i11, str12, ", backPage=", ", pushFlag=", sbL);
        dv9.x(sbL, str13, ", voteId=", str14, ", rankId=");
        return v10.j(sbL, str15, ", playlistId=", str16, ")");
    }

    public FcmPushParam(@NotNull String str, int i2, @Nullable String str2, @Nullable String str3, int i3, @Nullable String str4, @Nullable String str5, int i4, @Nullable String str6, @Nullable String str7, int i5, int i6, @Nullable String str8, int i7, int i8, @Nullable String str9, int i9, int i10, @Nullable String str10, @Nullable String str11, @Nullable String str12, int i11, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16) {
        str.getClass();
        this.messageId = str;
        this.fromType = i2;
        this.jumpType = str2;
        this.bookId = str3;
        this.bookType = i3;
        this.chapterId = str4;
        this.url = str5;
        this.shelfId = i4;
        this.activityVersion = str6;
        this.activityId = str7;
        this.jumpShelfId = i5;
        this.rankingPeriod = i6;
        this.shelfName = str8;
        this.ruleStyle = i7;
        this.rankingRule = i8;
        this.bookShelfType = str9;
        this.hallChannelId = i9;
        this.backChannelId = i10;
        this.hallChannelId2 = str10;
        this.backChannelId2 = str11;
        this.reportInfo = str12;
        this.backPage = i11;
        this.pushFlag = str13;
        this.voteId = str14;
        this.rankId = str15;
        this.playlistId = str16;
    }

    public FcmPushParam() {
        this(null, 0, null, null, 0, null, null, 0, null, null, 0, 0, null, 0, 0, null, 0, 0, null, null, null, 0, null, null, null, null, 67108863, null);
    }
}
