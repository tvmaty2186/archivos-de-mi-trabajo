package com.newleaf.app.android.victor.bean;

import androidx.core.app.NotificationCompat;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J.\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/bean/SubscribeRestoreResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "subscribe", "<init>", "(Ljava/lang/Integer;Lcom/newleaf/app/android/victor/bean/Account;I)V", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "getSubscribe", "()I", "setSubscribe", "(I)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/newleaf/app/android/victor/bean/Account;I)Lcom/newleaf/app/android/victor/bean/SubscribeRestoreResp;", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubscribeRestoreResp extends BaseBean {

    @NotNull
    private Account account;

    @Nullable
    private Integer status;
    private int subscribe;

    public SubscribeRestoreResp(@Nullable Integer num, @NotNull Account account, int i2) {
        account.getClass();
        this.status = num;
        this.account = account;
        this.subscribe = i2;
    }

    public static /* synthetic */ SubscribeRestoreResp copy$default(SubscribeRestoreResp subscribeRestoreResp, Integer num, Account account, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = subscribeRestoreResp.status;
        }
        if ((i3 & 2) != 0) {
            account = subscribeRestoreResp.account;
        }
        if ((i3 & 4) != 0) {
            i2 = subscribeRestoreResp.subscribe;
        }
        return subscribeRestoreResp.copy(num, account, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSubscribe() {
        return this.subscribe;
    }

    @NotNull
    public final SubscribeRestoreResp copy(@Nullable Integer status, @NotNull Account account, int subscribe) {
        account.getClass();
        return new SubscribeRestoreResp(status, account, subscribe);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscribeRestoreResp)) {
            return false;
        }
        SubscribeRestoreResp subscribeRestoreResp = (SubscribeRestoreResp) other;
        return Intrinsics.b(this.status, subscribeRestoreResp.status) && Intrinsics.b(this.account, subscribeRestoreResp.account) && this.subscribe == subscribeRestoreResp.subscribe;
    }

    @NotNull
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final Integer getStatus() {
        return this.status;
    }

    public final int getSubscribe() {
        return this.subscribe;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = num == null ? 0 : num.hashCode();
        return Integer.hashCode(this.subscribe) + ((this.account.hashCode() + (iHashCode * 31)) * 31);
    }

    public final void setAccount(@NotNull Account account) {
        account.getClass();
        this.account = account;
    }

    public final void setStatus(@Nullable Integer num) {
        this.status = num;
    }

    public final void setSubscribe(int i2) {
        this.subscribe = i2;
    }

    @NotNull
    public String toString() {
        Integer num = this.status;
        Account account = this.account;
        int i2 = this.subscribe;
        StringBuilder sb = new StringBuilder("SubscribeRestoreResp(status=");
        sb.append(num);
        sb.append(", account=");
        sb.append(account);
        sb.append(", subscribe=");
        return js1.k(sb, ")", i2);
    }

    public /* synthetic */ SubscribeRestoreResp(Integer num, Account account, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : num, account, i2);
    }
}
