package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/FollowMediaReceiveResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", "receiveBonus", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "hasRedPoint", "", "frequency", "<init>", "(IILcom/newleaf/app/android/victor/bean/Account;ZI)V", "getStatus", "()I", "getReceiveBonus", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getHasRedPoint", "()Z", "getFrequency", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FollowMediaReceiveResp extends BaseBean {

    @Nullable
    private final Account account;
    private final int frequency;
    private final boolean hasRedPoint;

    @SerializedName("received_bonus")
    private final int receiveBonus;
    private final int status;

    public FollowMediaReceiveResp(int i2, int i3, @Nullable Account account, boolean z, int i4) {
        this.status = i2;
        this.receiveBonus = i3;
        this.account = account;
        this.hasRedPoint = z;
        this.frequency = i4;
    }

    public static /* synthetic */ FollowMediaReceiveResp copy$default(FollowMediaReceiveResp followMediaReceiveResp, int i2, int i3, Account account, boolean z, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = followMediaReceiveResp.status;
        }
        if ((i5 & 2) != 0) {
            i3 = followMediaReceiveResp.receiveBonus;
        }
        if ((i5 & 4) != 0) {
            account = followMediaReceiveResp.account;
        }
        if ((i5 & 8) != 0) {
            z = followMediaReceiveResp.hasRedPoint;
        }
        if ((i5 & 16) != 0) {
            i4 = followMediaReceiveResp.frequency;
        }
        int i6 = i4;
        Account account2 = account;
        return followMediaReceiveResp.copy(i2, i3, account2, z, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getReceiveBonus() {
        return this.receiveBonus;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    @NotNull
    public final FollowMediaReceiveResp copy(int status, int receiveBonus, @Nullable Account account, boolean hasRedPoint, int frequency) {
        return new FollowMediaReceiveResp(status, receiveBonus, account, hasRedPoint, frequency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FollowMediaReceiveResp)) {
            return false;
        }
        FollowMediaReceiveResp followMediaReceiveResp = (FollowMediaReceiveResp) other;
        return this.status == followMediaReceiveResp.status && this.receiveBonus == followMediaReceiveResp.receiveBonus && Intrinsics.b(this.account, followMediaReceiveResp.account) && this.hasRedPoint == followMediaReceiveResp.hasRedPoint && this.frequency == followMediaReceiveResp.frequency;
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    public final int getReceiveBonus() {
        return this.receiveBonus;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iD = ij6.d(this.receiveBonus, Integer.hashCode(this.status) * 31, 31);
        Account account = this.account;
        return Integer.hashCode(this.frequency) + qub.a((iD + (account == null ? 0 : account.hashCode())) * 31, 31, this.hasRedPoint);
    }

    @NotNull
    public String toString() {
        int i2 = this.status;
        int i3 = this.receiveBonus;
        Account account = this.account;
        boolean z = this.hasRedPoint;
        int i4 = this.frequency;
        StringBuilder sbM = jl5.m(i2, i3, "FollowMediaReceiveResp(status=", ", receiveBonus=", ", account=");
        sbM.append(account);
        sbM.append(", hasRedPoint=");
        sbM.append(z);
        sbM.append(", frequency=");
        return js1.k(sbM, ")", i4);
    }
}
