package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/bean/ReportPlayDurationResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playSeconds", "", "watchDurationList", "", "Lcom/newleaf/app/android/victor/bean/ReportWatchDuration;", "<init>", "(ILjava/util/List;)V", "getPlaySeconds", "()I", "getWatchDurationList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportPlayDurationResp extends BaseBean {

    @SerializedName("play_seconds")
    private final int playSeconds;

    @SerializedName("watch_duration")
    @Nullable
    private final List<ReportWatchDuration> watchDurationList;

    public ReportPlayDurationResp(int i2, @Nullable List<ReportWatchDuration> list) {
        this.playSeconds = i2;
        this.watchDurationList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportPlayDurationResp copy$default(ReportPlayDurationResp reportPlayDurationResp, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = reportPlayDurationResp.playSeconds;
        }
        if ((i3 & 2) != 0) {
            list = reportPlayDurationResp.watchDurationList;
        }
        return reportPlayDurationResp.copy(i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPlaySeconds() {
        return this.playSeconds;
    }

    @Nullable
    public final List<ReportWatchDuration> component2() {
        return this.watchDurationList;
    }

    @NotNull
    public final ReportPlayDurationResp copy(int playSeconds, @Nullable List<ReportWatchDuration> watchDurationList) {
        return new ReportPlayDurationResp(playSeconds, watchDurationList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportPlayDurationResp)) {
            return false;
        }
        ReportPlayDurationResp reportPlayDurationResp = (ReportPlayDurationResp) other;
        return this.playSeconds == reportPlayDurationResp.playSeconds && Intrinsics.b(this.watchDurationList, reportPlayDurationResp.watchDurationList);
    }

    public final int getPlaySeconds() {
        return this.playSeconds;
    }

    @Nullable
    public final List<ReportWatchDuration> getWatchDurationList() {
        return this.watchDurationList;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.playSeconds) * 31;
        List<ReportWatchDuration> list = this.watchDurationList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "ReportPlayDurationResp(playSeconds=" + this.playSeconds + ", watchDurationList=" + this.watchDurationList + ")";
    }
}
