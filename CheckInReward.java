package com.newleaf.app.android.victor.rewards.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInReward;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "rewardType", "", "rewardValue", "adRewardType", "adRewardValue", "<init>", "(IIII)V", "getRewardType", "()I", "getRewardValue", "getAdRewardType", "getAdRewardValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckInReward extends BaseBean {

    @SerializedName("ad_reward_type")
    private final int adRewardType;

    @SerializedName("ad_reward_value")
    private final int adRewardValue;

    @SerializedName("reward_type")
    private final int rewardType;

    @SerializedName("reward_value")
    private final int rewardValue;

    public CheckInReward(int i2, int i3, int i4, int i5) {
        this.rewardType = i2;
        this.rewardValue = i3;
        this.adRewardType = i4;
        this.adRewardValue = i5;
    }

    public static /* synthetic */ CheckInReward copy$default(CheckInReward checkInReward, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = checkInReward.rewardType;
        }
        if ((i6 & 2) != 0) {
            i3 = checkInReward.rewardValue;
        }
        if ((i6 & 4) != 0) {
            i4 = checkInReward.adRewardType;
        }
        if ((i6 & 8) != 0) {
            i5 = checkInReward.adRewardValue;
        }
        return checkInReward.copy(i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRewardType() {
        return this.rewardType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRewardValue() {
        return this.rewardValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAdRewardType() {
        return this.adRewardType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAdRewardValue() {
        return this.adRewardValue;
    }

    @NotNull
    public final CheckInReward copy(int rewardType, int rewardValue, int adRewardType, int adRewardValue) {
        return new CheckInReward(rewardType, rewardValue, adRewardType, adRewardValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInReward)) {
            return false;
        }
        CheckInReward checkInReward = (CheckInReward) other;
        return this.rewardType == checkInReward.rewardType && this.rewardValue == checkInReward.rewardValue && this.adRewardType == checkInReward.adRewardType && this.adRewardValue == checkInReward.adRewardValue;
    }

    public final int getAdRewardType() {
        return this.adRewardType;
    }

    public final int getAdRewardValue() {
        return this.adRewardValue;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public final int getRewardValue() {
        return this.rewardValue;
    }

    public int hashCode() {
        return Integer.hashCode(this.adRewardValue) + ij6.d(this.adRewardType, ij6.d(this.rewardValue, Integer.hashCode(this.rewardType) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return js1.h(this.adRewardType, this.adRewardValue, ", adRewardValue=", ")", jl5.m(this.rewardType, this.rewardValue, "CheckInReward(rewardType=", ", rewardValue=", ", adRewardType="));
    }
}
