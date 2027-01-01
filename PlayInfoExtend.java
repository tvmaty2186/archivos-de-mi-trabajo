package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PlayInfoExtend;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playInfo", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", "videoPic", "", "chapterId", "<init>", "(Lcom/newleaf/app/android/victor/bean/PlayInfo;Ljava/lang/String;Ljava/lang/String;)V", "getPlayInfo", "()Lcom/newleaf/app/android/victor/bean/PlayInfo;", "getVideoPic", "()Ljava/lang/String;", "getChapterId", "setChapterId", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayInfoExtend extends BaseBean {

    @Nullable
    private String chapterId;

    @NotNull
    private final PlayInfo playInfo;

    @Nullable
    private final String videoPic;

    public /* synthetic */ PlayInfoExtend(PlayInfo playInfo, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(playInfo, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ PlayInfoExtend copy$default(PlayInfoExtend playInfoExtend, PlayInfo playInfo, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            playInfo = playInfoExtend.playInfo;
        }
        if ((i2 & 2) != 0) {
            str = playInfoExtend.videoPic;
        }
        if ((i2 & 4) != 0) {
            str2 = playInfoExtend.chapterId;
        }
        return playInfoExtend.copy(playInfo, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlayInfo getPlayInfo() {
        return this.playInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVideoPic() {
        return this.videoPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final PlayInfoExtend copy(@NotNull PlayInfo playInfo, @Nullable String videoPic, @Nullable String chapterId) {
        playInfo.getClass();
        return new PlayInfoExtend(playInfo, videoPic, chapterId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayInfoExtend)) {
            return false;
        }
        PlayInfoExtend playInfoExtend = (PlayInfoExtend) other;
        return Intrinsics.b(this.playInfo, playInfoExtend.playInfo) && Intrinsics.b(this.videoPic, playInfoExtend.videoPic) && Intrinsics.b(this.chapterId, playInfoExtend.chapterId);
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final PlayInfo getPlayInfo() {
        return this.playInfo;
    }

    @Nullable
    public final String getVideoPic() {
        return this.videoPic;
    }

    public int hashCode() {
        int iHashCode = this.playInfo.hashCode() * 31;
        String str = this.videoPic;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.chapterId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setChapterId(@Nullable String str) {
        this.chapterId = str;
    }

    @NotNull
    public String toString() {
        PlayInfo playInfo = this.playInfo;
        String str = this.videoPic;
        String str2 = this.chapterId;
        StringBuilder sb = new StringBuilder("PlayInfoExtend(playInfo=");
        sb.append(playInfo);
        sb.append(", videoPic=");
        sb.append(str);
        sb.append(", chapterId=");
        return dv9.l(sb, str2, ")");
    }

    public PlayInfoExtend(@NotNull PlayInfo playInfo, @Nullable String str, @Nullable String str2) {
        playInfo.getClass();
        this.playInfo = playInfo;
        this.videoPic = str;
        this.chapterId = str2;
    }
}
