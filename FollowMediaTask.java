package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/FollowMediaTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "rewardType", "", "rewardValue", NotificationCompat.CATEGORY_STATUS, "url", "", "<init>", "(IIILjava/lang/String;)V", "getRewardType", "()I", "getRewardValue", "getStatus", "getUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FollowMediaTask extends BaseBean {

    @SerializedName("reward_type")
    private final int rewardType;

    @SerializedName("reward_value")
    private final int rewardValue;
    private final int status;

    @Nullable
    private final String url;

    public FollowMediaTask(int i2, int i3, int i4, @Nullable String str) {
        this.rewardType = i2;
        this.rewardValue = i3;
        this.status = i4;
        this.url = str;
    }

    public static /* synthetic */ FollowMediaTask copy$default(FollowMediaTask followMediaTask, int i2, int i3, int i4, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = followMediaTask.rewardType;
        }
        if ((i5 & 2) != 0) {
            i3 = followMediaTask.rewardValue;
        }
        if ((i5 & 4) != 0) {
            i4 = followMediaTask.status;
        }
        if ((i5 & 8) != 0) {
            str = followMediaTask.url;
        }
        return followMediaTask.copy(i2, i3, i4, str);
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

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final FollowMediaTask copy(int rewardType, int rewardValue, int status, @Nullable String url) {
        return new FollowMediaTask(rewardType, rewardValue, status, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FollowMediaTask)) {
            return false;
        }
        FollowMediaTask followMediaTask = (FollowMediaTask) other;
        return this.rewardType == followMediaTask.rewardType && this.rewardValue == followMediaTask.rewardValue && this.status == followMediaTask.status && Intrinsics.b(this.url, followMediaTask.url);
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

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iD = ij6.d(this.status, ij6.d(this.rewardValue, Integer.hashCode(this.rewardType) * 31, 31), 31);
        String str = this.url;
        return iD + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.rewardType;
        int i3 = this.rewardValue;
        int i4 = this.status;
        String str = this.url;
        StringBuilder sbM = jl5.m(i2, i3, "FollowMediaTask(rewardType=", ", rewardValue=", ", status=");
        sbM.append(i4);
        sbM.append(", url=");
        sbM.append(str);
        sbM.append(")");
        return sbM.toString();
    }
}
