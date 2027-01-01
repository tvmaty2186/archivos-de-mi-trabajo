package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.JumpValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/LikeBookTaskParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "jumpPos", "", "jumpValue", "Lcom/newleaf/app/android/victor/bean/JumpValue;", "<init>", "(ILcom/newleaf/app/android/victor/bean/JumpValue;)V", "getJumpPos", "()I", "getJumpValue", "()Lcom/newleaf/app/android/victor/bean/JumpValue;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LikeBookTaskParams extends BaseBean {
    private final int jumpPos;

    @Nullable
    private final JumpValue jumpValue;

    public LikeBookTaskParams(int i2, @Nullable JumpValue jumpValue) {
        this.jumpPos = i2;
        this.jumpValue = jumpValue;
    }

    public static /* synthetic */ LikeBookTaskParams copy$default(LikeBookTaskParams likeBookTaskParams, int i2, JumpValue jumpValue, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = likeBookTaskParams.jumpPos;
        }
        if ((i3 & 2) != 0) {
            jumpValue = likeBookTaskParams.jumpValue;
        }
        return likeBookTaskParams.copy(i2, jumpValue);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getJumpPos() {
        return this.jumpPos;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JumpValue getJumpValue() {
        return this.jumpValue;
    }

    @NotNull
    public final LikeBookTaskParams copy(int jumpPos, @Nullable JumpValue jumpValue) {
        return new LikeBookTaskParams(jumpPos, jumpValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LikeBookTaskParams)) {
            return false;
        }
        LikeBookTaskParams likeBookTaskParams = (LikeBookTaskParams) other;
        return this.jumpPos == likeBookTaskParams.jumpPos && Intrinsics.b(this.jumpValue, likeBookTaskParams.jumpValue);
    }

    public final int getJumpPos() {
        return this.jumpPos;
    }

    @Nullable
    public final JumpValue getJumpValue() {
        return this.jumpValue;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.jumpPos) * 31;
        JumpValue jumpValue = this.jumpValue;
        return iHashCode + (jumpValue == null ? 0 : jumpValue.hashCode());
    }

    @NotNull
    public String toString() {
        return "LikeBookTaskParams(jumpPos=" + this.jumpPos + ", jumpValue=" + this.jumpValue + ")";
    }
}
