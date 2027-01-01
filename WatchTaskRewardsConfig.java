package com.newleaf.app.android.victor.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Je\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u000bHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/bean/WatchTaskRewardsConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "rewardSeconds", "", "rewardType", "rewardValue", "jumpPos", "jumpValue", "Lcom/newleaf/app/android/victor/bean/JumpValue;", NotificationCompat.CATEGORY_STATUS, "eventId", "", "laps", "lapsBonus", "<init>", "(IIIILcom/newleaf/app/android/victor/bean/JumpValue;ILjava/lang/String;II)V", "getRewardSeconds", "()I", "getRewardType", "getRewardValue", "getJumpPos", "getJumpValue", "()Lcom/newleaf/app/android/victor/bean/JumpValue;", "getStatus", "getEventId", "()Ljava/lang/String;", "getLaps", "getLapsBonus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchTaskRewardsConfig extends BaseBean {

    @SerializedName("event_id")
    @NotNull
    private final String eventId;

    @SerializedName("jump_pos")
    private final int jumpPos;

    @SerializedName("jump_value")
    @Nullable
    private final JumpValue jumpValue;
    private final int laps;

    @SerializedName("laps_bonus")
    private final int lapsBonus;

    @SerializedName("condition_value")
    private final int rewardSeconds;

    @SerializedName("reward_type")
    private final int rewardType;

    @SerializedName("reward_value")
    private final int rewardValue;
    private final int status;

    public WatchTaskRewardsConfig(int i2, int i3, int i4, int i5, @Nullable JumpValue jumpValue, int i6, @NotNull String str, int i7, int i8) {
        str.getClass();
        this.rewardSeconds = i2;
        this.rewardType = i3;
        this.rewardValue = i4;
        this.jumpPos = i5;
        this.jumpValue = jumpValue;
        this.status = i6;
        this.eventId = str;
        this.laps = i7;
        this.lapsBonus = i8;
    }

    public static /* synthetic */ WatchTaskRewardsConfig copy$default(WatchTaskRewardsConfig watchTaskRewardsConfig, int i2, int i3, int i4, int i5, JumpValue jumpValue, int i6, String str, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i2 = watchTaskRewardsConfig.rewardSeconds;
        }
        if ((i9 & 2) != 0) {
            i3 = watchTaskRewardsConfig.rewardType;
        }
        if ((i9 & 4) != 0) {
            i4 = watchTaskRewardsConfig.rewardValue;
        }
        if ((i9 & 8) != 0) {
            i5 = watchTaskRewardsConfig.jumpPos;
        }
        if ((i9 & 16) != 0) {
            jumpValue = watchTaskRewardsConfig.jumpValue;
        }
        if ((i9 & 32) != 0) {
            i6 = watchTaskRewardsConfig.status;
        }
        if ((i9 & 64) != 0) {
            str = watchTaskRewardsConfig.eventId;
        }
        if ((i9 & 128) != 0) {
            i7 = watchTaskRewardsConfig.laps;
        }
        if ((i9 & 256) != 0) {
            i8 = watchTaskRewardsConfig.lapsBonus;
        }
        int i10 = i7;
        int i11 = i8;
        int i12 = i6;
        String str2 = str;
        JumpValue jumpValue2 = jumpValue;
        int i13 = i4;
        return watchTaskRewardsConfig.copy(i2, i3, i13, i5, jumpValue2, i12, str2, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRewardSeconds() {
        return this.rewardSeconds;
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
    public final int getJumpPos() {
        return this.jumpPos;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JumpValue getJumpValue() {
        return this.jumpValue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLaps() {
        return this.laps;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getLapsBonus() {
        return this.lapsBonus;
    }

    @NotNull
    public final WatchTaskRewardsConfig copy(int rewardSeconds, int rewardType, int rewardValue, int jumpPos, @Nullable JumpValue jumpValue, int status, @NotNull String eventId, int laps, int lapsBonus) {
        eventId.getClass();
        return new WatchTaskRewardsConfig(rewardSeconds, rewardType, rewardValue, jumpPos, jumpValue, status, eventId, laps, lapsBonus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchTaskRewardsConfig)) {
            return false;
        }
        WatchTaskRewardsConfig watchTaskRewardsConfig = (WatchTaskRewardsConfig) other;
        return this.rewardSeconds == watchTaskRewardsConfig.rewardSeconds && this.rewardType == watchTaskRewardsConfig.rewardType && this.rewardValue == watchTaskRewardsConfig.rewardValue && this.jumpPos == watchTaskRewardsConfig.jumpPos && Intrinsics.b(this.jumpValue, watchTaskRewardsConfig.jumpValue) && this.status == watchTaskRewardsConfig.status && Intrinsics.b(this.eventId, watchTaskRewardsConfig.eventId) && this.laps == watchTaskRewardsConfig.laps && this.lapsBonus == watchTaskRewardsConfig.lapsBonus;
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    public final int getJumpPos() {
        return this.jumpPos;
    }

    @Nullable
    public final JumpValue getJumpValue() {
        return this.jumpValue;
    }

    public final int getLaps() {
        return this.laps;
    }

    public final int getLapsBonus() {
        return this.lapsBonus;
    }

    public final int getRewardSeconds() {
        return this.rewardSeconds;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public final int getRewardValue() {
        return this.rewardValue;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iD = ij6.d(this.jumpPos, ij6.d(this.rewardValue, ij6.d(this.rewardType, Integer.hashCode(this.rewardSeconds) * 31, 31), 31), 31);
        JumpValue jumpValue = this.jumpValue;
        return Integer.hashCode(this.lapsBonus) + ij6.d(this.laps, y02.d(ij6.d(this.status, (iD + (jumpValue == null ? 0 : jumpValue.hashCode())) * 31, 31), 31, this.eventId), 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.rewardSeconds;
        int i3 = this.rewardType;
        int i4 = this.rewardValue;
        int i5 = this.jumpPos;
        JumpValue jumpValue = this.jumpValue;
        int i6 = this.status;
        String str = this.eventId;
        int i7 = this.laps;
        int i8 = this.lapsBonus;
        StringBuilder sbM = jl5.m(i2, i3, "WatchTaskRewardsConfig(rewardSeconds=", ", rewardType=", ", rewardValue=");
        dv9.r(i4, i5, ", jumpPos=", ", jumpValue=", sbM);
        sbM.append(jumpValue);
        sbM.append(", status=");
        sbM.append(i6);
        sbM.append(", eventId=");
        yz0.l(i7, str, ", laps=", ", lapsBonus=", sbM);
        return js1.k(sbM, ")", i8);
    }
}
