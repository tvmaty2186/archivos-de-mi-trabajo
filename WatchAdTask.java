package com.newleaf.app.android.victor.rewards.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003JY\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010,\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/WatchAdTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "times", "", "rewardType", "rewardValue", "interval", "eventId", "", "startTime", "endTime", "enable", "", "<init>", "(IIIILjava/lang/String;IIZ)V", "getTimes", "()I", "getRewardType", "getRewardValue", "setRewardValue", "(I)V", "getInterval", "getEventId", "()Ljava/lang/String;", "getStartTime", "getEndTime", "setEndTime", "getEnable", "()Z", "setEnable", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchAdTask extends BaseBean {
    private boolean enable;

    @SerializedName("end_time")
    private int endTime;

    @SerializedName("event_id")
    @NotNull
    private final String eventId;
    private final int interval;

    @SerializedName("reward_type")
    private final int rewardType;

    @SerializedName("reward_value")
    private int rewardValue;

    @SerializedName("start_time")
    private final int startTime;
    private final int times;

    public /* synthetic */ WatchAdTask(int i2, int i3, int i4, int i5, String str, int i6, int i7, boolean z, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, i4, i5, str, i6, i7, (i8 & 128) != 0 ? false : z);
    }

    public static /* synthetic */ WatchAdTask copy$default(WatchAdTask watchAdTask, int i2, int i3, int i4, int i5, String str, int i6, int i7, boolean z, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = watchAdTask.times;
        }
        if ((i8 & 2) != 0) {
            i3 = watchAdTask.rewardType;
        }
        if ((i8 & 4) != 0) {
            i4 = watchAdTask.rewardValue;
        }
        if ((i8 & 8) != 0) {
            i5 = watchAdTask.interval;
        }
        if ((i8 & 16) != 0) {
            str = watchAdTask.eventId;
        }
        if ((i8 & 32) != 0) {
            i6 = watchAdTask.startTime;
        }
        if ((i8 & 64) != 0) {
            i7 = watchAdTask.endTime;
        }
        if ((i8 & 128) != 0) {
            z = watchAdTask.enable;
        }
        int i9 = i7;
        boolean z2 = z;
        String str2 = str;
        int i10 = i6;
        return watchAdTask.copy(i2, i3, i4, i5, str2, i10, i9, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTimes() {
        return this.times;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRewardType() {
        return this.rewardType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRewardValue() {
        return this.rewardValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getInterval() {
        return this.interval;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final WatchAdTask copy(int times, int rewardType, int rewardValue, int interval, @NotNull String eventId, int startTime, int endTime, boolean enable) {
        eventId.getClass();
        return new WatchAdTask(times, rewardType, rewardValue, interval, eventId, startTime, endTime, enable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchAdTask)) {
            return false;
        }
        WatchAdTask watchAdTask = (WatchAdTask) other;
        return this.times == watchAdTask.times && this.rewardType == watchAdTask.rewardType && this.rewardValue == watchAdTask.rewardValue && this.interval == watchAdTask.interval && Intrinsics.b(this.eventId, watchAdTask.eventId) && this.startTime == watchAdTask.startTime && this.endTime == watchAdTask.endTime && this.enable == watchAdTask.enable;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public final int getRewardValue() {
        return this.rewardValue;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int getTimes() {
        return this.times;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enable) + ij6.d(this.endTime, ij6.d(this.startTime, y02.d(ij6.d(this.interval, ij6.d(this.rewardValue, ij6.d(this.rewardType, Integer.hashCode(this.times) * 31, 31), 31), 31), 31, this.eventId), 31), 31);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEndTime(int i2) {
        this.endTime = i2;
    }

    public final void setRewardValue(int i2) {
        this.rewardValue = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.times;
        int i3 = this.rewardType;
        int i4 = this.rewardValue;
        int i5 = this.interval;
        String str = this.eventId;
        int i6 = this.startTime;
        int i7 = this.endTime;
        boolean z = this.enable;
        StringBuilder sbM = jl5.m(i2, i3, "WatchAdTask(times=", ", rewardType=", ", rewardValue=");
        dv9.r(i4, i5, ", interval=", ", eventId=", sbM);
        yz0.l(i6, str, ", startTime=", ", endTime=", sbM);
        sbM.append(i7);
        sbM.append(", enable=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }

    public WatchAdTask(int i2, int i3, int i4, int i5, @NotNull String str, int i6, int i7, boolean z) {
        str.getClass();
        this.times = i2;
        this.rewardType = i3;
        this.rewardValue = i4;
        this.interval = i5;
        this.eventId = str;
        this.startTime = i6;
        this.endTime = i7;
        this.enable = z;
    }
}
