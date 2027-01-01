package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.JumpValue;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/LikeBookTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "condition", "", "conditionValue", "rewardType", "rewardValue", "jumpPos", "jumpValue", "Lcom/newleaf/app/android/victor/bean/JumpValue;", NotificationCompat.CATEGORY_STATUS, "<init>", "(IIIIILcom/newleaf/app/android/victor/bean/JumpValue;I)V", "getCondition", "()I", "getConditionValue", "getRewardType", "getRewardValue", "getJumpPos", "getJumpValue", "()Lcom/newleaf/app/android/victor/bean/JumpValue;", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LikeBookTask extends BaseBean {
    private final int condition;

    @SerializedName("condition_value")
    private final int conditionValue;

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

    public LikeBookTask(int i2, int i3, int i4, int i5, int i6, @Nullable JumpValue jumpValue, int i7) {
        this.condition = i2;
        this.conditionValue = i3;
        this.rewardType = i4;
        this.rewardValue = i5;
        this.jumpPos = i6;
        this.jumpValue = jumpValue;
        this.status = i7;
    }

    public static /* synthetic */ LikeBookTask copy$default(LikeBookTask likeBookTask, int i2, int i3, int i4, int i5, int i6, JumpValue jumpValue, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = likeBookTask.condition;
        }
        if ((i8 & 2) != 0) {
            i3 = likeBookTask.conditionValue;
        }
        if ((i8 & 4) != 0) {
            i4 = likeBookTask.rewardType;
        }
        if ((i8 & 8) != 0) {
            i5 = likeBookTask.rewardValue;
        }
        if ((i8 & 16) != 0) {
            i6 = likeBookTask.jumpPos;
        }
        if ((i8 & 32) != 0) {
            jumpValue = likeBookTask.jumpValue;
        }
        if ((i8 & 64) != 0) {
            i7 = likeBookTask.status;
        }
        JumpValue jumpValue2 = jumpValue;
        int i9 = i7;
        int i10 = i6;
        int i11 = i4;
        return likeBookTask.copy(i2, i3, i11, i5, i10, jumpValue2, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getConditionValue() {
        return this.conditionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRewardType() {
        return this.rewardType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRewardValue() {
        return this.rewardValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getJumpPos() {
        return this.jumpPos;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final JumpValue getJumpValue() {
        return this.jumpValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final LikeBookTask copy(int condition, int conditionValue, int rewardType, int rewardValue, int jumpPos, @Nullable JumpValue jumpValue, int status) {
        return new LikeBookTask(condition, conditionValue, rewardType, rewardValue, jumpPos, jumpValue, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LikeBookTask)) {
            return false;
        }
        LikeBookTask likeBookTask = (LikeBookTask) other;
        return this.condition == likeBookTask.condition && this.conditionValue == likeBookTask.conditionValue && this.rewardType == likeBookTask.rewardType && this.rewardValue == likeBookTask.rewardValue && this.jumpPos == likeBookTask.jumpPos && Intrinsics.b(this.jumpValue, likeBookTask.jumpValue) && this.status == likeBookTask.status;
    }

    public final int getCondition() {
        return this.condition;
    }

    public final int getConditionValue() {
        return this.conditionValue;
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
        int iD = ij6.d(this.jumpPos, ij6.d(this.rewardValue, ij6.d(this.rewardType, ij6.d(this.conditionValue, Integer.hashCode(this.condition) * 31, 31), 31), 31), 31);
        JumpValue jumpValue = this.jumpValue;
        return Integer.hashCode(this.status) + ((iD + (jumpValue == null ? 0 : jumpValue.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.condition;
        int i3 = this.conditionValue;
        int i4 = this.rewardType;
        int i5 = this.rewardValue;
        int i6 = this.jumpPos;
        JumpValue jumpValue = this.jumpValue;
        int i7 = this.status;
        StringBuilder sbM = jl5.m(i2, i3, "LikeBookTask(condition=", ", conditionValue=", ", rewardType=");
        dv9.r(i4, i5, ", rewardValue=", ", jumpPos=", sbM);
        sbM.append(i6);
        sbM.append(", jumpValue=");
        sbM.append(jumpValue);
        sbM.append(", status=");
        return js1.k(sbM, ")", i7);
    }
}
