package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.JumpValue;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/RechargeTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "rewardType", "", "rewardValue", NotificationCompat.CATEGORY_STATUS, "jumpPos", "jumpValue", "Lcom/newleaf/app/android/victor/bean/JumpValue;", "<init>", "(IIIILcom/newleaf/app/android/victor/bean/JumpValue;)V", "getRewardType", "()I", "getRewardValue", "getStatus", "getJumpPos", "getJumpValue", "()Lcom/newleaf/app/android/victor/bean/JumpValue;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RechargeTask extends BaseBean {

    @SerializedName("jump_pos")
    private final int jumpPos;

    @SerializedName("jump_value")
    @Nullable
    private final JumpValue jumpValue;

    @SerializedName("reward_type")
    private final int rewardType;

    @SerializedName("reward_value")
    private final int rewardValue;
    private final int status;

    public RechargeTask(int i2, int i3, int i4, int i5, @Nullable JumpValue jumpValue) {
        this.rewardType = i2;
        this.rewardValue = i3;
        this.status = i4;
        this.jumpPos = i5;
        this.jumpValue = jumpValue;
    }

    public static /* synthetic */ RechargeTask copy$default(RechargeTask rechargeTask, int i2, int i3, int i4, int i5, JumpValue jumpValue, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = rechargeTask.rewardType;
        }
        if ((i6 & 2) != 0) {
            i3 = rechargeTask.rewardValue;
        }
        if ((i6 & 4) != 0) {
            i4 = rechargeTask.status;
        }
        if ((i6 & 8) != 0) {
            i5 = rechargeTask.jumpPos;
        }
        if ((i6 & 16) != 0) {
            jumpValue = rechargeTask.jumpValue;
        }
        JumpValue jumpValue2 = jumpValue;
        int i7 = i4;
        return rechargeTask.copy(i2, i3, i7, i5, jumpValue2);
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
    public final int getStatus() {
        return this.status;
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

    @NotNull
    public final RechargeTask copy(int rewardType, int rewardValue, int status, int jumpPos, @Nullable JumpValue jumpValue) {
        return new RechargeTask(rewardType, rewardValue, status, jumpPos, jumpValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargeTask)) {
            return false;
        }
        RechargeTask rechargeTask = (RechargeTask) other;
        return this.rewardType == rechargeTask.rewardType && this.rewardValue == rechargeTask.rewardValue && this.status == rechargeTask.status && this.jumpPos == rechargeTask.jumpPos && Intrinsics.b(this.jumpValue, rechargeTask.jumpValue);
    }

    public final int getJumpPos() {
        return this.jumpPos;
    }

    @Nullable
    public final JumpValue getJumpValue() {
        return this.jumpValue;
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
        int iD = ij6.d(this.jumpPos, ij6.d(this.status, ij6.d(this.rewardValue, Integer.hashCode(this.rewardType) * 31, 31), 31), 31);
        JumpValue jumpValue = this.jumpValue;
        return iD + (jumpValue == null ? 0 : jumpValue.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.rewardType;
        int i3 = this.rewardValue;
        int i4 = this.status;
        int i5 = this.jumpPos;
        JumpValue jumpValue = this.jumpValue;
        StringBuilder sbM = jl5.m(i2, i3, "RechargeTask(rewardType=", ", rewardValue=", ", status=");
        dv9.r(i4, i5, ", jumpPos=", ", jumpValue=", sbM);
        sbM.append(jumpValue);
        sbM.append(")");
        return sbM.toString();
    }
}
