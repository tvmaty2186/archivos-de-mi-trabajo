package com.newleaf.app.android.victor.player.ad;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003JF\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/RewardVideoCardData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "taskType", "", "condition", "coins", "taskName", "", "moduleName", "<init>", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getTaskType", "()I", "getCondition", "getCoins", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTaskName", "()Ljava/lang/String;", "getModuleName", "component1", "component2", "component3", "component4", "component5", "copy", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/player/ad/RewardVideoCardData;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardVideoCardData extends BaseBean {

    @Nullable
    private final Integer coins;
    private final int condition;

    @Nullable
    private final String moduleName;

    @Nullable
    private final String taskName;
    private final int taskType;

    public /* synthetic */ RewardVideoCardData(int i2, int i3, Integer num, String str, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i4 & 4) != 0 ? null : num, str, str2);
    }

    public static /* synthetic */ RewardVideoCardData copy$default(RewardVideoCardData rewardVideoCardData, int i2, int i3, Integer num, String str, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = rewardVideoCardData.taskType;
        }
        if ((i4 & 2) != 0) {
            i3 = rewardVideoCardData.condition;
        }
        if ((i4 & 4) != 0) {
            num = rewardVideoCardData.coins;
        }
        if ((i4 & 8) != 0) {
            str = rewardVideoCardData.taskName;
        }
        if ((i4 & 16) != 0) {
            str2 = rewardVideoCardData.moduleName;
        }
        String str3 = str2;
        Integer num2 = num;
        return rewardVideoCardData.copy(i2, i3, num2, str, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskType() {
        return this.taskType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCondition() {
        return this.condition;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCoins() {
        return this.coins;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTaskName() {
        return this.taskName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    public final RewardVideoCardData copy(int taskType, int condition, @Nullable Integer coins, @Nullable String taskName, @Nullable String moduleName) {
        return new RewardVideoCardData(taskType, condition, coins, taskName, moduleName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardVideoCardData)) {
            return false;
        }
        RewardVideoCardData rewardVideoCardData = (RewardVideoCardData) other;
        return this.taskType == rewardVideoCardData.taskType && this.condition == rewardVideoCardData.condition && Intrinsics.b(this.coins, rewardVideoCardData.coins) && Intrinsics.b(this.taskName, rewardVideoCardData.taskName) && Intrinsics.b(this.moduleName, rewardVideoCardData.moduleName);
    }

    @Nullable
    public final Integer getCoins() {
        return this.coins;
    }

    public final int getCondition() {
        return this.condition;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final String getTaskName() {
        return this.taskName;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public int hashCode() {
        int iD = ij6.d(this.condition, Integer.hashCode(this.taskType) * 31, 31);
        Integer num = this.coins;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.taskName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.moduleName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.taskType;
        int i3 = this.condition;
        Integer num = this.coins;
        String str = this.taskName;
        String str2 = this.moduleName;
        StringBuilder sbM = jl5.m(i2, i3, "RewardVideoCardData(taskType=", ", condition=", ", coins=");
        sbM.append(num);
        sbM.append(", taskName=");
        sbM.append(str);
        sbM.append(", moduleName=");
        return dv9.l(sbM, str2, ")");
    }

    public RewardVideoCardData(int i2, int i3, @Nullable Integer num, @Nullable String str, @Nullable String str2) {
        this.taskType = i2;
        this.condition = i3;
        this.coins = num;
        this.taskName = str;
        this.moduleName = str2;
    }
}
