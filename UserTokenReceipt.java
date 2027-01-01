package com.crazymaple.im.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/crazymaple/im/core/UserTokenReceipt;", "", "", "userKey", "Lcom/crazymaple/im/core/TokenReceipt;", "receipt", "<init>", "(Ljava/lang/String;Lcom/crazymaple/im/core/TokenReceipt;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/crazymaple/im/core/TokenReceipt;", "copy", "(Ljava/lang/String;Lcom/crazymaple/im/core/TokenReceipt;)Lcom/crazymaple/im/core/UserTokenReceipt;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUserKey", "b", "Lcom/crazymaple/im/core/TokenReceipt;", "getReceipt", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class UserTokenReceipt {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String userKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TokenReceipt receipt;

    public UserTokenReceipt(@NotNull String str, @NotNull TokenReceipt tokenReceipt) {
        str.getClass();
        tokenReceipt.getClass();
        this.userKey = str;
        this.receipt = tokenReceipt;
    }

    public static /* synthetic */ UserTokenReceipt copy$default(UserTokenReceipt userTokenReceipt, String str, TokenReceipt tokenReceipt, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userTokenReceipt.userKey;
        }
        if ((i2 & 2) != 0) {
            tokenReceipt = userTokenReceipt.receipt;
        }
        return userTokenReceipt.copy(str, tokenReceipt);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserKey() {
        return this.userKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TokenReceipt getReceipt() {
        return this.receipt;
    }

    @NotNull
    public final UserTokenReceipt copy(@NotNull String userKey, @NotNull TokenReceipt receipt) {
        userKey.getClass();
        receipt.getClass();
        return new UserTokenReceipt(userKey, receipt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserTokenReceipt)) {
            return false;
        }
        UserTokenReceipt userTokenReceipt = (UserTokenReceipt) other;
        return Intrinsics.b(this.userKey, userTokenReceipt.userKey) && Intrinsics.b(this.receipt, userTokenReceipt.receipt);
    }

    @NotNull
    public final TokenReceipt getReceipt() {
        return this.receipt;
    }

    @NotNull
    public final String getUserKey() {
        return this.userKey;
    }

    public int hashCode() {
        return (this.userKey.hashCode() * 31) + this.receipt.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserTokenReceipt(userKey=" + this.userKey + ", receipt=" + this.receipt + ')';
    }
}
