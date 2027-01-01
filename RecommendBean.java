package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\nHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/RecommendBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playlistRecommend", "Lcom/newleaf/app/android/victor/player/bean/PlaylistRecommendData;", "exitRecommend", "Lcom/newleaf/app/android/victor/player/bean/RecommendData;", "finishRecommend", "middleRecommend", "finishRecommendNoStyle", "exit_retain", "", "<init>", "(Lcom/newleaf/app/android/victor/player/bean/PlaylistRecommendData;Lcom/newleaf/app/android/victor/player/bean/RecommendData;Lcom/newleaf/app/android/victor/player/bean/RecommendData;Lcom/newleaf/app/android/victor/player/bean/RecommendData;Lcom/newleaf/app/android/victor/player/bean/RecommendData;Ljava/lang/String;)V", "getPlaylistRecommend", "()Lcom/newleaf/app/android/victor/player/bean/PlaylistRecommendData;", "getExitRecommend", "()Lcom/newleaf/app/android/victor/player/bean/RecommendData;", "getFinishRecommend", "getMiddleRecommend", "getFinishRecommendNoStyle", "getExit_retain", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecommendBean extends BaseBean {

    @Nullable
    private final RecommendData exitRecommend;

    @Nullable
    private final String exit_retain;

    @Nullable
    private final RecommendData finishRecommend;

    @Nullable
    private final RecommendData finishRecommendNoStyle;

    @Nullable
    private final RecommendData middleRecommend;

    @Nullable
    private final PlaylistRecommendData playlistRecommend;

    public RecommendBean(@Nullable PlaylistRecommendData playlistRecommendData, @Nullable RecommendData recommendData, @Nullable RecommendData recommendData2, @Nullable RecommendData recommendData3, @Nullable RecommendData recommendData4, @Nullable String str) {
        this.playlistRecommend = playlistRecommendData;
        this.exitRecommend = recommendData;
        this.finishRecommend = recommendData2;
        this.middleRecommend = recommendData3;
        this.finishRecommendNoStyle = recommendData4;
        this.exit_retain = str;
    }

    public static /* synthetic */ RecommendBean copy$default(RecommendBean recommendBean, PlaylistRecommendData playlistRecommendData, RecommendData recommendData, RecommendData recommendData2, RecommendData recommendData3, RecommendData recommendData4, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            playlistRecommendData = recommendBean.playlistRecommend;
        }
        if ((i2 & 2) != 0) {
            recommendData = recommendBean.exitRecommend;
        }
        if ((i2 & 4) != 0) {
            recommendData2 = recommendBean.finishRecommend;
        }
        if ((i2 & 8) != 0) {
            recommendData3 = recommendBean.middleRecommend;
        }
        if ((i2 & 16) != 0) {
            recommendData4 = recommendBean.finishRecommendNoStyle;
        }
        if ((i2 & 32) != 0) {
            str = recommendBean.exit_retain;
        }
        RecommendData recommendData5 = recommendData4;
        String str2 = str;
        return recommendBean.copy(playlistRecommendData, recommendData, recommendData2, recommendData3, recommendData5, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlaylistRecommendData getPlaylistRecommend() {
        return this.playlistRecommend;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecommendData getExitRecommend() {
        return this.exitRecommend;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecommendData getFinishRecommend() {
        return this.finishRecommend;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RecommendData getMiddleRecommend() {
        return this.middleRecommend;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RecommendData getFinishRecommendNoStyle() {
        return this.finishRecommendNoStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExit_retain() {
        return this.exit_retain;
    }

    @NotNull
    public final RecommendBean copy(@Nullable PlaylistRecommendData playlistRecommend, @Nullable RecommendData exitRecommend, @Nullable RecommendData finishRecommend, @Nullable RecommendData middleRecommend, @Nullable RecommendData finishRecommendNoStyle, @Nullable String exit_retain) {
        return new RecommendBean(playlistRecommend, exitRecommend, finishRecommend, middleRecommend, finishRecommendNoStyle, exit_retain);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendBean)) {
            return false;
        }
        RecommendBean recommendBean = (RecommendBean) other;
        return Intrinsics.b(this.playlistRecommend, recommendBean.playlistRecommend) && Intrinsics.b(this.exitRecommend, recommendBean.exitRecommend) && Intrinsics.b(this.finishRecommend, recommendBean.finishRecommend) && Intrinsics.b(this.middleRecommend, recommendBean.middleRecommend) && Intrinsics.b(this.finishRecommendNoStyle, recommendBean.finishRecommendNoStyle) && Intrinsics.b(this.exit_retain, recommendBean.exit_retain);
    }

    @Nullable
    public final RecommendData getExitRecommend() {
        return this.exitRecommend;
    }

    @Nullable
    public final String getExit_retain() {
        return this.exit_retain;
    }

    @Nullable
    public final RecommendData getFinishRecommend() {
        return this.finishRecommend;
    }

    @Nullable
    public final RecommendData getFinishRecommendNoStyle() {
        return this.finishRecommendNoStyle;
    }

    @Nullable
    public final RecommendData getMiddleRecommend() {
        return this.middleRecommend;
    }

    @Nullable
    public final PlaylistRecommendData getPlaylistRecommend() {
        return this.playlistRecommend;
    }

    public int hashCode() {
        PlaylistRecommendData playlistRecommendData = this.playlistRecommend;
        int iHashCode = (playlistRecommendData == null ? 0 : playlistRecommendData.hashCode()) * 31;
        RecommendData recommendData = this.exitRecommend;
        int iHashCode2 = (iHashCode + (recommendData == null ? 0 : recommendData.hashCode())) * 31;
        RecommendData recommendData2 = this.finishRecommend;
        int iHashCode3 = (iHashCode2 + (recommendData2 == null ? 0 : recommendData2.hashCode())) * 31;
        RecommendData recommendData3 = this.middleRecommend;
        int iHashCode4 = (iHashCode3 + (recommendData3 == null ? 0 : recommendData3.hashCode())) * 31;
        RecommendData recommendData4 = this.finishRecommendNoStyle;
        int iHashCode5 = (iHashCode4 + (recommendData4 == null ? 0 : recommendData4.hashCode())) * 31;
        String str = this.exit_retain;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommendBean(playlistRecommend=" + this.playlistRecommend + ", exitRecommend=" + this.exitRecommend + ", finishRecommend=" + this.finishRecommend + ", middleRecommend=" + this.middleRecommend + ", finishRecommendNoStyle=" + this.finishRecommendNoStyle + ", exit_retain=" + this.exit_retain + ")";
    }

    public /* synthetic */ RecommendBean(PlaylistRecommendData playlistRecommendData, RecommendData recommendData, RecommendData recommendData2, RecommendData recommendData3, RecommendData recommendData4, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : playlistRecommendData, recommendData, recommendData2, recommendData3, recommendData4, (i2 & 32) != 0 ? null : str);
    }
}
