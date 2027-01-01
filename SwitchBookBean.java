package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020\tHÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u001e¨\u0006."}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/SwitchBookBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "startSeekPosition", "", "shelfId", "", "playTraceId", "reportInfo", "<init>", "(Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/StartPlay;JILjava/lang/String;Ljava/lang/String;)V", "getBook_id", "()Ljava/lang/String;", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getStartSeekPosition", "()J", "setStartSeekPosition", "(J)V", "getShelfId", "()I", "setShelfId", "(I)V", "getPlayTraceId", "setPlayTraceId", "(Ljava/lang/String;)V", "getReportInfo", "setReportInfo", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SwitchBookBean extends BaseBean {

    @NotNull
    private final String book_id;

    @NotNull
    private String playTraceId;

    @Nullable
    private String reportInfo;
    private int shelfId;
    private long startSeekPosition;

    @Nullable
    private StartPlay start_play;

    public /* synthetic */ SwitchBookBean(String str, StartPlay startPlay, long j, int i2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : startPlay, (i3 & 4) != 0 ? 0L : j, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? "" : str2, (i3 & 32) != 0 ? "" : str3);
    }

    public static /* synthetic */ SwitchBookBean copy$default(SwitchBookBean switchBookBean, String str, StartPlay startPlay, long j, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = switchBookBean.book_id;
        }
        if ((i3 & 2) != 0) {
            startPlay = switchBookBean.start_play;
        }
        if ((i3 & 4) != 0) {
            j = switchBookBean.startSeekPosition;
        }
        if ((i3 & 8) != 0) {
            i2 = switchBookBean.shelfId;
        }
        if ((i3 & 16) != 0) {
            str2 = switchBookBean.playTraceId;
        }
        if ((i3 & 32) != 0) {
            str3 = switchBookBean.reportInfo;
        }
        String str4 = str3;
        int i4 = i2;
        long j2 = j;
        return switchBookBean.copy(str, startPlay, j2, i4, str2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getStartSeekPosition() {
        return this.startSeekPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getShelfId() {
        return this.shelfId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlayTraceId() {
        return this.playTraceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @NotNull
    public final SwitchBookBean copy(@NotNull String book_id, @Nullable StartPlay start_play, long startSeekPosition, int shelfId, @NotNull String playTraceId, @Nullable String reportInfo) {
        book_id.getClass();
        playTraceId.getClass();
        return new SwitchBookBean(book_id, start_play, startSeekPosition, shelfId, playTraceId, reportInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwitchBookBean)) {
            return false;
        }
        SwitchBookBean switchBookBean = (SwitchBookBean) other;
        return Intrinsics.b(this.book_id, switchBookBean.book_id) && Intrinsics.b(this.start_play, switchBookBean.start_play) && this.startSeekPosition == switchBookBean.startSeekPosition && this.shelfId == switchBookBean.shelfId && Intrinsics.b(this.playTraceId, switchBookBean.playTraceId) && Intrinsics.b(this.reportInfo, switchBookBean.reportInfo);
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final String getPlayTraceId() {
        return this.playTraceId;
    }

    @Nullable
    public final String getReportInfo() {
        return this.reportInfo;
    }

    public final int getShelfId() {
        return this.shelfId;
    }

    public final long getStartSeekPosition() {
        return this.startSeekPosition;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    public int hashCode() {
        int iHashCode = this.book_id.hashCode() * 31;
        StartPlay startPlay = this.start_play;
        int iD = y02.d(ij6.d(this.shelfId, y02.c((iHashCode + (startPlay == null ? 0 : startPlay.hashCode())) * 31, 31, this.startSeekPosition), 31), 31, this.playTraceId);
        String str = this.reportInfo;
        return iD + (str != null ? str.hashCode() : 0);
    }

    public final void setPlayTraceId(@NotNull String str) {
        str.getClass();
        this.playTraceId = str;
    }

    public final void setReportInfo(@Nullable String str) {
        this.reportInfo = str;
    }

    public final void setShelfId(int i2) {
        this.shelfId = i2;
    }

    public final void setStartSeekPosition(long j) {
        this.startSeekPosition = j;
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        StartPlay startPlay = this.start_play;
        long j = this.startSeekPosition;
        int i2 = this.shelfId;
        String str2 = this.playTraceId;
        String str3 = this.reportInfo;
        StringBuilder sb = new StringBuilder("SwitchBookBean(book_id=");
        sb.append(str);
        sb.append(", start_play=");
        sb.append(startPlay);
        sb.append(", startSeekPosition=");
        yz0.r(sb, j, ", shelfId=", i2);
        dv9.x(sb, ", playTraceId=", str2, ", reportInfo=", str3);
        sb.append(")");
        return sb.toString();
    }

    public SwitchBookBean(@NotNull String str, @Nullable StartPlay startPlay, long j, int i2, @NotNull String str2, @Nullable String str3) {
        str.getClass();
        str2.getClass();
        this.book_id = str;
        this.start_play = startPlay;
        this.startSeekPosition = j;
        this.shelfId = i2;
        this.playTraceId = str2;
        this.reportInfo = str3;
    }
}
