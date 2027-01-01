package com.newleaf.app.android.victor.rewards;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.rewards.bean.VideoAdData;
import defpackage.dv9;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/RetWatchEndData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "account", "Lcom/newleaf/app/android/victor/bean/Account;", NotificationCompat.CATEGORY_STATUS, "", "list", "", "Lcom/newleaf/app/android/victor/rewards/bean/VideoAdData$VideoAdInfo;", "<init>", "(Lcom/newleaf/app/android/victor/bean/Account;ILjava/util/List;)V", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getStatus", "()I", "getList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetWatchEndData extends BaseBean {

    @Nullable
    private final Account account;

    @Nullable
    private final List<VideoAdData.VideoAdInfo> list;
    private final int status;

    public RetWatchEndData(@Nullable Account account, int i2, @Nullable List<VideoAdData.VideoAdInfo> list) {
        this.account = account;
        this.status = i2;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RetWatchEndData copy$default(RetWatchEndData retWatchEndData, Account account, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            account = retWatchEndData.account;
        }
        if ((i3 & 2) != 0) {
            i2 = retWatchEndData.status;
        }
        if ((i3 & 4) != 0) {
            list = retWatchEndData.list;
        }
        return retWatchEndData.copy(account, i2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final List<VideoAdData.VideoAdInfo> component3() {
        return this.list;
    }

    @NotNull
    public final RetWatchEndData copy(@Nullable Account account, int status, @Nullable List<VideoAdData.VideoAdInfo> list) {
        return new RetWatchEndData(account, status, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetWatchEndData)) {
            return false;
        }
        RetWatchEndData retWatchEndData = (RetWatchEndData) other;
        return Intrinsics.b(this.account, retWatchEndData.account) && this.status == retWatchEndData.status && Intrinsics.b(this.list, retWatchEndData.list);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final List<VideoAdData.VideoAdInfo> getList() {
        return this.list;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        Account account = this.account;
        int iD = ij6.d(this.status, (account == null ? 0 : account.hashCode()) * 31, 31);
        List<VideoAdData.VideoAdInfo> list = this.list;
        return iD + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Account account = this.account;
        int i2 = this.status;
        List<VideoAdData.VideoAdInfo> list = this.list;
        StringBuilder sb = new StringBuilder("RetWatchEndData(account=");
        sb.append(account);
        sb.append(", status=");
        sb.append(i2);
        sb.append(", list=");
        return dv9.m(sb, list, ")");
    }
}
