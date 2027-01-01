package com.newleaf.app.android.victor.player.realPlayer;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJV\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006/"}, d2 = {"Lcom/newleaf/app/android/victor/player/realPlayer/PreloadResult;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "taskID", "", "taskResult", "", "resolution", "bufferDuration", "startElapsedRealtimeMs", "", "successCallbackCostMs", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)V", "getTaskID", "()Ljava/lang/String;", "setTaskID", "(Ljava/lang/String;)V", "getTaskResult", "()Ljava/lang/Integer;", "setTaskResult", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getResolution", "setResolution", "getBufferDuration", "setBufferDuration", "getStartElapsedRealtimeMs", "()Ljava/lang/Long;", "setStartElapsedRealtimeMs", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getSuccessCallbackCostMs", "setSuccessCallbackCostMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)Lcom/newleaf/app/android/victor/player/realPlayer/PreloadResult;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreloadResult extends BaseBean {

    @Nullable
    private Integer bufferDuration;

    @Nullable
    private Integer resolution;

    @Nullable
    private Long startElapsedRealtimeMs;

    @Nullable
    private Long successCallbackCostMs;

    @Nullable
    private String taskID;

    @Nullable
    private Integer taskResult;

    public /* synthetic */ PreloadResult(String str, Integer num, Integer num2, Integer num3, Long l, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2, (i2 & 8) != 0 ? null : num3, (i2 & 16) != 0 ? null : l, (i2 & 32) != 0 ? null : l2);
    }

    public static /* synthetic */ PreloadResult copy$default(PreloadResult preloadResult, String str, Integer num, Integer num2, Integer num3, Long l, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = preloadResult.taskID;
        }
        if ((i2 & 2) != 0) {
            num = preloadResult.taskResult;
        }
        if ((i2 & 4) != 0) {
            num2 = preloadResult.resolution;
        }
        if ((i2 & 8) != 0) {
            num3 = preloadResult.bufferDuration;
        }
        if ((i2 & 16) != 0) {
            l = preloadResult.startElapsedRealtimeMs;
        }
        if ((i2 & 32) != 0) {
            l2 = preloadResult.successCallbackCostMs;
        }
        Long l3 = l;
        Long l4 = l2;
        return preloadResult.copy(str, num, num2, num3, l3, l4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskID() {
        return this.taskID;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTaskResult() {
        return this.taskResult;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getResolution() {
        return this.resolution;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBufferDuration() {
        return this.bufferDuration;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getStartElapsedRealtimeMs() {
        return this.startElapsedRealtimeMs;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getSuccessCallbackCostMs() {
        return this.successCallbackCostMs;
    }

    @NotNull
    public final PreloadResult copy(@Nullable String taskID, @Nullable Integer taskResult, @Nullable Integer resolution, @Nullable Integer bufferDuration, @Nullable Long startElapsedRealtimeMs, @Nullable Long successCallbackCostMs) {
        return new PreloadResult(taskID, taskResult, resolution, bufferDuration, startElapsedRealtimeMs, successCallbackCostMs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreloadResult)) {
            return false;
        }
        PreloadResult preloadResult = (PreloadResult) other;
        return Intrinsics.b(this.taskID, preloadResult.taskID) && Intrinsics.b(this.taskResult, preloadResult.taskResult) && Intrinsics.b(this.resolution, preloadResult.resolution) && Intrinsics.b(this.bufferDuration, preloadResult.bufferDuration) && Intrinsics.b(this.startElapsedRealtimeMs, preloadResult.startElapsedRealtimeMs) && Intrinsics.b(this.successCallbackCostMs, preloadResult.successCallbackCostMs);
    }

    @Nullable
    public final Integer getBufferDuration() {
        return this.bufferDuration;
    }

    @Nullable
    public final Integer getResolution() {
        return this.resolution;
    }

    @Nullable
    public final Long getStartElapsedRealtimeMs() {
        return this.startElapsedRealtimeMs;
    }

    @Nullable
    public final Long getSuccessCallbackCostMs() {
        return this.successCallbackCostMs;
    }

    @Nullable
    public final String getTaskID() {
        return this.taskID;
    }

    @Nullable
    public final Integer getTaskResult() {
        return this.taskResult;
    }

    public int hashCode() {
        String str = this.taskID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.taskResult;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.resolution;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.bufferDuration;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.startElapsedRealtimeMs;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.successCallbackCostMs;
        return iHashCode5 + (l2 != null ? l2.hashCode() : 0);
    }

    public final void setBufferDuration(@Nullable Integer num) {
        this.bufferDuration = num;
    }

    public final void setResolution(@Nullable Integer num) {
        this.resolution = num;
    }

    public final void setStartElapsedRealtimeMs(@Nullable Long l) {
        this.startElapsedRealtimeMs = l;
    }

    public final void setSuccessCallbackCostMs(@Nullable Long l) {
        this.successCallbackCostMs = l;
    }

    public final void setTaskID(@Nullable String str) {
        this.taskID = str;
    }

    public final void setTaskResult(@Nullable Integer num) {
        this.taskResult = num;
    }

    @NotNull
    public String toString() {
        String str = this.taskID;
        Integer num = this.taskResult;
        Integer num2 = this.resolution;
        Integer num3 = this.bufferDuration;
        Long l = this.startElapsedRealtimeMs;
        Long l2 = this.successCallbackCostMs;
        StringBuilder sb = new StringBuilder("PreloadResult(taskID=");
        sb.append(str);
        sb.append(", taskResult=");
        sb.append(num);
        sb.append(", resolution=");
        k5c.u(sb, num2, ", bufferDuration=", num3, ", startElapsedRealtimeMs=");
        sb.append(l);
        sb.append(", successCallbackCostMs=");
        sb.append(l2);
        sb.append(")");
        return sb.toString();
    }

    public PreloadResult(@Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Long l, @Nullable Long l2) {
        this.taskID = str;
        this.taskResult = num;
        this.resolution = num2;
        this.bufferDuration = num3;
        this.startElapsedRealtimeMs = l;
        this.successCallbackCostMs = l2;
    }

    public PreloadResult() {
        this(null, null, null, null, null, null, 63, null);
    }
}
