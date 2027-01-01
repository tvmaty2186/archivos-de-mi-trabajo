package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/RewardTaskStatus;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "has_unfinished_tasks", "", "advUnlock", "Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "<init>", "(ZLcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;)V", "getHas_unfinished_tasks", "()Z", "getAdvUnlock", "()Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardTaskStatus extends BaseBean {

    @Nullable
    private final AdvUnlockEntity advUnlock;
    private final boolean has_unfinished_tasks;

    public /* synthetic */ RewardTaskStatus(boolean z, AdvUnlockEntity advUnlockEntity, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : advUnlockEntity);
    }

    public static /* synthetic */ RewardTaskStatus copy$default(RewardTaskStatus rewardTaskStatus, boolean z, AdvUnlockEntity advUnlockEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = rewardTaskStatus.has_unfinished_tasks;
        }
        if ((i2 & 2) != 0) {
            advUnlockEntity = rewardTaskStatus.advUnlock;
        }
        return rewardTaskStatus.copy(z, advUnlockEntity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHas_unfinished_tasks() {
        return this.has_unfinished_tasks;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AdvUnlockEntity getAdvUnlock() {
        return this.advUnlock;
    }

    @NotNull
    public final RewardTaskStatus copy(boolean has_unfinished_tasks, @Nullable AdvUnlockEntity advUnlock) {
        return new RewardTaskStatus(has_unfinished_tasks, advUnlock);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardTaskStatus)) {
            return false;
        }
        RewardTaskStatus rewardTaskStatus = (RewardTaskStatus) other;
        return this.has_unfinished_tasks == rewardTaskStatus.has_unfinished_tasks && Intrinsics.b(this.advUnlock, rewardTaskStatus.advUnlock);
    }

    @Nullable
    public final AdvUnlockEntity getAdvUnlock() {
        return this.advUnlock;
    }

    public final boolean getHas_unfinished_tasks() {
        return this.has_unfinished_tasks;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.has_unfinished_tasks) * 31;
        AdvUnlockEntity advUnlockEntity = this.advUnlock;
        return iHashCode + (advUnlockEntity == null ? 0 : advUnlockEntity.hashCode());
    }

    @NotNull
    public String toString() {
        return "RewardTaskStatus(has_unfinished_tasks=" + this.has_unfinished_tasks + ", advUnlock=" + this.advUnlock + ")";
    }

    public RewardTaskStatus(boolean z, @Nullable AdvUnlockEntity advUnlockEntity) {
        this.has_unfinished_tasks = z;
        this.advUnlock = advUnlockEntity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RewardTaskStatus() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }
}
