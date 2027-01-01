package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/CompletePlayRewardResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", "receivedBonus", "rewardText", "", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "<init>", "(IILjava/lang/String;Lcom/newleaf/app/android/victor/bean/Account;)V", "getStatus", "()I", "getReceivedBonus", "getRewardText", "()Ljava/lang/String;", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CompletePlayRewardResp extends BaseBean {

    @Nullable
    private final Account account;

    @SerializedName("received_bonus")
    private final int receivedBonus;

    @SerializedName("finish_play_reward_text")
    @Nullable
    private final String rewardText;
    private final int status;

    public CompletePlayRewardResp(int i2, int i3, @Nullable String str, @Nullable Account account) {
        this.status = i2;
        this.receivedBonus = i3;
        this.rewardText = str;
        this.account = account;
    }

    public static /* synthetic */ CompletePlayRewardResp copy$default(CompletePlayRewardResp completePlayRewardResp, int i2, int i3, String str, Account account, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = completePlayRewardResp.status;
        }
        if ((i4 & 2) != 0) {
            i3 = completePlayRewardResp.receivedBonus;
        }
        if ((i4 & 4) != 0) {
            str = completePlayRewardResp.rewardText;
        }
        if ((i4 & 8) != 0) {
            account = completePlayRewardResp.account;
        }
        return completePlayRewardResp.copy(i2, i3, str, account);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getReceivedBonus() {
        return this.receivedBonus;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRewardText() {
        return this.rewardText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @NotNull
    public final CompletePlayRewardResp copy(int status, int receivedBonus, @Nullable String rewardText, @Nullable Account account) {
        return new CompletePlayRewardResp(status, receivedBonus, rewardText, account);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletePlayRewardResp)) {
            return false;
        }
        CompletePlayRewardResp completePlayRewardResp = (CompletePlayRewardResp) other;
        return this.status == completePlayRewardResp.status && this.receivedBonus == completePlayRewardResp.receivedBonus && Intrinsics.b(this.rewardText, completePlayRewardResp.rewardText) && Intrinsics.b(this.account, completePlayRewardResp.account);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getReceivedBonus() {
        return this.receivedBonus;
    }

    @Nullable
    public final String getRewardText() {
        return this.rewardText;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iD = ij6.d(this.receivedBonus, Integer.hashCode(this.status) * 31, 31);
        String str = this.rewardText;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Account account = this.account;
        return iHashCode + (account != null ? account.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.status;
        int i3 = this.receivedBonus;
        String str = this.rewardText;
        Account account = this.account;
        StringBuilder sbM = jl5.m(i2, i3, "CompletePlayRewardResp(status=", ", receivedBonus=", ", rewardText=");
        sbM.append(str);
        sbM.append(", account=");
        sbM.append(account);
        sbM.append(")");
        return sbM.toString();
    }
}
