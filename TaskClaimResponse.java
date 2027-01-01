package com.newleaf.app.android.victor.appchannel;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "reward", "Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse$RewardBean;", "account", "Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse$AccountBean;", "hasRedPoint", "", "<init>", "(Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse$RewardBean;Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse$AccountBean;Z)V", "getReward", "()Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse$RewardBean;", "getAccount", "()Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse$AccountBean;", "getHasRedPoint", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RewardBean", "AccountBean", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TaskClaimResponse extends BaseBean {

    @Nullable
    private final AccountBean account;
    private final boolean hasRedPoint;

    @Nullable
    private final RewardBean reward;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse$AccountBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bonus", "", "coins", "<init>", "(II)V", "getBonus", "()I", "getCoins", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AccountBean extends BaseBean {
        private final int bonus;
        private final int coins;

        public AccountBean(int i2, int i3) {
            this.bonus = i2;
            this.coins = i3;
        }

        public static /* synthetic */ AccountBean copy$default(AccountBean accountBean, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = accountBean.bonus;
            }
            if ((i4 & 2) != 0) {
                i3 = accountBean.coins;
            }
            return accountBean.copy(i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBonus() {
            return this.bonus;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCoins() {
            return this.coins;
        }

        @NotNull
        public final AccountBean copy(int bonus, int coins) {
            return new AccountBean(bonus, coins);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccountBean)) {
                return false;
            }
            AccountBean accountBean = (AccountBean) other;
            return this.bonus == accountBean.bonus && this.coins == accountBean.coins;
        }

        public final int getBonus() {
            return this.bonus;
        }

        public final int getCoins() {
            return this.coins;
        }

        public int hashCode() {
            return Integer.hashCode(this.coins) + (Integer.hashCode(this.bonus) * 31);
        }

        @NotNull
        public String toString() {
            return ij6.j(this.bonus, this.coins, "AccountBean(bonus=", ", coins=", ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse$RewardBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bonus", "", "bonus_expire_day", "<init>", "(II)V", "getBonus", "()I", "getBonus_expire_day", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RewardBean extends BaseBean {
        private final int bonus;
        private final int bonus_expire_day;

        public RewardBean(int i2, int i3) {
            this.bonus = i2;
            this.bonus_expire_day = i3;
        }

        public static /* synthetic */ RewardBean copy$default(RewardBean rewardBean, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = rewardBean.bonus;
            }
            if ((i4 & 2) != 0) {
                i3 = rewardBean.bonus_expire_day;
            }
            return rewardBean.copy(i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBonus() {
            return this.bonus;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBonus_expire_day() {
            return this.bonus_expire_day;
        }

        @NotNull
        public final RewardBean copy(int bonus, int bonus_expire_day) {
            return new RewardBean(bonus, bonus_expire_day);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RewardBean)) {
                return false;
            }
            RewardBean rewardBean = (RewardBean) other;
            return this.bonus == rewardBean.bonus && this.bonus_expire_day == rewardBean.bonus_expire_day;
        }

        public final int getBonus() {
            return this.bonus;
        }

        public final int getBonus_expire_day() {
            return this.bonus_expire_day;
        }

        public int hashCode() {
            return Integer.hashCode(this.bonus_expire_day) + (Integer.hashCode(this.bonus) * 31);
        }

        @NotNull
        public String toString() {
            return ij6.j(this.bonus, this.bonus_expire_day, "RewardBean(bonus=", ", bonus_expire_day=", ")");
        }
    }

    public TaskClaimResponse(@Nullable RewardBean rewardBean, @Nullable AccountBean accountBean, boolean z) {
        this.reward = rewardBean;
        this.account = accountBean;
        this.hasRedPoint = z;
    }

    public static /* synthetic */ TaskClaimResponse copy$default(TaskClaimResponse taskClaimResponse, RewardBean rewardBean, AccountBean accountBean, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rewardBean = taskClaimResponse.reward;
        }
        if ((i2 & 2) != 0) {
            accountBean = taskClaimResponse.account;
        }
        if ((i2 & 4) != 0) {
            z = taskClaimResponse.hasRedPoint;
        }
        return taskClaimResponse.copy(rewardBean, accountBean, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RewardBean getReward() {
        return this.reward;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AccountBean getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @NotNull
    public final TaskClaimResponse copy(@Nullable RewardBean reward, @Nullable AccountBean account, boolean hasRedPoint) {
        return new TaskClaimResponse(reward, account, hasRedPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskClaimResponse)) {
            return false;
        }
        TaskClaimResponse taskClaimResponse = (TaskClaimResponse) other;
        return Intrinsics.b(this.reward, taskClaimResponse.reward) && Intrinsics.b(this.account, taskClaimResponse.account) && this.hasRedPoint == taskClaimResponse.hasRedPoint;
    }

    @Nullable
    public final AccountBean getAccount() {
        return this.account;
    }

    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @Nullable
    public final RewardBean getReward() {
        return this.reward;
    }

    public int hashCode() {
        RewardBean rewardBean = this.reward;
        int iHashCode = (rewardBean == null ? 0 : rewardBean.hashCode()) * 31;
        AccountBean accountBean = this.account;
        return Boolean.hashCode(this.hasRedPoint) + ((iHashCode + (accountBean != null ? accountBean.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        RewardBean rewardBean = this.reward;
        AccountBean accountBean = this.account;
        boolean z = this.hasRedPoint;
        StringBuilder sb = new StringBuilder("TaskClaimResponse(reward=");
        sb.append(rewardBean);
        sb.append(", account=");
        sb.append(accountBean);
        sb.append(", hasRedPoint=");
        return js1.l(sb, z, ")");
    }

    public /* synthetic */ TaskClaimResponse(RewardBean rewardBean, AccountBean accountBean, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(rewardBean, accountBean, (i2 & 4) != 0 ? false : z);
    }
}
