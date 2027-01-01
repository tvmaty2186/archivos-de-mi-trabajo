package com.newleaf.app.android.victor.player.statistics;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JS\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010'\u001a\u00020\tHÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000f¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/player/statistics/DoubleRewardReportResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "countDown", "", "playSeconds", "totalSeconds", "finished", "", "jumpUrl", "", "taskId", "taskIndex", "<init>", "(IIIZLjava/lang/String;Ljava/lang/String;I)V", "getCountDown", "()I", "setCountDown", "(I)V", "getPlaySeconds", "setPlaySeconds", "getTotalSeconds", "getFinished", "()Z", "getJumpUrl", "()Ljava/lang/String;", "getTaskId", "getTaskIndex", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DoubleRewardReportResp extends BaseBean {

    @SerializedName("countdown")
    private int countDown;
    private final boolean finished;

    @SerializedName("jump_url")
    @Nullable
    private final String jumpUrl;

    @SerializedName("today_total_play_seconds")
    private int playSeconds;

    @SerializedName("task_id")
    @Nullable
    private final String taskId;

    @SerializedName("task_index")
    private final int taskIndex;

    @SerializedName("today_total_task_seconds")
    private final int totalSeconds;

    public DoubleRewardReportResp(int i2, int i3, int i4, boolean z, @Nullable String str, @Nullable String str2, int i5) {
        this.countDown = i2;
        this.playSeconds = i3;
        this.totalSeconds = i4;
        this.finished = z;
        this.jumpUrl = str;
        this.taskId = str2;
        this.taskIndex = i5;
    }

    public static /* synthetic */ DoubleRewardReportResp copy$default(DoubleRewardReportResp doubleRewardReportResp, int i2, int i3, int i4, boolean z, String str, String str2, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = doubleRewardReportResp.countDown;
        }
        if ((i6 & 2) != 0) {
            i3 = doubleRewardReportResp.playSeconds;
        }
        if ((i6 & 4) != 0) {
            i4 = doubleRewardReportResp.totalSeconds;
        }
        if ((i6 & 8) != 0) {
            z = doubleRewardReportResp.finished;
        }
        if ((i6 & 16) != 0) {
            str = doubleRewardReportResp.jumpUrl;
        }
        if ((i6 & 32) != 0) {
            str2 = doubleRewardReportResp.taskId;
        }
        if ((i6 & 64) != 0) {
            i5 = doubleRewardReportResp.taskIndex;
        }
        String str3 = str2;
        int i7 = i5;
        String str4 = str;
        int i8 = i4;
        return doubleRewardReportResp.copy(i2, i3, i8, z, str4, str3, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCountDown() {
        return this.countDown;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPlaySeconds() {
        return this.playSeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalSeconds() {
        return this.totalSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFinished() {
        return this.finished;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTaskIndex() {
        return this.taskIndex;
    }

    @NotNull
    public final DoubleRewardReportResp copy(int countDown, int playSeconds, int totalSeconds, boolean finished, @Nullable String jumpUrl, @Nullable String taskId, int taskIndex) {
        return new DoubleRewardReportResp(countDown, playSeconds, totalSeconds, finished, jumpUrl, taskId, taskIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoubleRewardReportResp)) {
            return false;
        }
        DoubleRewardReportResp doubleRewardReportResp = (DoubleRewardReportResp) other;
        return this.countDown == doubleRewardReportResp.countDown && this.playSeconds == doubleRewardReportResp.playSeconds && this.totalSeconds == doubleRewardReportResp.totalSeconds && this.finished == doubleRewardReportResp.finished && Intrinsics.b(this.jumpUrl, doubleRewardReportResp.jumpUrl) && Intrinsics.b(this.taskId, doubleRewardReportResp.taskId) && this.taskIndex == doubleRewardReportResp.taskIndex;
    }

    public final int getCountDown() {
        return this.countDown;
    }

    public final boolean getFinished() {
        return this.finished;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final int getPlaySeconds() {
        return this.playSeconds;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTaskIndex() {
        return this.taskIndex;
    }

    public final int getTotalSeconds() {
        return this.totalSeconds;
    }

    public int hashCode() {
        int iA = qub.a(ij6.d(this.totalSeconds, ij6.d(this.playSeconds, Integer.hashCode(this.countDown) * 31, 31), 31), 31, this.finished);
        String str = this.jumpUrl;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskId;
        return Integer.hashCode(this.taskIndex) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final void setCountDown(int i2) {
        this.countDown = i2;
    }

    public final void setPlaySeconds(int i2) {
        this.playSeconds = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.countDown;
        int i3 = this.playSeconds;
        int i4 = this.totalSeconds;
        boolean z = this.finished;
        String str = this.jumpUrl;
        String str2 = this.taskId;
        int i5 = this.taskIndex;
        StringBuilder sbM = jl5.m(i2, i3, "DoubleRewardReportResp(countDown=", ", playSeconds=", ", totalSeconds=");
        sbM.append(i4);
        sbM.append(", finished=");
        sbM.append(z);
        sbM.append(", jumpUrl=");
        dv9.x(sbM, str, ", taskId=", str2, ", taskIndex=");
        return js1.k(sbM, ")", i5);
    }
}
