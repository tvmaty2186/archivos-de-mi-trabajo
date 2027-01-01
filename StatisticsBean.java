package com.newleaf.app.android.victor.player.statistics;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import defpackage.ss7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013Jd\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0013J\u001a\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010(R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010(R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b\n\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b0\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b1\u0010\u0013¨\u00062"}, d2 = {"Lcom/newleaf/app/android/victor/player/statistics/StatisticsBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "countDown", "playSeconds", "totalSeconds", "", "finished", "", "jumpUrl", "isDoubleReward", "taskId", "taskIndex", "<init>", "(IIIZLjava/lang/String;ZLjava/lang/String;I)V", "Lss7;", "activityKey", "()Lss7;", "component1", "()I", "component2", "component3", "component4", "()Z", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "copy", "(IIIZLjava/lang/String;ZLjava/lang/String;I)Lcom/newleaf/app/android/victor/player/statistics/StatisticsBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getCountDown", "setCountDown", "(I)V", "getPlaySeconds", "setPlaySeconds", "getTotalSeconds", "Z", "getFinished", "Ljava/lang/String;", "getJumpUrl", "getTaskId", "getTaskIndex", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StatisticsBean extends BaseBean {

    @SerializedName("countdown")
    private int countDown;
    private final boolean finished;

    @SerializedName("is_double")
    private final boolean isDoubleReward;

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

    public StatisticsBean(int i2, int i3, int i4, boolean z, @Nullable String str, boolean z2, @Nullable String str2, int i5) {
        this.countDown = i2;
        this.playSeconds = i3;
        this.totalSeconds = i4;
        this.finished = z;
        this.jumpUrl = str;
        this.isDoubleReward = z2;
        this.taskId = str2;
        this.taskIndex = i5;
    }

    public static /* synthetic */ StatisticsBean copy$default(StatisticsBean statisticsBean, int i2, int i3, int i4, boolean z, String str, boolean z2, String str2, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = statisticsBean.countDown;
        }
        if ((i6 & 2) != 0) {
            i3 = statisticsBean.playSeconds;
        }
        if ((i6 & 4) != 0) {
            i4 = statisticsBean.totalSeconds;
        }
        if ((i6 & 8) != 0) {
            z = statisticsBean.finished;
        }
        if ((i6 & 16) != 0) {
            str = statisticsBean.jumpUrl;
        }
        if ((i6 & 32) != 0) {
            z2 = statisticsBean.isDoubleReward;
        }
        if ((i6 & 64) != 0) {
            str2 = statisticsBean.taskId;
        }
        if ((i6 & 128) != 0) {
            i5 = statisticsBean.taskIndex;
        }
        String str3 = str2;
        int i7 = i5;
        String str4 = str;
        boolean z3 = z2;
        return statisticsBean.copy(i2, i3, i4, z, str4, z3, str3, i7);
    }

    @Nullable
    public final ss7 activityKey() {
        String str = this.taskId;
        if (str == null) {
            return null;
        }
        if (StringsKt.V(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        int i2 = this.taskIndex;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new ss7(str, numValueOf.intValue());
        }
        return null;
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

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsDoubleReward() {
        return this.isDoubleReward;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getTaskIndex() {
        return this.taskIndex;
    }

    @NotNull
    public final StatisticsBean copy(int countDown, int playSeconds, int totalSeconds, boolean finished, @Nullable String jumpUrl, boolean isDoubleReward, @Nullable String taskId, int taskIndex) {
        return new StatisticsBean(countDown, playSeconds, totalSeconds, finished, jumpUrl, isDoubleReward, taskId, taskIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatisticsBean)) {
            return false;
        }
        StatisticsBean statisticsBean = (StatisticsBean) other;
        return this.countDown == statisticsBean.countDown && this.playSeconds == statisticsBean.playSeconds && this.totalSeconds == statisticsBean.totalSeconds && this.finished == statisticsBean.finished && Intrinsics.b(this.jumpUrl, statisticsBean.jumpUrl) && this.isDoubleReward == statisticsBean.isDoubleReward && Intrinsics.b(this.taskId, statisticsBean.taskId) && this.taskIndex == statisticsBean.taskIndex;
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
        int iA2 = qub.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.isDoubleReward);
        String str2 = this.taskId;
        return Integer.hashCode(this.taskIndex) + ((iA2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isDoubleReward() {
        return this.isDoubleReward;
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
        boolean z2 = this.isDoubleReward;
        String str2 = this.taskId;
        int i5 = this.taskIndex;
        StringBuilder sbM = jl5.m(i2, i3, "StatisticsBean(countDown=", ", playSeconds=", ", totalSeconds=");
        sbM.append(i4);
        sbM.append(", finished=");
        sbM.append(z);
        sbM.append(", jumpUrl=");
        dv9.y(sbM, str, ", isDoubleReward=", z2, ", taskId=");
        return qub.e(i5, str2, ", taskIndex=", ")", sbM);
    }
}
