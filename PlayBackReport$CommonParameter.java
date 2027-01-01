package com.newleaf.app.android.victor.player;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.BuildConfig;
import defpackage.do3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\bL\u0018\u00002\u00020\u0001B\u0085\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b1\u0010)\"\u0004\b2\u0010+R\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b3\u0010)\"\u0004\b4\u0010+R\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010'\u001a\u0004\b:\u0010)\"\u0004\b;\u0010+R\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010'\u001a\u0004\b<\u0010)\"\u0004\b=\u0010+R\"\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010'\u001a\u0004\b>\u0010)\"\u0004\b?\u0010+R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b@\u0010\"\"\u0004\bA\u0010$R$\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010,\u001a\u0004\bB\u0010.\"\u0004\bC\u00100R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010 \u001a\u0004\bD\u0010\"\"\u0004\bE\u0010$R\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010'\u001a\u0004\bF\u0010)\"\u0004\bG\u0010+R$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010H\u001a\u0004\bM\u0010J\"\u0004\bN\u0010LR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010 \u001a\u0004\bO\u0010\"\"\u0004\bP\u0010$R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010Q\u001a\u0004\b\u0017\u0010R\"\u0004\bS\u0010TR\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010 \u001a\u0004\bU\u0010\"\"\u0004\bV\u0010$R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010 \u001a\u0004\bW\u0010\"\"\u0004\bX\u0010$R\"\u0010\u001a\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010'\u001a\u0004\bY\u0010)\"\u0004\bZ\u0010+R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010 \u001a\u0004\b[\u0010\"\"\u0004\b\\\u0010$R\"\u0010\u001c\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010]\u001a\u0004\b\u001c\u0010^\"\u0004\b_\u0010`R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010]\u001a\u0004\b\u001d\u0010^\"\u0004\ba\u0010`¨\u0006b"}, d2 = {"com/newleaf/app/android/victor/player/PlayBackReport$CommonParameter", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "bookId", "chapterIde", "", "chapterIndex", "", "chapSessionID", TJAdUnitConstants.String.WIDTH, TJAdUnitConstants.String.HEIGHT, RequestParameters.POSITION, "sceneType", "firstPlayer", "source", "clipId", "clipTotalDuration", "fromSpmId", "playOrder", "popupTypes", "videoType", Keys.WebAuth.QUERY_LANGUAGE, "", "isUserBackupString", "pHost", "cdnPrd", "cdnCst", "cdnAds", "isHitReusablePlayer", "isDelayInitPlayer", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;IIJIIILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZ)V", "Ljava/lang/String;", "getBookId", "()Ljava/lang/String;", "setBookId", "(Ljava/lang/String;)V", "getChapterIde", "setChapterIde", "I", "getChapterIndex", "()I", "setChapterIndex", "(I)V", "Ljava/lang/Long;", "getChapSessionID", "()Ljava/lang/Long;", "setChapSessionID", "(Ljava/lang/Long;)V", "getWidth", "setWidth", "getHeight", "setHeight", "J", "getPosition", "()J", "setPosition", "(J)V", "getSceneType", "setSceneType", "getFirstPlayer", "setFirstPlayer", "getSource", "setSource", "getClipId", "setClipId", "getClipTotalDuration", "setClipTotalDuration", "getFromSpmId", "setFromSpmId", "getPlayOrder", "setPlayOrder", "Ljava/lang/Integer;", "getPopupTypes", "()Ljava/lang/Integer;", "setPopupTypes", "(Ljava/lang/Integer;)V", "getVideoType", "setVideoType", "getLang", "setLang", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setUserBackupString", "(Ljava/lang/Boolean;)V", "getPHost", "setPHost", "getCdnPrd", "setCdnPrd", "getCdnCst", "setCdnCst", "getCdnAds", "setCdnAds", "Z", "()Z", "setHitReusablePlayer", "(Z)V", "setDelayInitPlayer", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayBackReport$CommonParameter extends BaseBean {

    @Nullable
    private String bookId;

    @NotNull
    private String cdnAds;
    private int cdnCst;

    @NotNull
    private String cdnPrd;

    @Nullable
    private Long chapSessionID;

    @Nullable
    private String chapterIde;
    private int chapterIndex;

    @Nullable
    private String clipId;

    @Nullable
    private Long clipTotalDuration;
    private int firstPlayer;

    @NotNull
    private String fromSpmId;
    private int height;
    private boolean isDelayInitPlayer;
    private boolean isHitReusablePlayer;

    @Nullable
    private Boolean isUserBackupString;

    @NotNull
    private String lang;

    @NotNull
    private String pHost;
    private int playOrder;

    @Nullable
    private Integer popupTypes;
    private long position;
    private int sceneType;
    private int source;

    @Nullable
    private Integer videoType;
    private int width;

    public /* synthetic */ PlayBackReport$CommonParameter(String str, String str2, int i2, Long l, int i3, int i4, long j, int i5, int i6, int i7, String str3, Long l2, String str4, int i8, Integer num, Integer num2, String str5, Boolean bool, String str6, String str7, int i9, String str8, boolean z, boolean z2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? 0 : i2, (i10 & 8) != 0 ? -10L : l, (i10 & 16) != 0 ? -1 : i3, (i10 & 32) != 0 ? -1 : i4, (i10 & 64) != 0 ? 0L : j, (i10 & 128) != 0 ? -1 : i5, i6, (i10 & 512) == 0 ? i7 : -1, (i10 & 1024) != 0 ? "" : str3, (i10 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0L : l2, (i10 & 4096) != 0 ? BuildConfig.FLAVOR : str4, (i10 & 8192) != 0 ? 1 : i8, (i10 & 16384) != 0 ? Integer.valueOf(PlayBackStatistics$PopupTypes.POPUP_UNKNOWN.ordinal()) : num, (32768 & i10) != 0 ? -99 : num2, (65536 & i10) != 0 ? "" : str5, (131072 & i10) != 0 ? Boolean.FALSE : bool, (262144 & i10) != 0 ? "" : str6, (524288 & i10) != 0 ? "" : str7, (1048576 & i10) != 0 ? 0 : i9, (2097152 & i10) != 0 ? "" : str8, (4194304 & i10) != 0 ? false : z, (i10 & 8388608) != 0 ? false : z2);
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    public final String getCdnAds() {
        return this.cdnAds;
    }

    public final int getCdnCst() {
        return this.cdnCst;
    }

    @NotNull
    public final String getCdnPrd() {
        return this.cdnPrd;
    }

    @Nullable
    public final Long getChapSessionID() {
        return this.chapSessionID;
    }

    @Nullable
    public final String getChapterIde() {
        return this.chapterIde;
    }

    public final int getChapterIndex() {
        return this.chapterIndex;
    }

    @Nullable
    public final String getClipId() {
        return this.clipId;
    }

    @Nullable
    public final Long getClipTotalDuration() {
        return this.clipTotalDuration;
    }

    public final int getFirstPlayer() {
        return this.firstPlayer;
    }

    @NotNull
    public final String getFromSpmId() {
        return this.fromSpmId;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getLang() {
        return this.lang;
    }

    @NotNull
    public final String getPHost() {
        return this.pHost;
    }

    public final int getPlayOrder() {
        return this.playOrder;
    }

    @Nullable
    public final Integer getPopupTypes() {
        return this.popupTypes;
    }

    public final long getPosition() {
        return this.position;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final int getSource() {
        return this.source;
    }

    @Nullable
    public final Integer getVideoType() {
        return this.videoType;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: isDelayInitPlayer, reason: from getter */
    public final boolean getIsDelayInitPlayer() {
        return this.isDelayInitPlayer;
    }

    /* JADX INFO: renamed from: isHitReusablePlayer, reason: from getter */
    public final boolean getIsHitReusablePlayer() {
        return this.isHitReusablePlayer;
    }

    @Nullable
    /* JADX INFO: renamed from: isUserBackupString, reason: from getter */
    public final Boolean getIsUserBackupString() {
        return this.isUserBackupString;
    }

    public final void setBookId(@Nullable String str) {
        this.bookId = str;
    }

    public final void setCdnAds(@NotNull String str) {
        str.getClass();
        this.cdnAds = str;
    }

    public final void setCdnCst(int i2) {
        this.cdnCst = i2;
    }

    public final void setCdnPrd(@NotNull String str) {
        str.getClass();
        this.cdnPrd = str;
    }

    public final void setChapSessionID(@Nullable Long l) {
        this.chapSessionID = l;
    }

    public final void setChapterIde(@Nullable String str) {
        this.chapterIde = str;
    }

    public final void setChapterIndex(int i2) {
        this.chapterIndex = i2;
    }

    public final void setClipId(@Nullable String str) {
        this.clipId = str;
    }

    public final void setClipTotalDuration(@Nullable Long l) {
        this.clipTotalDuration = l;
    }

    public final void setDelayInitPlayer(boolean z) {
        this.isDelayInitPlayer = z;
    }

    public final void setFirstPlayer(int i2) {
        this.firstPlayer = i2;
    }

    public final void setFromSpmId(@NotNull String str) {
        str.getClass();
        this.fromSpmId = str;
    }

    public final void setHeight(int i2) {
        this.height = i2;
    }

    public final void setHitReusablePlayer(boolean z) {
        this.isHitReusablePlayer = z;
    }

    public final void setLang(@NotNull String str) {
        str.getClass();
        this.lang = str;
    }

    public final void setPHost(@NotNull String str) {
        str.getClass();
        this.pHost = str;
    }

    public final void setPlayOrder(int i2) {
        this.playOrder = i2;
    }

    public final void setPopupTypes(@Nullable Integer num) {
        this.popupTypes = num;
    }

    public final void setPosition(long j) {
        this.position = j;
    }

    public final void setSceneType(int i2) {
        this.sceneType = i2;
    }

    public final void setSource(int i2) {
        this.source = i2;
    }

    public final void setUserBackupString(@Nullable Boolean bool) {
        this.isUserBackupString = bool;
    }

    public final void setVideoType(@Nullable Integer num) {
        this.videoType = num;
    }

    public final void setWidth(int i2) {
        this.width = i2;
    }

    public PlayBackReport$CommonParameter(@Nullable String str, @Nullable String str2, int i2, @Nullable Long l, int i3, int i4, long j, int i5, int i6, int i7, @Nullable String str3, @Nullable Long l2, @NotNull String str4, int i8, @Nullable Integer num, @Nullable Integer num2, @NotNull String str5, @Nullable Boolean bool, @NotNull String str6, @NotNull String str7, int i9, @NotNull String str8, boolean z, boolean z2) {
        do3.r(str4, str5, str6, str7, str8);
        this.bookId = str;
        this.chapterIde = str2;
        this.chapterIndex = i2;
        this.chapSessionID = l;
        this.width = i3;
        this.height = i4;
        this.position = j;
        this.sceneType = i5;
        this.firstPlayer = i6;
        this.source = i7;
        this.clipId = str3;
        this.clipTotalDuration = l2;
        this.fromSpmId = str4;
        this.playOrder = i8;
        this.popupTypes = num;
        this.videoType = num2;
        this.lang = str5;
        this.isUserBackupString = bool;
        this.pHost = str6;
        this.cdnPrd = str7;
        this.cdnCst = i9;
        this.cdnAds = str8;
        this.isHitReusablePlayer = z;
        this.isDelayInitPlayer = z2;
    }
}
