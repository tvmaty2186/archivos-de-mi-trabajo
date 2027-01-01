package com.newleaf.app.android.victor.rewards.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import defpackage.dv9;
import defpackage.js1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003JU\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010&\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "condition", "", "name", "", "ruleExplain", "everyDayCheckIn", "Lcom/newleaf/app/android/victor/rewards/bean/CheckInTask;", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "rewards", "Lcom/newleaf/app/android/victor/rewards/bean/CheckInReward;", "hasRedPoint", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/rewards/bean/CheckInTask;Lcom/newleaf/app/android/victor/bean/Account;Lcom/newleaf/app/android/victor/rewards/bean/CheckInReward;Z)V", "getCondition", "()I", "getName", "()Ljava/lang/String;", "getRuleExplain", "getEveryDayCheckIn", "()Lcom/newleaf/app/android/victor/rewards/bean/CheckInTask;", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getRewards", "()Lcom/newleaf/app/android/victor/rewards/bean/CheckInReward;", "getHasRedPoint", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckInResp extends BaseBean {

    @Nullable
    private final Account account;
    private final int condition;

    @SerializedName("every_day_checkIn")
    @Nullable
    private final CheckInTask everyDayCheckIn;
    private final boolean hasRedPoint;

    @NotNull
    private final String name;

    @Nullable
    private final CheckInReward rewards;

    @SerializedName("rule_explain")
    @NotNull
    private final String ruleExplain;

    public CheckInResp(int i2, @NotNull String str, @NotNull String str2, @Nullable CheckInTask checkInTask, @Nullable Account account, @Nullable CheckInReward checkInReward, boolean z) {
        str.getClass();
        str2.getClass();
        this.condition = i2;
        this.name = str;
        this.ruleExplain = str2;
        this.everyDayCheckIn = checkInTask;
        this.account = account;
        this.rewards = checkInReward;
        this.hasRedPoint = z;
    }

    public static /* synthetic */ CheckInResp copy$default(CheckInResp checkInResp, int i2, String str, String str2, CheckInTask checkInTask, Account account, CheckInReward checkInReward, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = checkInResp.condition;
        }
        if ((i3 & 2) != 0) {
            str = checkInResp.name;
        }
        if ((i3 & 4) != 0) {
            str2 = checkInResp.ruleExplain;
        }
        if ((i3 & 8) != 0) {
            checkInTask = checkInResp.everyDayCheckIn;
        }
        if ((i3 & 16) != 0) {
            account = checkInResp.account;
        }
        if ((i3 & 32) != 0) {
            checkInReward = checkInResp.rewards;
        }
        if ((i3 & 64) != 0) {
            z = checkInResp.hasRedPoint;
        }
        CheckInReward checkInReward2 = checkInReward;
        boolean z2 = z;
        Account account2 = account;
        String str3 = str2;
        return checkInResp.copy(i2, str, str3, checkInTask, account2, checkInReward2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCondition() {
        return this.condition;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRuleExplain() {
        return this.ruleExplain;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CheckInTask getEveryDayCheckIn() {
        return this.everyDayCheckIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CheckInReward getRewards() {
        return this.rewards;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @NotNull
    public final CheckInResp copy(int condition, @NotNull String name, @NotNull String ruleExplain, @Nullable CheckInTask everyDayCheckIn, @Nullable Account account, @Nullable CheckInReward rewards, boolean hasRedPoint) {
        name.getClass();
        ruleExplain.getClass();
        return new CheckInResp(condition, name, ruleExplain, everyDayCheckIn, account, rewards, hasRedPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInResp)) {
            return false;
        }
        CheckInResp checkInResp = (CheckInResp) other;
        return this.condition == checkInResp.condition && Intrinsics.b(this.name, checkInResp.name) && Intrinsics.b(this.ruleExplain, checkInResp.ruleExplain) && Intrinsics.b(this.everyDayCheckIn, checkInResp.everyDayCheckIn) && Intrinsics.b(this.account, checkInResp.account) && Intrinsics.b(this.rewards, checkInResp.rewards) && this.hasRedPoint == checkInResp.hasRedPoint;
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getCondition() {
        return this.condition;
    }

    @Nullable
    public final CheckInTask getEveryDayCheckIn() {
        return this.everyDayCheckIn;
    }

    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final CheckInReward getRewards() {
        return this.rewards;
    }

    @NotNull
    public final String getRuleExplain() {
        return this.ruleExplain;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(Integer.hashCode(this.condition) * 31, 31, this.name), 31, this.ruleExplain);
        CheckInTask checkInTask = this.everyDayCheckIn;
        int iHashCode = (iD + (checkInTask == null ? 0 : checkInTask.hashCode())) * 31;
        Account account = this.account;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        CheckInReward checkInReward = this.rewards;
        return Boolean.hashCode(this.hasRedPoint) + ((iHashCode2 + (checkInReward != null ? checkInReward.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.condition;
        String str = this.name;
        String str2 = this.ruleExplain;
        CheckInTask checkInTask = this.everyDayCheckIn;
        Account account = this.account;
        CheckInReward checkInReward = this.rewards;
        boolean z = this.hasRedPoint;
        StringBuilder sbN = dv9.n(i2, "CheckInResp(condition=", ", name=", str, ", ruleExplain=");
        sbN.append(str2);
        sbN.append(", everyDayCheckIn=");
        sbN.append(checkInTask);
        sbN.append(", account=");
        sbN.append(account);
        sbN.append(", rewards=");
        sbN.append(checkInReward);
        sbN.append(", hasRedPoint=");
        return js1.l(sbN, z, ")");
    }
}
