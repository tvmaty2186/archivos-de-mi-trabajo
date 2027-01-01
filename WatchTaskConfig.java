package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003Je\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/newleaf/app/android/victor/bean/WatchTaskConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "taskId", "", "countDown", "", "playSeconds", "totalSeconds", "list", "", "Lcom/newleaf/app/android/victor/bean/WatchTaskRewardsConfig;", "finished", "descText", "statisticsMillisecond", "", "<init>", "(Ljava/lang/String;IIILjava/util/List;ILjava/lang/String;J)V", "getTaskId", "()Ljava/lang/String;", "getCountDown", "()I", "setCountDown", "(I)V", "getPlaySeconds", "setPlaySeconds", "getTotalSeconds", "getList", "()Ljava/util/List;", "getFinished", "getDescText", "getStatisticsMillisecond", "()J", "setStatisticsMillisecond", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchTaskConfig extends BaseBean {

    @SerializedName("countdown")
    private int countDown;

    @SerializedName("desc_text")
    @Nullable
    private final String descText;
    private final int finished;

    @Nullable
    private final List<WatchTaskRewardsConfig> list;

    @SerializedName("today_total_play_seconds")
    private int playSeconds;
    private long statisticsMillisecond;

    @SerializedName("task_id")
    @Nullable
    private final String taskId;

    @SerializedName("today_total_task_seconds")
    private final int totalSeconds;

    public /* synthetic */ WatchTaskConfig(String str, int i2, int i3, int i4, List list, int i5, String str2, long j, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, i4, list, i5, str2, (i6 & 128) != 0 ? 0L : j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchTaskConfig copy$default(WatchTaskConfig watchTaskConfig, String str, int i2, int i3, int i4, List list, int i5, String str2, long j, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = watchTaskConfig.taskId;
        }
        if ((i6 & 2) != 0) {
            i2 = watchTaskConfig.countDown;
        }
        if ((i6 & 4) != 0) {
            i3 = watchTaskConfig.playSeconds;
        }
        if ((i6 & 8) != 0) {
            i4 = watchTaskConfig.totalSeconds;
        }
        if ((i6 & 16) != 0) {
            list = watchTaskConfig.list;
        }
        if ((i6 & 32) != 0) {
            i5 = watchTaskConfig.finished;
        }
        if ((i6 & 64) != 0) {
            str2 = watchTaskConfig.descText;
        }
        if ((i6 & 128) != 0) {
            j = watchTaskConfig.statisticsMillisecond;
        }
        long j2 = j;
        int i7 = i5;
        String str3 = str2;
        List list2 = list;
        int i8 = i3;
        return watchTaskConfig.copy(str, i2, i8, i4, list2, i7, str3, j2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCountDown() {
        return this.countDown;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPlaySeconds() {
        return this.playSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalSeconds() {
        return this.totalSeconds;
    }

    @Nullable
    public final List<WatchTaskRewardsConfig> component5() {
        return this.list;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFinished() {
        return this.finished;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescText() {
        return this.descText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getStatisticsMillisecond() {
        return this.statisticsMillisecond;
    }

    @NotNull
    public final WatchTaskConfig copy(@Nullable String taskId, int countDown, int playSeconds, int totalSeconds, @Nullable List<WatchTaskRewardsConfig> list, int finished, @Nullable String descText, long statisticsMillisecond) {
        return new WatchTaskConfig(taskId, countDown, playSeconds, totalSeconds, list, finished, descText, statisticsMillisecond);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchTaskConfig)) {
            return false;
        }
        WatchTaskConfig watchTaskConfig = (WatchTaskConfig) other;
        return Intrinsics.b(this.taskId, watchTaskConfig.taskId) && this.countDown == watchTaskConfig.countDown && this.playSeconds == watchTaskConfig.playSeconds && this.totalSeconds == watchTaskConfig.totalSeconds && Intrinsics.b(this.list, watchTaskConfig.list) && this.finished == watchTaskConfig.finished && Intrinsics.b(this.descText, watchTaskConfig.descText) && this.statisticsMillisecond == watchTaskConfig.statisticsMillisecond;
    }

    public final int getCountDown() {
        return this.countDown;
    }

    @Nullable
    public final String getDescText() {
        return this.descText;
    }

    public final int getFinished() {
        return this.finished;
    }

    @Nullable
    public final List<WatchTaskRewardsConfig> getList() {
        return this.list;
    }

    public final int getPlaySeconds() {
        return this.playSeconds;
    }

    public final long getStatisticsMillisecond() {
        return this.statisticsMillisecond;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTotalSeconds() {
        return this.totalSeconds;
    }

    public int hashCode() {
        String str = this.taskId;
        int iD = ij6.d(this.totalSeconds, ij6.d(this.playSeconds, ij6.d(this.countDown, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31);
        List<WatchTaskRewardsConfig> list = this.list;
        int iD2 = ij6.d(this.finished, (iD + (list == null ? 0 : list.hashCode())) * 31, 31);
        String str2 = this.descText;
        return Long.hashCode(this.statisticsMillisecond) + ((iD2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final void setCountDown(int i2) {
        this.countDown = i2;
    }

    public final void setPlaySeconds(int i2) {
        this.playSeconds = i2;
    }

    public final void setStatisticsMillisecond(long j) {
        this.statisticsMillisecond = j;
    }

    @NotNull
    public String toString() {
        String str = this.taskId;
        int i2 = this.countDown;
        int i3 = this.playSeconds;
        int i4 = this.totalSeconds;
        List<WatchTaskRewardsConfig> list = this.list;
        int i5 = this.finished;
        String str2 = this.descText;
        long j = this.statisticsMillisecond;
        StringBuilder sbL = v10.l(i2, "WatchTaskConfig(taskId=", str, ", countDown=", ", playSeconds=");
        dv9.r(i3, i4, ", totalSeconds=", ", list=", sbL);
        sbL.append(list);
        sbL.append(", finished=");
        sbL.append(i5);
        sbL.append(", descText=");
        qub.y(sbL, str2, ", statisticsMillisecond=", j);
        sbL.append(")");
        return sbL.toString();
    }

    public WatchTaskConfig(@Nullable String str, int i2, int i3, int i4, @Nullable List<WatchTaskRewardsConfig> list, int i5, @Nullable String str2, long j) {
        this.taskId = str;
        this.countDown = i2;
        this.playSeconds = i3;
        this.totalSeconds = i4;
        this.list = list;
        this.finished = i5;
        this.descText = str2;
        this.statisticsMillisecond = j;
    }
}
