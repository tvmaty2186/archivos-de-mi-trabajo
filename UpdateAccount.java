package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/UpdateAccount;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "hasRedPoint", "", "<init>", "(Lcom/newleaf/app/android/victor/bean/Account;Z)V", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getHasRedPoint", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateAccount extends BaseBean {

    @Nullable
    private final Account account;
    private final boolean hasRedPoint;

    public UpdateAccount(@Nullable Account account, boolean z) {
        this.account = account;
        this.hasRedPoint = z;
    }

    public static /* synthetic */ UpdateAccount copy$default(UpdateAccount updateAccount, Account account, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            account = updateAccount.account;
        }
        if ((i2 & 2) != 0) {
            z = updateAccount.hasRedPoint;
        }
        return updateAccount.copy(account, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @NotNull
    public final UpdateAccount copy(@Nullable Account account, boolean hasRedPoint) {
        return new UpdateAccount(account, hasRedPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateAccount)) {
            return false;
        }
        UpdateAccount updateAccount = (UpdateAccount) other;
        return Intrinsics.b(this.account, updateAccount.account) && this.hasRedPoint == updateAccount.hasRedPoint;
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    public int hashCode() {
        Account account = this.account;
        return Boolean.hashCode(this.hasRedPoint) + ((account == null ? 0 : account.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "UpdateAccount(account=" + this.account + ", hasRedPoint=" + this.hasRedPoint + ")";
    }
}
