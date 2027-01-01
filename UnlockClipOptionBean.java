package com.newleaf.app.android.victor.interackPlayer.bean;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/UnlockClipOptionBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "err_msg", "", "options", "", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractOptionInfo;", "<init>", "(ILcom/newleaf/app/android/victor/bean/Account;Ljava/lang/String;Ljava/util/List;)V", "getStatus", "()I", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getErr_msg", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnlockClipOptionBean extends BaseBean {

    @Nullable
    private final Account account;

    @Nullable
    private final String err_msg;

    @Nullable
    private final List<InteractOptionInfo> options;
    private final int status;

    public UnlockClipOptionBean(int i2, @Nullable Account account, @Nullable String str, @Nullable List<InteractOptionInfo> list) {
        this.status = i2;
        this.account = account;
        this.err_msg = str;
        this.options = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnlockClipOptionBean copy$default(UnlockClipOptionBean unlockClipOptionBean, int i2, Account account, String str, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = unlockClipOptionBean.status;
        }
        if ((i3 & 2) != 0) {
            account = unlockClipOptionBean.account;
        }
        if ((i3 & 4) != 0) {
            str = unlockClipOptionBean.err_msg;
        }
        if ((i3 & 8) != 0) {
            list = unlockClipOptionBean.options;
        }
        return unlockClipOptionBean.copy(i2, account, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErr_msg() {
        return this.err_msg;
    }

    @Nullable
    public final List<InteractOptionInfo> component4() {
        return this.options;
    }

    @NotNull
    public final UnlockClipOptionBean copy(int status, @Nullable Account account, @Nullable String err_msg, @Nullable List<InteractOptionInfo> options) {
        return new UnlockClipOptionBean(status, account, err_msg, options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnlockClipOptionBean)) {
            return false;
        }
        UnlockClipOptionBean unlockClipOptionBean = (UnlockClipOptionBean) other;
        return this.status == unlockClipOptionBean.status && Intrinsics.b(this.account, unlockClipOptionBean.account) && Intrinsics.b(this.err_msg, unlockClipOptionBean.err_msg) && Intrinsics.b(this.options, unlockClipOptionBean.options);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final String getErr_msg() {
        return this.err_msg;
    }

    @Nullable
    public final List<InteractOptionInfo> getOptions() {
        return this.options;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        Account account = this.account;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.err_msg;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<InteractOptionInfo> list = this.options;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UnlockClipOptionBean(status=" + this.status + ", account=" + this.account + ", err_msg=" + this.err_msg + ", options=" + this.options + ")";
    }
}
